package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts;

import jp.co.kccs.greenearth.framework.jdbc.entity.GEntitySelect;
import jp.co.kccs.greenearth.framework.jdbc.entity.GPKWhereExpression;
import jp.co.kccs.greenearth.framework.jdbc.entity.GUKWhereExpression;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GEntity;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GApiCode;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GApiCodeImpl;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GCompoundApiImpl;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GWhereApi;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GSqlStatement;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.GQuery2CodePartHandler;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import net.sf.jsqlparser.statement.Statement;

import java.util.Objects;

import static jp.co.kccs.greenearth.xform.code.jdbc.core.util.GJdbcToolsUtil.convertExpressionToString;

@AllArgsConstructor
@NoArgsConstructor
public class GSelect2CodeWhereHandler implements GQuery2CodePartHandler<GEntitySelect, Statement> {
	private String whereParamsName = "whereParams";

	@Override
	public GApiCode handle(GEntitySelect query, GSqlStatement<Statement> statement) {
		return createWhere(query, statement);
	}
	protected GApiCode createWhere(GEntitySelect entitySelect, GSqlStatement<Statement> statement) {
		if (Objects.isNull(entitySelect.getWhereExpression())) {
			return new GApiCodeImpl("", null);
		}
		if (entitySelect.getWhereExpression() instanceof GPKWhereExpression) {
			return new GApiCodeImpl(String.format(".wherePK(%s)", whereParamsName), new GCompoundApiImpl(null, GWhereApi.WHERE_PK));
		} else if (entitySelect.getWhereExpression() instanceof GUKWhereExpression) {
			GEntity mainEntity = statement.getMetadata().getEntities().get(entitySelect.getEntity().getName());
			StringBuilder uniqueKey = new StringBuilder();
			int i = 0;
			for (String key : mainEntity.getUniqueKeys().keySet().stream().sorted().toList()) {
				if (i == 0) {
					uniqueKey.append(String.format(".whereUK(\"%s\", %s)", key, whereParamsName));
				} else {
					uniqueKey.append(String.format("%n//.whereUK(\"%s\", %s)", key, whereParamsName));
				}
				i++;
			}
			return new GApiCodeImpl(uniqueKey.toString(), new GCompoundApiImpl(null, GWhereApi.WHERE_UK));
		} else if (Objects.nonNull(entitySelect.getWhereExpression())) {
			return new GApiCodeImpl(
					String.format(".where(%s)", convertExpressionToString(entitySelect.getWhereExpression(), whereParamsName)),
					new GCompoundApiImpl(null, GWhereApi.WHERE)
			);
		}
		return new GApiCodeImpl("", null);
	}
}
