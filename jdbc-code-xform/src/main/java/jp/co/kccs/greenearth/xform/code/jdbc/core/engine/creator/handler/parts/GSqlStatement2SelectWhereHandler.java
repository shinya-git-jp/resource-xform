package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts;

import jp.co.kccs.greenearth.framework.jdbc.entity.GEntitySelect;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GEntity;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GUniqueKey;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GSqlStatement;
import net.sf.jsqlparser.statement.Statement;
import net.sf.jsqlparser.statement.select.PlainSelect;
import java.util.Objects;

import static jp.co.kccs.greenearth.xform.code.jdbc.core.util.GJdbcToolsUtil.createExpression;
import static jp.co.kccs.greenearth.xform.code.jdbc.core.util.GJdbcToolsUtil.getFirstUniqueKey;
import static jp.co.kccs.greenearth.xform.code.jdbc.core.util.GJdbcToolsUtil.isWhere;
import static jp.co.kccs.greenearth.xform.code.jdbc.core.util.GJdbcToolsUtil.isWherePK;
import static jp.co.kccs.greenearth.xform.code.jdbc.core.util.GJdbcToolsUtil.isWhereUK;

public class GSqlStatement2SelectWhereHandler extends GAbstractSqlStatement2SelectPartHandler {
	@Override
	public GEntitySelect handle(GEntitySelect query, GSqlStatement<Statement> statement) {
		PlainSelect select = (PlainSelect) statement.getStatement();
		if (Objects.nonNull(select.getWhere())) {
			return setWhere(query, select, statement);
		}
		return query;
	}
	protected GEntitySelect setWhere(GEntitySelect entitySelect, PlainSelect plainSelect, GSqlStatement<Statement> sqlStatement) {
		GEntity mainEntity = sqlStatement.getMetadata().getEntities().get(entitySelect.getEntity().getName());
		if (Objects.isNull(mainEntity)) {
			return entitySelect.where(createExpression(plainSelect.getWhere(), sqlStatement));
		}
		if (isWherePK(sqlStatement.getApiType())) {
			if (!mainEntity.getPrimaryKey().getReferenceColumns().isEmpty()) {
				return setWherePK(entitySelect, plainSelect);
			}
			return null;
		} else if (isWhereUK(sqlStatement.getApiType())) {
			GUniqueKey firstUniqueKey = getFirstUniqueKey(mainEntity.getUniqueKeys());
			if (Objects.nonNull(firstUniqueKey)) {
				return setWhereUK(entitySelect, plainSelect, firstUniqueKey);
			}
			return null;
		} else if (isWhere(sqlStatement.getApiType())) {
			return entitySelect.where(createExpression(plainSelect.getWhere(), sqlStatement));
		}
//		GPrimaryKey primaryKey = getMatchedPrimaryKey(sqlStatement.getMetadata().getEntities().get(entitySelect.getEntity().getName()), plainSelect.getWhere(), ((Table)plainSelect.getFromItem()).getName());
//		GUniqueKey uniqueKey = getMatchedUniqueKey(sqlStatement.getMetadata().getEntities().get(entitySelect.getEntity().getName()),  plainSelect.getWhere(), ((Table)plainSelect.getFromItem()).getName());
//		if (Objects.nonNull(primaryKey)) {
//
//		} else if (Objects.nonNull(uniqueKey)) {
//			return setWhereUK(entitySelect, plainSelect, uniqueKey);
//		} else if (Objects.nonNull(plainSelect.getWhere())) {
//			return entitySelect.where(createExpression(plainSelect.getWhere(), createParams(plainSelect.getWhere()), sqlStatement));
//		}
		return entitySelect;
	}
	protected GEntitySelect setWherePK(GEntitySelect entitySelect, PlainSelect select) {
		return entitySelect.wherePK(createParams(select.getWhere()));
	}
	protected GEntitySelect setWhereUK(GEntitySelect entitySelect, PlainSelect select, GUniqueKey uniqueKey) {
		return entitySelect.whereUK(uniqueKey.getName(), createParams(select.getWhere()));
	}
}
