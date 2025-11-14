package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts;

import jp.co.kccs.greenearth.framework.jdbc.entity.GEntitySelect;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GSqlStatement;
import net.sf.jsqlparser.expression.Expression;
import net.sf.jsqlparser.statement.Statement;
import net.sf.jsqlparser.statement.select.PlainSelect;

import java.util.Objects;
import static jp.co.kccs.greenearth.xform.code.jdbc.core.util.GJdbcToolsUtil.createExpression;

public class GSqlStatement2SelectHavingHandler extends GAbstractSqlStatement2SelectPartHandler {
	@Override
	public GEntitySelect handle(GEntitySelect query, GSqlStatement<Statement> statement) {
		PlainSelect plainSelect = ((PlainSelect) statement.getStatement());
		Expression expression = plainSelect.getHaving();
		if (Objects.nonNull(expression)) {
			query = query.having(createExpression(expression, statement));
		}
		return query;
	}
}
