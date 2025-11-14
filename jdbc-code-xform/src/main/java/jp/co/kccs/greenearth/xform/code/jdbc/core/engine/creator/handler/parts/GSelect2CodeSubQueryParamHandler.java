package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts;

import jp.co.kccs.greenearth.framework.jdbc.GReplaceExpression;
import jp.co.kccs.greenearth.framework.jdbc.GSelect;
import jp.co.kccs.greenearth.framework.jdbc.entity.GEntitySelect;
import jp.co.kccs.greenearth.framework.jdbc.entity.GSelectColumn;
import jp.co.kccs.greenearth.framework.jdbc.entity.GXFormEntitySelect;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GApiCode;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GApiCodeImpl;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GSqlStatement;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.GQuery2CodePartHandler;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.GSelect2CodeHandler;
import net.sf.jsqlparser.statement.Statement;
import java.util.List;
import java.util.Objects;

public class GSelect2CodeSubQueryParamHandler implements GQuery2CodePartHandler<GEntitySelect, Statement> {


	@Override
	public GApiCode handle(GEntitySelect query, GSqlStatement<Statement> statement) {
		StringBuilder result = new StringBuilder();
		for (GSelectColumn selectColumn : query.getSelectColumns()) {
			if (selectColumn.getExpression() instanceof GReplaceExpression replaceExpression) {
				for (GSelect<?> select : replaceExpression.getSubQueryList()) {
					result.append(System.lineSeparator());
					result.append(getCodeHandler(select).handle((GEntitySelect) select, statement).getApiCode());
				}
			}
		}
		if (query.getWhereExpression() instanceof GReplaceExpression replaceExpression) {
			if (Objects.nonNull(replaceExpression.getSubQueryList())) {
				for (GSelect<?> select : replaceExpression.getSubQueryList()) {
					result.append(System.lineSeparator());
					result.append(getCodeHandler(select).handle((GEntitySelect) select, statement).getApiCode());
				}
			}

		}
		return new GApiCodeImpl(result.toString(), null);
	}

	private GSelect2CodeHandler getCodeHandler(GSelect<?> subQueryEntitySelect) {
		String subQueryName = ((GXFormEntitySelect) subQueryEntitySelect).getName();
		return new GSelect2CodeHandler(
				List.of(
						new GSelect2CodeUnionParamHandler(),
						new GSelect2CodeSubQueryParamHandler(),
						new GSelect2CodeHavingParamHandler(String.format("havingParams%s", subQueryName)),
						new GSelect2CodeWhereParamsHandler(String.format("whereParams%s", subQueryName)),
						new GSelect2CodeJoinParamsHandler(String.format("joinParams%s", subQueryName)),
						new GSelect2CodeSubQuerySelectHandler(String.format("%s", subQueryName)),
						new GSelect2CodeFieldsHandler(),
						new GSelect2CodeDistinctHandler(),
						new GSelect2CodeGroupByHandler(),
						new GSelect2CodeJoinHandler(String.format("joinParams%s", subQueryName)),
						new GSelect2CodeHavingHandler(String.format("havingParams%s", subQueryName)),
						new GSelect2CodeOrderByHandler(),
						new GSelect2CodeUnionHandler(),
						new GSelect2CodeWhereHandler(String.format("whereParams%s", subQueryName))
				)
		);
	}
}
