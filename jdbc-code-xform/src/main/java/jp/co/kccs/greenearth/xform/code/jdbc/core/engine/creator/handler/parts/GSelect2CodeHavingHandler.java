package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts;

import jp.co.kccs.greenearth.framework.jdbc.entity.GEntitySelect;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GApiCode;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GApiCodeImpl;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GSqlStatement;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.GQuery2CodePartHandler;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import net.sf.jsqlparser.statement.Statement;
import java.util.Objects;

import static jp.co.kccs.greenearth.xform.code.jdbc.core.util.GJdbcToolsUtil.convertExpressionToString;

@AllArgsConstructor
@NoArgsConstructor
public class GSelect2CodeHavingHandler implements GQuery2CodePartHandler<GEntitySelect, Statement> {
	private String havingParamsName = "havingParams";

	@Override
	public GApiCode handle(GEntitySelect query, GSqlStatement<Statement> statement) {
		if (Objects.nonNull(query.getHavingExpression())) {
			return new GApiCodeImpl(
					String.format(".having(%s)", convertExpressionToString(query.getHavingExpression(), havingParamsName)),
					null
			);
		}
		return new GApiCodeImpl("", null);
	}

}
