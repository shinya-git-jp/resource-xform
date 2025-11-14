package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts;

import jp.co.kccs.greenearth.framework.jdbc.GExpression;
import jp.co.kccs.greenearth.framework.jdbc.entity.GEntitySelect;
import jp.co.kccs.greenearth.framework.jdbc.entity.GExpressionJoinData;
import jp.co.kccs.greenearth.framework.jdbc.entity.GJoinData;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GEntity;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GEntityImpl;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GForeignKey;
import jp.co.kccs.greenearth.xform.code.jdbc.configuration.GCodeTransformSetting;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GSqlStatement;
import jp.co.kccs.greenearth.xform.configuration.GXFormSettingHolder;
import net.sf.jsqlparser.expression.Expression;
import net.sf.jsqlparser.schema.Table;
import net.sf.jsqlparser.statement.Statement;
import net.sf.jsqlparser.statement.select.Join;
import net.sf.jsqlparser.statement.select.PlainSelect;

import java.util.LinkedList;
import java.util.Objects;

import static jp.co.kccs.greenearth.xform.code.jdbc.core.util.GJdbcToolsUtil.countExpressionJdbcParameter;
import static jp.co.kccs.greenearth.xform.code.jdbc.core.util.GJdbcToolsUtil.createExpression;
import static jp.co.kccs.greenearth.xform.code.jdbc.core.util.GJdbcToolsUtil.getMatchedForeignKey;

public class GSqlStatement2SelectJoinHandler extends GAbstractSqlStatement2SelectPartHandler {
	@Override
	public GEntitySelect handle(GEntitySelect query, GSqlStatement<Statement> statement) {
		return setJoins(query, (PlainSelect) statement.getStatement(), statement);
	}
	protected GEntitySelect setJoins(GEntitySelect entitySelect, PlainSelect plainSelect, GSqlStatement<Statement> sqlStatement) {
		if (Objects.nonNull(plainSelect.getJoins())) {
			for (int i = 0; i < plainSelect.getJoins().size(); i++) {
				Join join = plainSelect.getJoins().get(i);
				entitySelect = setJoin(entitySelect, sqlStatement, join);
			}
		}
		return entitySelect;
	}
	private GEntitySelect setJoin(GEntitySelect entitySelect, GSqlStatement<Statement> sqlStatement, Join join) {
		if (join.getFromItem() instanceof Table joinTable) {
			String joinTableAliasName = joinTable.getAlias().getName();
			GForeignKey foreignKey = getMatchedForeignKey(sqlStatement.getMetadata().getEntities().get(entitySelect.getEntity().getName()), ((LinkedList<Expression>) join.getOnExpressions()).get(0), entitySelect, joinTable);
			if (Objects.isNull(foreignKey) || !isAutomaticJoinWithFK()) {
				return setJoinExpression(join, entitySelect, sqlStatement, joinTable);
			}
			return setJoinFK(join, entitySelect, foreignKey, joinTableAliasName);
		}
		return entitySelect;
	}
	private boolean isAutomaticJoinWithFK() {
		return GCodeTransformSetting.getInstance().isUseForeignKey();
	}
	private GEntitySelect setJoinExpression(Join join, GEntitySelect entitySelect, GSqlStatement<Statement> sqlStatement, Table joinTable) {
		GExpression expression = createExpression(join.getOnExpression(), createJoinArray(join), sqlStatement);
		GEntity joinEntity = new GEntityImpl(joinTable.getName());
		if (join.isInnerJoin()) {
			entitySelect.getJoinList().add(new GExpressionJoinData(GJoinData.JoinType.INNER_JOIN, joinEntity, joinTable.getAlias().getName(), expression));
		} else if (join.isLeft()) {
			entitySelect.getJoinList().add(new GExpressionJoinData(GJoinData.JoinType.LEFT_OUTER_JOIN, joinEntity, joinTable.getAlias().getName(), expression));
		} else {
			entitySelect.getJoinList().add(new GExpressionJoinData(GJoinData.JoinType.RIGHT_OUTER_JOIN, joinEntity, joinTable.getAlias().getName(), expression));
		}
		return entitySelect;
	}
	private GEntitySelect setJoinFK(Join join, GEntitySelect entitySelect, GForeignKey foreignKey, String joinAliasName) {
		if (join.isInnerJoin()) {
			return entitySelect.innerJoinFK(foreignKey.getName(), joinAliasName, createJoinArray(join));
		} else if (join.isLeft()) {
			return entitySelect.leftOuterJoinFK(foreignKey.getName(), joinAliasName, createJoinArray(join));
		}
		return entitySelect.rightOuterJoinFK(foreignKey.getName(), joinAliasName, createJoinArray(join));
	}

	private Object[] createJoinArray(Join join) {
		if (join.getFromItem() instanceof Table) {
			int count = countExpressionJdbcParameter(((LinkedList<Expression>) join.getOnExpressions()).get(0));
			if (count > 0) {
				return new Object[count];
			}
		}
		return new Object[0];
	}
}
