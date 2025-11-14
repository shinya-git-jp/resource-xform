package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts;

import jp.co.kccs.greenearth.framework.jdbc.entity.GEntitySelect;
import jp.co.kccs.greenearth.xform.code.jdbc.core.*;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GSqlStatement;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.GQuery2CodePartHandler;
import net.sf.jsqlparser.statement.Statement;

import java.util.Objects;

public class GSelect2CodeSelectHandler implements GQuery2CodePartHandler<GEntitySelect, Statement> {
	@Override
	public GApiCode handle(GEntitySelect query, GSqlStatement<Statement> statement) {
		return new GApiCodeImpl(createSelect(query, statement.getApiType()), null);
	}

	protected String createSelect(GEntitySelect query, GCompoundApi apiType) {
		String output = createSelectReturnType(apiType);
		if (Objects.nonNull(query.getEntityAlias())) {
			output += String.format("select(\"%s\", \"%s\")", query.getEntity().getName(), query.getEntityAlias());
		} else {
			output += String.format("select(\"%s\")", query.getEntity().getName());
		}
		return output;
	}
	protected String createSelectReturnType(GCompoundApi apiType) {
		if (apiType.getTerminatorType() == GTerminatorApi.FIND_LIST) {
			return  "List<GRecord> result = ";
		} else if (apiType.getTerminatorType() == GTerminatorApi.FIND_RECORD) {
			return  "GRecord result = ";
		}
		return  "GRecordSet result = ";
	}

}
