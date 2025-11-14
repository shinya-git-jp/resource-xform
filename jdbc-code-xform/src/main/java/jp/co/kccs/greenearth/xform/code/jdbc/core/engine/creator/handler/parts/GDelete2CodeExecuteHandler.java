package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts;

import jp.co.kccs.greenearth.framework.jdbc.entity.GEntityDelete;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GApiCode;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GSqlStatement;
import net.sf.jsqlparser.statement.Statement;

public class GDelete2CodeExecuteHandler extends GCUD2CodeExecuteHandler<GEntityDelete> {
	@Override
	public GApiCode handle(GEntityDelete query, GSqlStatement<Statement> statement) {
		return createExecute(statement.getApiType());
	}
}
