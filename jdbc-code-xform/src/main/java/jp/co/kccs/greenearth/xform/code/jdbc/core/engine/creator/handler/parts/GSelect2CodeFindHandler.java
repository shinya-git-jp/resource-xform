package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts;

import jp.co.kccs.greenearth.framework.jdbc.entity.GEntitySelect;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GApiCode;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GApiCodeImpl;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GCompoundApi;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GCompoundApiImpl;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GTerminatorApi;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GSqlStatement;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.GQuery2CodePartHandler;
import net.sf.jsqlparser.statement.Statement;

public class GSelect2CodeFindHandler implements GQuery2CodePartHandler<GEntitySelect, Statement> {
	@Override
	public GApiCode handle(GEntitySelect query, GSqlStatement<Statement> statement) {
		return createFind(statement.getApiType());
	}

	protected GApiCode createFind(GCompoundApi apiType) {
		if (apiType.getTerminatorType() == GTerminatorApi.FIND_LIST) {
			return new GApiCodeImpl(".findList()", new GCompoundApiImpl(GTerminatorApi.FIND_LIST, null));
		} else if (apiType.getTerminatorType() == GTerminatorApi.FIND_RECORD) {
			return new GApiCodeImpl(".findRecord()", new GCompoundApiImpl(GTerminatorApi.FIND_RECORD, null));
		}
		return new GApiCodeImpl(".findRecordSet()", new GCompoundApiImpl(GTerminatorApi.FIND_RECORD_SET, null));
	}
}
