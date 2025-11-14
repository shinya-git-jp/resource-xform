package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts;

import jp.co.kccs.greenearth.framework.jdbc.entity.GEntityUpdate;
import jp.co.kccs.greenearth.framework.jdbc.entity.GPKWhereExpression;
import jp.co.kccs.greenearth.framework.jdbc.entity.GUKWhereExpression;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GEntity;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GApiCode;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GApiCodeImpl;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GCompoundApiImpl;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GWhereApi;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GSqlStatement;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.GQuery2CodePartHandler;
import jp.co.kccs.greenearth.xform.code.jdbc.core.util.GJdbcToolsUtil;
import net.sf.jsqlparser.statement.Statement;

import java.util.Objects;

public class GUpdate2CodeWhereHandler implements GQuery2CodePartHandler<GEntityUpdate, Statement> {
	@Override
	public GApiCode handle(GEntityUpdate query, GSqlStatement<Statement> statement) {
		return createWhere(query, statement);
	}
	protected GApiCode createWhere(GEntityUpdate query, GSqlStatement<Statement> statement) {
		if (query.getWhereExpression() instanceof GUKWhereExpression) {
			GEntity mainEntity = statement.getMetadata().getEntities().get(query.getEntity().getName());
			StringBuilder uniqueKey = new StringBuilder();
			int i = 0;
			for (String key : mainEntity.getUniqueKeys().keySet().stream().sorted().toList()) {
				if (i == 0) {
					uniqueKey.append(String.format(".whereUK(\"%s\")", key));
				} else {
					uniqueKey.append(String.format("%n//.whereUK(\"%s\")", key));
				}
				i++;
			}
			return new GApiCodeImpl(uniqueKey.toString(), new GCompoundApiImpl(null, GWhereApi.WHERE_UK));
		} else if (query.getWhereExpression() instanceof GPKWhereExpression) {
			return new GApiCodeImpl(".wherePK()", new GCompoundApiImpl(null, GWhereApi.WHERE_PK));
		} else if (Objects.nonNull(query.getWhereExpression())) {
			return new GApiCodeImpl(
					String.format(".where(%s)", GJdbcToolsUtil.convertExpressionToString(query.getWhereExpression(), "whereParams")),
					new GCompoundApiImpl(null, GWhereApi.WHERE));
		}
		return new GApiCodeImpl("", null);
	}
}
