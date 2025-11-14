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

import static jp.co.kccs.greenearth.xform.code.jdbc.core.util.GJdbcToolsUtil.convertExpressionToString;
import static jp.co.kccs.greenearth.xform.code.jdbc.core.util.GJdbcToolsUtil.getParamsFromExpression;

@AllArgsConstructor
@NoArgsConstructor
public class GSelect2CodeJoinHandler implements GQuery2CodePartHandler<GEntitySelect, Statement> {
	private String paramName = "joinParams";

	@Override
	public GApiCode handle(GEntitySelect query, GSqlStatement<Statement> statement) {
		return new GApiCodeImpl(createJoin(query), null);
	}


	protected String createJoin(GEntitySelect entitySelect) {
		List<String> joinList = new ArrayList<>();
		for (GJoinData gJoinData : entitySelect.getJoinList()) {
			if (gJoinData instanceof GForeignKeyJoinData gForeignKeyJoinData) {
				joinList.add(createJoinFK(gForeignKeyJoinData));
			} else if (gJoinData instanceof GExpressionJoinData expressionJoinData) {
				joinList.add(createJoinExpression(expressionJoinData));
			}
		}
		if (joinList.isEmpty()) {
			return "";
		}
		return String.join(System.lineSeparator(), joinList);
	}
	private String createJoinFK(GForeignKeyJoinData foreignKeyJoinData) {
		String output = "";
		if (foreignKeyJoinData.getJoinType() == GJoinData.JoinType.INNER_JOIN) {
			output += String.format(".innerJoinFK(\"%s\", \"%s\"", foreignKeyJoinData.getForeignKey().getName(), foreignKeyJoinData.getJoinEntityAlias());
		} else if (foreignKeyJoinData.getJoinType() == GJoinData.JoinType.LEFT_OUTER_JOIN) {
			output += String.format(".leftOuterJoinFK(\"%s\", \"%s\"", foreignKeyJoinData.getForeignKey().getName(), foreignKeyJoinData.getJoinEntityAlias());
		} else if (foreignKeyJoinData.getJoinType() == GJoinData.JoinType.RIGHT_OUTER_JOIN) {
			output += String.format(".rightOuterJoinFK(\"%s\", \"%s\"", foreignKeyJoinData.getForeignKey().getName(), foreignKeyJoinData.getJoinEntityAlias());
		}
		if (foreignKeyJoinData.getBindParams().length > 0) {
			output += String.format(",%s%s", paramName, foreignKeyJoinData.getJoinEntityAlias());
		}
		output += ")";
		return output;
	}
	private String createJoinExpression(GExpressionJoinData expressionJoinData) {
		String output = "";
		String whereParamsName = String.format("%s%s", paramName, expressionJoinData.getJoinEntityAlias());
		if (expressionJoinData.getJoinType() == GJoinData.JoinType.INNER_JOIN) {
			output += String.format(".innerJoin(\"%s\", \"%s\", %s)", expressionJoinData.getJoinEntity().getName(), expressionJoinData.getJoinEntityAlias(), convertExpressionToString(expressionJoinData.getExpression(), whereParamsName));
		} else if (expressionJoinData.getJoinType() == GJoinData.JoinType.RIGHT_OUTER_JOIN) {
			output += String.format(".rightOuterJoin(\"%s\", \"%s\", %s)", expressionJoinData.getJoinEntity().getName(), expressionJoinData.getJoinEntityAlias(), convertExpressionToString(expressionJoinData.getExpression(), whereParamsName));
		} else if (expressionJoinData.getJoinType() == GJoinData.JoinType.LEFT_OUTER_JOIN) {
			output += String.format(".leftOuterJoin(\"%s\", \"%s\", %s)", expressionJoinData.getJoinEntity().getName(), expressionJoinData.getJoinEntityAlias(), convertExpressionToString(expressionJoinData.getExpression(), whereParamsName));
		}
		return output;
	}
}
