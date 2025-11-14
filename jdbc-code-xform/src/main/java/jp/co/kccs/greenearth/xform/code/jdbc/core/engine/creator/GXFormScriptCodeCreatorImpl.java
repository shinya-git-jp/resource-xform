package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator;


import jp.co.kccs.greenearth.framework.jdbc.GQuery;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GApiCode;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GApiCodeImpl;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.GQuery2CodeHandler;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.GSqlStatement2GQueryHandler;
import net.sf.jsqlparser.statement.Statement;
import java.util.List;
import java.util.Objects;

public class GXFormScriptCodeCreatorImpl implements GXFormScriptCodeCreator<Statement> {
	
	private List<GSqlStatement2GQueryHandler> sqlStatement2QueryMap;
	private List<GQuery2CodeHandler> query2CodeMap;

	public GXFormScriptCodeCreatorImpl(List<GSqlStatement2GQueryHandler> sqlStatement2QueryMap, List<GQuery2CodeHandler> query2CodeMap) {
		this.sqlStatement2QueryMap = sqlStatement2QueryMap;
		this.query2CodeMap = query2CodeMap;
	}

	@Override
	public GApiCode process(GSqlStatement<Statement> sqlStatement) {
		GQuery<?> query = null;
		for (GSqlStatement2GQueryHandler handler : sqlStatement2QueryMap) {
			if (handler.canHandle(sqlStatement)) {
				query = handler.handle(sqlStatement);
			}
		}
		if (Objects.nonNull(query)) {
			for (GQuery2CodeHandler handler : query2CodeMap) {
				if (handler.canHandle(query, sqlStatement)) {
					return handler.handle(query, sqlStatement);
				}
			}
		}
		return new GApiCodeImpl("", null);
	}
}
