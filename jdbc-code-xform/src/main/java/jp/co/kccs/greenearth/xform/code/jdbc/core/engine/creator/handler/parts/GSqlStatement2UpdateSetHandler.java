package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts;

import jp.co.kccs.greenearth.framework.jdbc.GRecord;
import jp.co.kccs.greenearth.framework.jdbc.GRecordImpl;
import jp.co.kccs.greenearth.framework.jdbc.entity.GEntityUpdate;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GCompoundApi;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GTerminatorApi;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GSqlStatement;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.GSqlStatement2QueryPartHandler;
import net.sf.jsqlparser.statement.Statement;
import net.sf.jsqlparser.statement.update.Update;

import java.util.ArrayList;
import java.util.List;

public class GSqlStatement2UpdateSetHandler implements GSqlStatement2QueryPartHandler<GEntityUpdate, Statement> {
	@Override
	public GEntityUpdate handle(GEntityUpdate query, GSqlStatement<Statement> statement) {
		return setValue(query, (Update) statement.getStatement(), statement);
	}

	protected GEntityUpdate setValue(GEntityUpdate entityUpdate, Update update, GSqlStatement<Statement> statement) {
		GCompoundApi apiType = statement.getApiType();
		if (apiType.getTerminatorType() == GTerminatorApi.EXECUTE_LIST || apiType.getTerminatorType() == GTerminatorApi.EXECUTE_BATCH) {
			List<GRecord> recordList = new ArrayList<>();
			recordList.add(createRecord(update));
			return entityUpdate.set(recordList);
		}
		return entityUpdate.set(createRecord(update));
	}

	protected GRecord createRecord(Update update) {
		GRecord record = new GRecordImpl();
		update.getUpdateSets().forEach(updateSet -> {
			record.setObject(updateSet.getColumn(0).getColumnName(), new Object());
		});
		return record;
	}
}
