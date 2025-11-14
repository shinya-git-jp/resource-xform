package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts;

import jp.co.kccs.greenearth.framework.jdbc.entity.GEntityUpdate;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GApiCode;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GSqlStatement;
import net.sf.jsqlparser.statement.Statement;

public class GUpdate2CodeExecuteHandler extends GCUD2CodeExecuteHandler<GEntityUpdate> {
	@Override
	public GApiCode handle(GEntityUpdate query, GSqlStatement<Statement> statement) {
		return createExecute(statement.getApiType());
	}
}
