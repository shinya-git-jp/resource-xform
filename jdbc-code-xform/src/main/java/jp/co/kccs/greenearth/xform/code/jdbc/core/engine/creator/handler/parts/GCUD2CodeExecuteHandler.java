package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts;

import jp.co.kccs.greenearth.framework.jdbc.GQuery;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GApiCode;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GApiCodeImpl;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GCompoundApi;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GCompoundApiImpl;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GTerminatorApi;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.GQuery2CodePartHandler;
import net.sf.jsqlparser.statement.Statement;

public abstract class GCUD2CodeExecuteHandler<Q extends GQuery<?>> implements GQuery2CodePartHandler<Q, Statement> {
	protected GApiCode createExecute(GCompoundApi apiType) {
		if (apiType.getTerminatorType() == GTerminatorApi.EXECUTE_BATCH) {
			return new GApiCodeImpl(".executeBatch()", new GCompoundApiImpl(GTerminatorApi.EXECUTE_BATCH, null));
		} else if (apiType.getTerminatorType() == GTerminatorApi.EXECUTE_LIST) {
			return new GApiCodeImpl(".executeList()", new GCompoundApiImpl(GTerminatorApi.EXECUTE_LIST, null));
		}
		return new GApiCodeImpl(".execute()", new GCompoundApiImpl(GTerminatorApi.EXECUTE, null));
	}
}
