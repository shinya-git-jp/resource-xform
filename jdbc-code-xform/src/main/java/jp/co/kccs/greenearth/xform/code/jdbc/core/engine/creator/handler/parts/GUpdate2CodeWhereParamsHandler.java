package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts;

import jp.co.kccs.greenearth.framework.jdbc.entity.GEntityUpdate;
import jp.co.kccs.greenearth.framework.jdbc.entity.GPKWhereExpression;
import jp.co.kccs.greenearth.framework.jdbc.entity.GUKWhereExpression;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GApiCode;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GApiCodeImpl;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GSqlStatement;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.GQuery2CodePartHandler;
import jp.co.kccs.greenearth.xform.code.jdbc.core.util.GJdbcToolsUtil;
import net.sf.jsqlparser.statement.Statement;

import static jp.co.kccs.greenearth.xform.code.jdbc.core.util.GJdbcToolsUtil.createParamMap;
import static jp.co.kccs.greenearth.xform.code.jdbc.core.util.GJdbcToolsUtil.isExpMap;

public class GUpdate2CodeWhereParamsHandler implements GQuery2CodePartHandler<GEntityUpdate, Statement> {
	@Override
	public GApiCode handle(GEntityUpdate query, GSqlStatement<Statement> statement) {
		return new GApiCodeImpl(createWhereParams(query), null);
	}
	protected String createWhereParams(GEntityUpdate query) {
		StringBuilder output = new StringBuilder();
		if (!(query.getWhereExpression() instanceof GUKWhereExpression) && !(query.getWhereExpression() instanceof GPKWhereExpression)) {
			if (isExpMap()) {
				output.append(createParamMap(query.getWhereExpression(), "whereParams"));
			} else {
				Object[] whereParams = GJdbcToolsUtil.getParamsFromExpression(query.getWhereExpression());
				if (whereParams.length > 0) {
					output.append(String.format("Object[] whereParams = new Object[]{%s};", ",".repeat(whereParams.length - 1)));
				}
			}

		}
		return output.toString();
	}
}
