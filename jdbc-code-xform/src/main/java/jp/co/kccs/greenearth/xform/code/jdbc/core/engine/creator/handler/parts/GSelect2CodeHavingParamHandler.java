package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts;

import jp.co.kccs.greenearth.framework.jdbc.entity.GEntitySelect;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GApiCode;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GApiCodeImpl;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GSqlStatement;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.GQuery2CodePartHandler;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import net.sf.jsqlparser.statement.Statement;

import static jp.co.kccs.greenearth.xform.code.jdbc.core.util.GJdbcToolsUtil.createParamMap;
import static jp.co.kccs.greenearth.xform.code.jdbc.core.util.GJdbcToolsUtil.getParamsFromExpression;
import static jp.co.kccs.greenearth.xform.code.jdbc.core.util.GJdbcToolsUtil.isExpMap;

@AllArgsConstructor
@NoArgsConstructor
public class GSelect2CodeHavingParamHandler implements GQuery2CodePartHandler<GEntitySelect, Statement> {
	private String paramName = "havingParam";
	@Override
	public GApiCode handle(GEntitySelect query, GSqlStatement<Statement> statement) {
		String output = "";
		if (isExpMap()) {
			output = createParamMap(query.getHavingExpression(), paramName);
		} else {
			Object[] havingParams = getParamsFromExpression(query.getHavingExpression());
			if (havingParams.length > 0) {
				output = String.format("Object[] %s = new Object[]{%s};", paramName, ",".repeat(havingParams.length - 1));
			}
		}
		return new GApiCodeImpl(output, null);
	}
}
