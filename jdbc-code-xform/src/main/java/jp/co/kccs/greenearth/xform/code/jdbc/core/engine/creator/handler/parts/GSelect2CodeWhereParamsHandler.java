package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts;

import jp.co.kccs.greenearth.framework.jdbc.entity.GEntitySelect;
import jp.co.kccs.greenearth.framework.jdbc.entity.GPKWhereExpression;
import jp.co.kccs.greenearth.framework.jdbc.entity.GUKWhereExpression;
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
public class GSelect2CodeWhereParamsHandler implements GQuery2CodePartHandler<GEntitySelect, Statement> {
	private String whereParamsName = "whereParams";

	@Override
	public GApiCode handle(GEntitySelect select, GSqlStatement<Statement> statement) {
		return new GApiCodeImpl(createWhereParams(select), null);
	}
	protected String createWhereParams(GEntitySelect query) {
		if (!isExpMap() || query.getWhereExpression() instanceof GPKWhereExpression || query.getWhereExpression() instanceof GUKWhereExpression) {
			Object[] whereParams = getParamsFromExpression(query.getWhereExpression());
			if (whereParams.length > 0) {
				return String.format("Object[] %s = new Object[]{%s};", whereParamsName, ",".repeat(whereParams.length - 1));
			}
		} else {
			return createParamMap(query.getWhereExpression(), whereParamsName);
		}

		return "";
	}
}
