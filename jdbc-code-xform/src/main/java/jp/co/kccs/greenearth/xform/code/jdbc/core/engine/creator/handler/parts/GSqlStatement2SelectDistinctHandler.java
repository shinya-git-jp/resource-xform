package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts;

import jp.co.kccs.greenearth.framework.jdbc.entity.GEntitySelect;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GSqlStatement;
import net.sf.jsqlparser.statement.Statement;
import net.sf.jsqlparser.statement.select.PlainSelect;

import java.util.Objects;

public class GSqlStatement2SelectDistinctHandler extends GAbstractSqlStatement2SelectPartHandler {
	@Override
	public GEntitySelect handle(GEntitySelect query, GSqlStatement<Statement> statement) {
		return setDistinct(query, ((PlainSelect) statement.getStatement()));
	}


	protected GEntitySelect setDistinct(GEntitySelect entitySelect, PlainSelect plainSelect) {
		if (Objects.nonNull(plainSelect.getDistinct())) {
			return entitySelect.distinct();
		}
		return entitySelect;
	}
}
