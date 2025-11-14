package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts;

import jp.co.kccs.greenearth.framework.jdbc.entity.GEntitySelect;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GApiCode;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GApiCodeImpl;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GSqlStatement;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.GQuery2CodePartHandler;
import net.sf.jsqlparser.statement.Statement;

public class GSelect2CodeDistinctHandler implements GQuery2CodePartHandler<GEntitySelect, Statement> {
	@Override
	public GApiCode handle(GEntitySelect query, GSqlStatement<Statement> statement) {
		return new GApiCodeImpl(createDistinct(query), null);
	}
	protected String createDistinct(GEntitySelect entitySelect) {
		if (entitySelect.isDistinct()) {
			return ".distinct()";
		}
		return "";
	}
}
