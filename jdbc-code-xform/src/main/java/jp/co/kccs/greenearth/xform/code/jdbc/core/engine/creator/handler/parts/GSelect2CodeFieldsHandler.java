package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts;

import jp.co.kccs.greenearth.framework.jdbc.GExpression;
import jp.co.kccs.greenearth.framework.jdbc.entity.GEntitySelect;
import jp.co.kccs.greenearth.framework.jdbc.entity.GSelectColumn;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GApiCode;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GApiCodeImpl;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GSqlStatement;
import net.sf.jsqlparser.statement.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import static jp.co.kccs.greenearth.xform.code.jdbc.core.util.GJdbcToolsUtil.convertExpressionToString;

public class GSelect2CodeFieldsHandler extends GAbstractSelect2CodePartHandler {
	@Override
	public GApiCode handle(GEntitySelect query, GSqlStatement<Statement> statement) {
		return new GApiCodeImpl(createFields(query), null);
	}

	protected String createFields(GEntitySelect query) {
		List<String> columns = new ArrayList<>();
		if (isAllColsSelected(query)) {
			columns.add("colsAll()");
		} else {
			columns.addAll(createField(query));
		}
		if (columns.isEmpty()) {
			return "";
		}
		return String.format(".fields(%s)", String.join(",", columns));
	}
	private List<String> createField(GEntitySelect query) {
		List<String> columns = new ArrayList<>();
		for (GSelectColumn selectColumn : query.getSelectColumns()) {
			String column = "";
			if (Objects.nonNull(selectColumn.getExpression())) {
				GExpression expression = selectColumn.getExpression();
				column = String.format("col(%s", convertExpressionToString(expression));
			} else if (Objects.nonNull(selectColumn.getColumn())) {
				column = String.format("col(\"%s\"", getColumnName(selectColumn));
				if (Objects.nonNull(selectColumn.getFuncType())) {
					column += String.format(", GColumn.FuncType.%s", selectColumn.getFuncType().getFuncName());
				}
			}
			if (Objects.nonNull(selectColumn.getAlias()) && Objects.isNull(selectColumn.getFuncType())) {
				column += String.format(", \"%s\"", selectColumn.getAlias());
			}
			column += ")";
			columns.add(column);
		}
		return columns;
	}

	private boolean isAllColsSelected(GEntitySelect entitySelect) {
		List<String> tempCols = new ArrayList<>(entitySelect.getEntity().getColumns().keySet().stream().toList());
		entitySelect.getSelectColumns().forEach(col-> {
			if (Objects.nonNull(col.getColumn())) {
				tempCols.remove(col.getColumn().getName());
			}
		});
		return tempCols.isEmpty() && entitySelect.getEntity().getColumns().size() == entitySelect.getSelectColumns().size();
	}
}
