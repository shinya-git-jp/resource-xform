package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts;

import jp.co.kccs.greenearth.framework.jdbc.entity.GEntitySelect;
import jp.co.kccs.greenearth.framework.jdbc.entity.GSelectColumn;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GSqlStatement;
import net.sf.jsqlparser.schema.Column;
import net.sf.jsqlparser.statement.Statement;
import net.sf.jsqlparser.statement.select.AllColumns;
import net.sf.jsqlparser.statement.select.PlainSelect;
import net.sf.jsqlparser.statement.select.SelectItem;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;


public class GSqlStatement2SelectFieldHandler  extends GAbstractSqlStatement2SelectPartHandler {
	@Override
	public GEntitySelect handle(GEntitySelect query, GSqlStatement<Statement> statement) {
		PlainSelect select = (PlainSelect) statement.getStatement();
		return createFields(query, select, statement);
	}
	protected GEntitySelect createFields(GEntitySelect entitySelect, PlainSelect select, GSqlStatement<Statement> statement) {
		List<GSelectColumn> selectColumns = new ArrayList<>();
		for (SelectItem<?> item : select.getSelectItems()) {
			if (item.getExpression() instanceof AllColumns) {
				selectColumns = entitySelect.createSelectColumnListAll();
				break;
			} else if (item.getExpression() instanceof Column col) {
				String alias = getAlias(statement, col);
				if (Objects.nonNull(alias)) {
					selectColumns.add(createSelectColumn(col, alias));
				} else if (Objects.isNull(item.getAlias())) {
					selectColumns.add(createSelectColumn(col, null));
				} else {
					selectColumns.add(createSelectColumn(col, item.getAlias().getName()));
				}
			} else {
				selectColumns.add(createSelectColumnWithExpression(item.getExpression(), getAlias(item), statement));
			}
		}
		return entitySelect.fields(selectColumns.toArray(GSelectColumn[]::new));
	}
}
