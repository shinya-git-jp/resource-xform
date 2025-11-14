package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts;

import jp.co.kccs.greenearth.framework.jdbc.entity.GEntitySelect;
import jp.co.kccs.greenearth.framework.jdbc.entity.GSelectColumn;
import jp.co.kccs.greenearth.framework.jdbc.entity.GXFormSelectColumn;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GColumn;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GColumnImpl;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GEntityImpl;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GSqlStatement;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.GSqlStatement2QueryPartHandler;
import net.sf.jsqlparser.expression.Alias;
import net.sf.jsqlparser.expression.Expression;
import net.sf.jsqlparser.expression.Function;
import net.sf.jsqlparser.schema.Column;
import net.sf.jsqlparser.statement.Statement;
import net.sf.jsqlparser.statement.select.SelectItem;

import java.util.Objects;
import static jp.co.kccs.greenearth.xform.code.jdbc.core.util.GJdbcToolsUtil.countExpressionJdbcParameter;
import static jp.co.kccs.greenearth.xform.code.jdbc.core.util.GJdbcToolsUtil.createExpression;

public abstract class GAbstractSqlStatement2SelectPartHandler implements GSqlStatement2QueryPartHandler<GEntitySelect, Statement> {


	protected String getAlias(GSqlStatement<Statement> statement, Column column) {
		for (GColumn gColumn : statement.getMetadata().getSelectColumns().keySet()) {
			if (Objects.nonNull(column.getTable()) &&
					column.getTable().getName().equals(gColumn.getEntity().getName()) &&
					column.getColumnName().equals(gColumn.getName())
			) {
				return statement.getMetadata().getSelectColumns().get(gColumn);
			}
		}
		for (GColumn gColumn : statement.getMetadata().getSelectColumns().keySet()) {
			if (column.getColumnName().equals(gColumn.getName())) {
				return statement.getMetadata().getSelectColumns().get(gColumn);
			}
		}
		return null;
	}
	protected GSelectColumn createSelectColumnWithExpression(Expression expression, String alias, GSqlStatement<Statement> statement) {
		if (expression instanceof Function func) {
			if (func.getParameters().size() == 1 && func.getParameters().get(0) instanceof Column column) {
				GColumn.FuncType funcType = getEligibleFuncType(func);
				String mainAlias = getAlias(statement, column);
				if (Objects.nonNull(mainAlias)) {
					alias = mainAlias;
				}
				GSelectColumn selectColumn = createSelectColumn(column, alias);
				selectColumn.setFuncType(funcType);
				return selectColumn;
			}
		}

		GSelectColumn selectColumn = new GXFormSelectColumn(createExpression(expression, new Object[0], statement));
		selectColumn.setAlias(alias);
		return selectColumn;
	}
	protected GColumn.FuncType getEligibleFuncType(Function function) {
		if (function.getMultipartName().size() == 1) {
			try {
				return GColumn.FuncType.valueOf(function.getMultipartName().get(0));
			} catch (IllegalArgumentException ex) {
				return null;
			}
		}
		return null;
	}
	protected GSelectColumn createSelectColumn(Column col) {
		return createSelectColumn(col, null);
	}
	protected GSelectColumn createSelectColumn(Column col, String alias) {
		String tableName = Objects.isNull(col.getTable()) ? "" : (Objects.isNull(col.getTable().getAlias()) ?
				col.getTable().getName()
				:
				col.getTable().getAlias().getName());
		GColumn column = new GColumnImpl();
		if (Objects.nonNull(col.getTable())) {
			column.setEntity(new GEntityImpl(col.getTable().getName()));
		}
		column.setName(col.getColumnName());
		GSelectColumn selectColumn = new GXFormSelectColumn(tableName, column);
		if (Objects.nonNull(alias)) {
			selectColumn.setAlias(alias);
		}
		return selectColumn;
	}
	protected String getAlias(SelectItem<?> item) {
		Alias alias = item.getAlias();
		String name = item.getExpression().toString();
		if (Objects.nonNull(alias)) {
			name = alias.getName();
		}
		return name;
	}
	protected static Object[] createParams(Expression expression) {
		int countWhere = countExpressionJdbcParameter(expression);
		if (countWhere > 0) {
			return new Object[countWhere];
		}
		return new Object[0];
	}
}
