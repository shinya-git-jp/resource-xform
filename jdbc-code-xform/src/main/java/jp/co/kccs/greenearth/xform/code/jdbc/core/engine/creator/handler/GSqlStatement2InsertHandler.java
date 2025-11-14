package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler;

import jp.co.kccs.greenearth.commons.GFrameworkUtils;
import jp.co.kccs.greenearth.framework.jdbc.entity.GEntityInsert;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GEntityImpl;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GSqlStatement;
import lombok.AllArgsConstructor;
import net.sf.jsqlparser.statement.Statement;
import net.sf.jsqlparser.statement.insert.Insert;

import java.util.List;


@AllArgsConstructor
public class GSqlStatement2InsertHandler implements GSqlStatement2GQueryHandler<GEntityInsert, Statement> {
	private List<GSqlStatement2QueryPartHandler<GEntityInsert, net.sf.jsqlparser.statement.Statement>> partHandlers;

	@Override
	public boolean canHandle(GSqlStatement<Statement> statement) {
		return statement.getStatement() instanceof Insert;
	}

	@Override
	public GEntityInsert handle(GSqlStatement<Statement> statement) {
		Insert jSqlParserStatement = (Insert) statement.getStatement();
		GEntityInsert entityInsert = createEntityInsert(jSqlParserStatement);
		for (GSqlStatement2QueryPartHandler<GEntityInsert, Statement> partHandler: partHandlers) {
			partHandler.handle(entityInsert, statement);
		}
		return entityInsert;
	}
	protected GEntityInsert createEntityInsert(Insert statement) {
		GEntityInsert insert = GFrameworkUtils.getComponent(GEntityInsert.class);
		insert.init(new GEntityImpl(statement.getTable().getName()), statement.getTable().getName());
		return insert;
	}
}
