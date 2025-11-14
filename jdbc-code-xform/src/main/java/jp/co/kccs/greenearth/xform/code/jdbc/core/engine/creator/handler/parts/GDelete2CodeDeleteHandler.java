package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts;

import jp.co.kccs.greenearth.framework.jdbc.entity.GEntityDelete;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GApiCode;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GApiCodeImpl;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GSqlStatement;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.GQuery2CodePartHandler;
import net.sf.jsqlparser.statement.Statement;

public class GDelete2CodeDeleteHandler implements GQuery2CodePartHandler<GEntityDelete, Statement> {
	@Override
	public GApiCode handle(GEntityDelete query, GSqlStatement<Statement> statement) {
		return new GApiCodeImpl(String.format("int count = delete(\"%s\")", query.getEntity().getName()), null);
	}
}
