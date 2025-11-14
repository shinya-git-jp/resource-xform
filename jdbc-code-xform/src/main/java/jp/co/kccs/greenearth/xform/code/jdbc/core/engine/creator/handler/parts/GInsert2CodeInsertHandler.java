package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts;

import jp.co.kccs.greenearth.framework.jdbc.entity.GEntityInsert;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GApiCode;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GApiCodeImpl;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GSqlStatement;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.GQuery2CodePartHandler;
import net.sf.jsqlparser.statement.Statement;

public class GInsert2CodeInsertHandler implements GQuery2CodePartHandler<GEntityInsert, Statement> {
	@Override
	public GApiCode handle(GEntityInsert query, GSqlStatement<Statement> statement) {
		return new GApiCodeImpl(String.format("int count = insert(\"%s\")", query.getEntity().getName()), null);
	}
}
