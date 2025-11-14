package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts;

import jp.co.kccs.greenearth.framework.jdbc.entity.GEntitySelect;
import jp.co.kccs.greenearth.framework.jdbc.entity.GSelectColumn;
import jp.co.kccs.greenearth.framework.jdbc.entity.GSelectColumnList;
import jp.co.kccs.greenearth.framework.jdbc.entity.GSelectColumnListImpl;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GSqlStatement;
import net.sf.jsqlparser.expression.Expression;
import net.sf.jsqlparser.expression.operators.relational.ExpressionList;
import net.sf.jsqlparser.schema.Column;
import net.sf.jsqlparser.statement.Statement;
import net.sf.jsqlparser.statement.select.PlainSelect;

import java.util.Objects;

public class GSqlStatement2SelectGroupByHandler extends GAbstractSqlStatement2SelectPartHandler {
	@Override
	public GEntitySelect handle(GEntitySelect query, GSqlStatement<Statement> statement) {
		return setGroupBy(query, ((PlainSelect) statement.getStatement()), statement);
	}
	protected GEntitySelect setGroupBy(GEntitySelect entitySelect, PlainSelect plainSelect, GSqlStatement<Statement> statement) {
		GSelectColumnList selectColumns = new GSelectColumnListImpl(entitySelect);
		if (Objects.nonNull(plainSelect.getGroupBy())) {
			for (Expression expression : (ExpressionList<Expression>) plainSelect.getGroupBy().getGroupByExpressionList()) {
				if (expression instanceof Column column) {
					selectColumns.add(createSelectColumn(column));
				} else {
					selectColumns.add(createSelectColumnWithExpression(expression, expression.toString(), statement));
				}
			}
			return entitySelect.groupBy(selectColumns.toArray(GSelectColumn[]::new));
		}
		return entitySelect;
	}
}
