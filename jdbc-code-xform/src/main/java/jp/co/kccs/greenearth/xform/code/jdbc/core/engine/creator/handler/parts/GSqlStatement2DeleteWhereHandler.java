package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts;

import jp.co.kccs.greenearth.framework.jdbc.GRecord;
import jp.co.kccs.greenearth.framework.jdbc.GRecordImpl;
import jp.co.kccs.greenearth.framework.jdbc.entity.GEntityDelete;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GEntity;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GPrimaryKey;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GUniqueKey;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GCompoundApi;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GTerminatorApi;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GSqlStatement;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.GSqlStatement2QueryPartHandler;
import net.sf.jsqlparser.statement.Statement;
import net.sf.jsqlparser.statement.delete.Delete;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import static jp.co.kccs.greenearth.xform.code.jdbc.core.util.GJdbcToolsUtil.createExpression;
import static jp.co.kccs.greenearth.xform.code.jdbc.core.util.GJdbcToolsUtil.getFirstUniqueKey;
import static jp.co.kccs.greenearth.xform.code.jdbc.core.util.GJdbcToolsUtil.isWhere;
import static jp.co.kccs.greenearth.xform.code.jdbc.core.util.GJdbcToolsUtil.isWherePK;
import static jp.co.kccs.greenearth.xform.code.jdbc.core.util.GJdbcToolsUtil.isWhereUK;

public class GSqlStatement2DeleteWhereHandler implements GSqlStatement2QueryPartHandler<GEntityDelete, Statement> {
	@Override
	public GEntityDelete handle(GEntityDelete query, GSqlStatement<Statement> statement) {
		Delete delete = (Delete) statement.getStatement();
		if (Objects.nonNull(delete.getWhere())) {
			return setWhere(query, (Delete) statement.getStatement(), statement);
		}
		return query;
	}

	protected GEntityDelete setWhere(GEntityDelete entityDelete, Delete delete, GSqlStatement<Statement> statement) {
		GEntity mainEntity = statement.getMetadata().getEntities().get(delete.getTable().getName());
		if (Objects.isNull(mainEntity)) {
			return setWhere(entityDelete, statement, delete);
		}
		if (isWherePK(statement.getApiType())) {
			if (!mainEntity.getPrimaryKey().getReferenceColumns().isEmpty()) {
				return setWherePK(entityDelete, statement.getApiType(), mainEntity.getPrimaryKey());
			}
			return null;
		} else if (isWhereUK(statement.getApiType())) {
			GUniqueKey firstUniqueKey = getFirstUniqueKey(mainEntity.getUniqueKeys());
			if (Objects.nonNull(firstUniqueKey)) {
				return setWhereUK(entityDelete, statement.getApiType(), firstUniqueKey);
			}
			return null;
		} else if (isWhere(statement.getApiType())) {
			return setWhere(entityDelete, statement, delete);
		}
//		GPrimaryKey primaryKey = getMatchedPrimaryKey(statement.getMetadata().getEntities().get(delete.getTable().getName()), delete.getWhere(), delete.getTable().getName());
//		GUniqueKey uniqueKey = getMatchedUniqueKey(statement.getMetadata().getEntities().get(delete.getTable().getName()), delete.getWhere(), delete.getTable().getName());
//		if (Objects.nonNull(primaryKey)) {
//			return setWherePK(entityDelete, statement.getApiType(), primaryKey);
//		} else if (Objects.nonNull(uniqueKey)) {
//			return setWhereUK(entityDelete, statement.getApiType(), uniqueKey);
//		} else if (Objects.nonNull(delete.getWhere())) {
//			return setWhere(entityDelete, statement, delete);
//		}
		return entityDelete;
	}
	protected GEntityDelete setWhere(GEntityDelete entityDelete, GSqlStatement<Statement> statement, Delete delete) {
		if (statement.getApiType().getTerminatorType() == GTerminatorApi.EXECUTE_BATCH || statement.getApiType().getTerminatorType() == GTerminatorApi.EXECUTE_LIST) {
			return entityDelete.where(createExpression(delete.getWhere(), statement));
		}
		return entityDelete.where(createExpression(delete.getWhere(), statement));
	}

	protected GEntityDelete setWhereUK(GEntityDelete entityDelete, GCompoundApi apiType, GUniqueKey uniqueKey) {
		if (apiType.getTerminatorType() == GTerminatorApi.EXECUTE_BATCH || apiType.getTerminatorType() == GTerminatorApi.EXECUTE_LIST) {
			List<GRecord> recordList = new ArrayList<>();
			recordList.add(createUKRecord(uniqueKey));
			return entityDelete.whereUK(uniqueKey.getName(), recordList);
		}
		return entityDelete.whereUK(uniqueKey.getName(), createUKRecord(uniqueKey));
	}
	protected GEntityDelete setWherePK(GEntityDelete entityDelete, GCompoundApi apiType, GPrimaryKey primaryKey) {
		if (apiType.getTerminatorType() == GTerminatorApi.EXECUTE_BATCH || apiType.getTerminatorType() == GTerminatorApi.EXECUTE_LIST) {
			List<GRecord> recordList = new ArrayList<>();
			recordList.add(createPKRecord(primaryKey));
			return entityDelete.wherePK(recordList);
		}
		return entityDelete.wherePK(createPKRecord(primaryKey));
	}
	private GRecord createPKRecord(GPrimaryKey primaryKey) {
		GRecord record = new GRecordImpl();
		if (Objects.nonNull(primaryKey)) {
			primaryKey.getReferenceColumns().forEach(col-> {
				record.setObject(col.getName(), new Object());
			});
		}
		return record;
	}
	private GRecord createUKRecord(GUniqueKey uniqueKey) {
		GRecord record = new GRecordImpl();
		uniqueKey.getReferenceColumns().forEach(col -> {
			record.setObject(col.getName(), new Object());
		});
		return record;
	}
//	private Object[] createWhereObjects(int size) {
//		Object[] whereParams = new Object[size];
//		for (int i = 0; i < size; i++) {
//			whereParams[i] = new Object();
//		}
//		return whereParams;
//	}
}
