package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts;

import jp.co.kccs.greenearth.framework.jdbc.entity.GEntityUpdate;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GEntity;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GUniqueKey;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GSqlStatement;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.GSqlStatement2QueryPartHandler;
import net.sf.jsqlparser.statement.Statement;
import net.sf.jsqlparser.statement.update.Update;

import java.util.Objects;

import static jp.co.kccs.greenearth.xform.code.jdbc.core.util.GJdbcToolsUtil.createExpression;
import static jp.co.kccs.greenearth.xform.code.jdbc.core.util.GJdbcToolsUtil.getFirstUniqueKey;
import static jp.co.kccs.greenearth.xform.code.jdbc.core.util.GJdbcToolsUtil.isWhere;
import static jp.co.kccs.greenearth.xform.code.jdbc.core.util.GJdbcToolsUtil.isWherePK;
import static jp.co.kccs.greenearth.xform.code.jdbc.core.util.GJdbcToolsUtil.isWhereUK;

public class GSqlStatement2UpdateWhereHandler implements GSqlStatement2QueryPartHandler<GEntityUpdate, Statement> {

	@Override
	public GEntityUpdate handle(GEntityUpdate query, GSqlStatement<Statement> statement) {
		Update update = (Update) statement.getStatement();
		if (Objects.nonNull(update.getWhere())) {
			return setWhere(query, (Update) statement.getStatement(), statement);
		}
		return query;
	}

	protected GEntityUpdate setWhere(GEntityUpdate entityUpdate, Update update, GSqlStatement<Statement> sqlStatement) {
		GEntity mainEntity = sqlStatement.getMetadata().getEntities().get(update.getTable().getName());
		if (Objects.isNull(mainEntity)) {
			return createWhere(entityUpdate, update, sqlStatement);
		}
		if (isWherePK(sqlStatement.getApiType())) {
			if (!mainEntity.getPrimaryKey().getReferenceColumns().isEmpty()) {
				return createWherePK(entityUpdate);
			}
			return null;
		} else if (isWhereUK(sqlStatement.getApiType())) {
			GUniqueKey firstUniqueKey = getFirstUniqueKey(mainEntity.getUniqueKeys());
			if (Objects.nonNull(firstUniqueKey)) {
				return createWhereUK(entityUpdate, firstUniqueKey);
			}
			return null;
		} else if (isWhere(sqlStatement.getApiType())) {
			return createWhere(entityUpdate, update, sqlStatement);
		}
//		GPrimaryKey primaryKey = getMatchedPrimaryKey(sqlStatement.getMetadata().getEntities().get(update.getTable().getName()), update.getWhere(), update.getTable().getName());
//		GUniqueKey uniqueKey = getMatchedUniqueKey(sqlStatement.getMetadata().getEntities().get(update.getTable().getName()), update.getWhere(), update.getTable().getName());
//		if (Objects.nonNull(primaryKey)) {
//			return createWherePK(entityUpdate);
//		} else if (Objects.nonNull(uniqueKey)) {
//			return createWhereUK(entityUpdate, uniqueKey);
//		} else if (Objects.nonNull(update.getWhere())) {
//			return createWhere(entityUpdate, update, sqlStatement);
//		}
		return entityUpdate;
	}
	protected GEntityUpdate createWherePK(GEntityUpdate entityUpdate) {
		return entityUpdate.wherePK();
	}
	protected GEntityUpdate createWhereUK(GEntityUpdate entityUpdate, GUniqueKey uniqueKey) {
		return entityUpdate.whereUK(uniqueKey.getName());
	}
	protected GEntityUpdate createWhere(GEntityUpdate entityUpdate, Update update, GSqlStatement<Statement> statement) {
		return entityUpdate.where(createExpression(update.getWhere(), statement));
	}
}
