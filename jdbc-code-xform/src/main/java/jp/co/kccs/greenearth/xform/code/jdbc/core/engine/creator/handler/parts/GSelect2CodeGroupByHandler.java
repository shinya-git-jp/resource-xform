package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts;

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

public class GSelect2CodeGroupByHandler extends GAbstractSelect2CodePartHandler {
	@Override
	public GApiCode handle(GEntitySelect query, GSqlStatement<Statement> statement) {
		return new GApiCodeImpl(createGroupBy(query), null);
	}
	protected String createGroupBy(GEntitySelect entitySelect) {
		List<String> columns = new ArrayList<>();
		for (GSelectColumn groupColumn : entitySelect.getGroupColumns()) {
			if (Objects.nonNull(groupColumn.getExpression())) {
				columns.add(String.format("col(%s)", convertExpressionToString(groupColumn.getExpression())));
			} else {
				columns.add(String.format("col(\"%s\")", getColumnName(groupColumn)));
			}
		}
		if (columns.isEmpty()) {
			return "";
		}
		return String.format(".groupBy(%s)", String.join(",", columns));
	}
}
