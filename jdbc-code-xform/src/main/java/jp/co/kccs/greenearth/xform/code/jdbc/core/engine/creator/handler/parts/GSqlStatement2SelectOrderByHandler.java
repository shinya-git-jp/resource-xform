package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts;

import jp.co.kccs.greenearth.framework.jdbc.entity.GEntitySelect;
import jp.co.kccs.greenearth.framework.jdbc.entity.GSelectColumn;
import jp.co.kccs.greenearth.framework.jdbc.entity.GSelectColumnList;
import jp.co.kccs.greenearth.framework.jdbc.entity.GSelectColumnListImpl;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GSqlStatement;
import net.sf.jsqlparser.expression.Expression;
import net.sf.jsqlparser.schema.Column;
import net.sf.jsqlparser.statement.Statement;
import net.sf.jsqlparser.statement.select.OrderByElement;
import net.sf.jsqlparser.statement.select.PlainSelect;

import java.util.Objects;

public class GSqlStatement2SelectOrderByHandler extends GAbstractSqlStatement2SelectPartHandler {
	@Override
	public GEntitySelect handle(GEntitySelect query, GSqlStatement<Statement> statement) {
		return setOrderBy(query, statement);
	}

	protected GEntitySelect setOrderBy(GEntitySelect entitySelect, GSqlStatement<Statement> statement) {
		PlainSelect plainSelect = (PlainSelect) statement.getStatement();
		GSelectColumnList selectColumns = new GSelectColumnListImpl(entitySelect);
		if (Objects.nonNull(plainSelect.getOrderByElements())) {
			for (OrderByElement orderByElement : plainSelect.getOrderByElements()) {
				Expression expression = orderByElement.getExpression();
				GSelectColumn selectColumn = null;
				if (expression instanceof Column column) {
					selectColumn = createSelectColumn(column);
				} else {
					selectColumn = createSelectColumnWithExpression(orderByElement.getExpression(), expression.toString(), statement);
				}
				if (orderByElement.isAsc()) {
					selectColumn.setOrderType(GSelectColumn.OrderType.ASC);
					selectColumns.add(selectColumn);
				} else {
					selectColumn.setOrderType(GSelectColumn.OrderType.DESC);
					selectColumns.add(selectColumn);
				}
			}
			return entitySelect.orderBy(selectColumns.toArray(GSelectColumn[]::new));
		}
		return entitySelect;
	}
}
