package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts;

import jp.co.kccs.greenearth.framework.jdbc.entity.GEntitySelect;
import jp.co.kccs.greenearth.framework.jdbc.entity.GExpressionJoinData;
import jp.co.kccs.greenearth.framework.jdbc.entity.GForeignKeyJoinData;
import jp.co.kccs.greenearth.framework.jdbc.entity.GJoinData;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GApiCode;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GApiCodeImpl;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GSqlStatement;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.GQuery2CodePartHandler;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import net.sf.jsqlparser.statement.Statement;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import static jp.co.kccs.greenearth.xform.code.jdbc.core.util.GJdbcToolsUtil.createParamMap;
import static jp.co.kccs.greenearth.xform.code.jdbc.core.util.GJdbcToolsUtil.getParamsFromExpression;
import static jp.co.kccs.greenearth.xform.code.jdbc.core.util.GJdbcToolsUtil.isExpMap;

@AllArgsConstructor
@NoArgsConstructor
public class GSelect2CodeJoinParamsHandler implements GQuery2CodePartHandler<GEntitySelect, Statement> {
	private String paramName = "joinParams";
	@Override
	public GApiCode handle(GEntitySelect query, GSqlStatement<Statement> statement) {
		return new GApiCodeImpl(createJoinParams(query), null);
	}
	protected String createJoinParams(GEntitySelect query) {
		List<String> joinParams = new ArrayList<>();
		for (GJoinData gJoinData : query.getJoinList()) {
			joinParams.add(createJoinParam(gJoinData));
		}
		if (joinParams.isEmpty()) {
			return "";
		}
		return joinParams.stream().filter(param-> !param.isEmpty()).collect(Collectors.joining(System.lineSeparator()));
	}
	private String createJoinParam(GJoinData joinData) {
		if (joinData instanceof GForeignKeyJoinData foreignKeyJoinData) {
			return createJoinParam(foreignKeyJoinData.getJoinEntityAlias(), foreignKeyJoinData.getBindParams().length);
		} else if (joinData instanceof GExpressionJoinData expressionJoinData) {
			if (isExpMap()) {
				return createParamMap(expressionJoinData.getExpression(), paramName);
			}
			return createJoinParam(expressionJoinData.getJoinEntityAlias(), getParamsFromExpression(expressionJoinData.getExpression()).length);
		}
		return null;
	}
	private String createJoinParam(String aliasName, int paramSize) {
		if (paramSize > 0) {
			return  String.format("Object[] %s%s = new Object[]{%s};", paramName, aliasName, ",".repeat(paramSize - 1));
		}
		return "";
	}
}
