package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts;

import jp.co.kccs.greenearth.framework.jdbc.entity.GEntitySelect;
import jp.co.kccs.greenearth.framework.jdbc.entity.GSelectColumn;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GApiCode;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GApiCodeImpl;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GSqlStatement;
import net.sf.jsqlparser.statement.Statement;

import java.util.ArrayList;
import java.util.List;

public class GSelect2CodeOrderByHandler extends GAbstractSelect2CodePartHandler {
	@Override
	public GApiCode handle(GEntitySelect query, GSqlStatement<Statement> statement) {
		return new GApiCodeImpl(createOrderBy(query), null);
	}
	protected String createOrderBy(GEntitySelect entitySelect) {
		List<String> columns = new ArrayList<>();
		for (GSelectColumn orderColumn : entitySelect.getOrderColumns()) {
			String columnName = getColumnName(orderColumn);
			if (orderColumn.getOrderType() == GSelectColumn.OrderType.ASC) {
				columns.add(String.format("asc(\"%s\")", columnName));
			} else {
				columns.add(String.format("desc(\"%s\")", columnName));
			}
		}
		if (columns.isEmpty()) {
			return "";
		}
		return String.format(".orderBy(%s)", String.join(",", columns));
	}
}
