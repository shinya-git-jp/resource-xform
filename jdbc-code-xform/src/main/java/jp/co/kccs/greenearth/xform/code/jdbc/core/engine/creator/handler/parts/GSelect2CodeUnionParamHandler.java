package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts;

import jp.co.kccs.greenearth.commons.collection.GPair;
import jp.co.kccs.greenearth.framework.jdbc.GSelect;
import jp.co.kccs.greenearth.framework.jdbc.entity.GEntitySelect;
import jp.co.kccs.greenearth.framework.jdbc.entity.GXFormEntitySelect;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GApiCode;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GApiCodeImpl;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GSqlStatement;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.GQuery2CodePartHandler;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.GSelect2CodeHandler;
import net.sf.jsqlparser.statement.Statement;

import java.util.List;

public class GSelect2CodeUnionParamHandler implements GQuery2CodePartHandler<GEntitySelect, Statement> {
	@Override
	public GApiCode handle(GEntitySelect query, GSqlStatement<Statement> statement) {
		StringBuilder output = new StringBuilder();
		for (GPair<GSelect<?>, Boolean> gSelectBooleanGPair : query.getUnionList()) {
			if (gSelectBooleanGPair.getFirst() instanceof GXFormEntitySelect unionEntitySelect) {
				output.append(System.lineSeparator());
				output.append(getCodeHandler(unionEntitySelect).handle(unionEntitySelect, statement).getApiCode());
			}
		}
		return new GApiCodeImpl(output.toString(), null);
	}
	private GSelect2CodeHandler getCodeHandler(GSelect<?> unionEntitySelect) {
		String unionName = ((GXFormEntitySelect) unionEntitySelect).getName();
		return new GSelect2CodeHandler(
				List.of(
						new GSelect2CodeUnionParamHandler(),
						new GSelect2CodeSubQueryParamHandler(),
						new GSelect2CodeHavingParamHandler(String.format("havingParams%s", unionName)),
						new GSelect2CodeWhereParamsHandler(String.format("whereParams%s", unionName)),
						new GSelect2CodeJoinParamsHandler(String.format("joinParams%s", unionName)),
						new GSelect2CodeSubQuerySelectHandler(String.format("%s", unionName)),
						new GSelect2CodeFieldsHandler(),
						new GSelect2CodeDistinctHandler(),
						new GSelect2CodeGroupByHandler(),
						new GSelect2CodeJoinHandler(String.format("joinParams%s", unionName)),
						new GSelect2CodeHavingHandler(String.format("havingParams%s", unionName)),
						new GSelect2CodeOrderByHandler(),
						new GSelect2CodeUnionHandler(),
						new GSelect2CodeWhereHandler(String.format("whereParams%s", unionName))
				)
		);
	}
}
