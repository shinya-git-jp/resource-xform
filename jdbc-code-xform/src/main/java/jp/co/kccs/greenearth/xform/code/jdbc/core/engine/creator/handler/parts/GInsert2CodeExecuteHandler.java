package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts;

import jp.co.kccs.greenearth.framework.jdbc.entity.GEntityInsert;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GApiCode;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GSqlStatement;
import net.sf.jsqlparser.statement.Statement;

public class GInsert2CodeExecuteHandler extends GCUD2CodeExecuteHandler<GEntityInsert> {
	@Override
	public GApiCode handle(GEntityInsert query, GSqlStatement<Statement> statement) {
		return createExecute(statement.getApiType());
	}
}
