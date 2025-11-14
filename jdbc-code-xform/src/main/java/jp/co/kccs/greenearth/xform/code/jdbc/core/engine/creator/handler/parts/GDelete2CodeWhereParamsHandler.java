package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts;

import jp.co.kccs.greenearth.framework.jdbc.GExpression;
import jp.co.kccs.greenearth.framework.jdbc.entity.GEntityDelete;
import jp.co.kccs.greenearth.framework.jdbc.entity.GPKWhereExpression;
import jp.co.kccs.greenearth.framework.jdbc.entity.GUKWhereExpression;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GColumn;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GApiCode;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GApiCodeImpl;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GCompoundApi;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GTerminatorApi;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GSqlStatement;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.GQuery2CodePartHandler;
import jp.co.kccs.greenearth.xform.code.jdbc.core.util.GJdbcToolsUtil;
import net.sf.jsqlparser.statement.Statement;

import java.util.List;
import java.util.Map;
import java.util.Objects;

import static jp.co.kccs.greenearth.xform.code.jdbc.core.util.GJdbcToolsUtil.createParamMap;
import static jp.co.kccs.greenearth.xform.code.jdbc.core.util.GJdbcToolsUtil.isExpMap;

public class GDelete2CodeWhereParamsHandler implements GQuery2CodePartHandler<GEntityDelete, Statement> {
	@Override
	public GApiCode handle(GEntityDelete query, GSqlStatement<Statement> statement) {
		return new GApiCodeImpl(createWhereRecord(query, statement.getApiType()), null);
	}

	protected String createWhereRecord(GEntityDelete query, GCompoundApi apiType) {
		if (query.getWhereExpression() instanceof GUKWhereExpression) {
			return createWhereUKRecord(query);
		} else if (query.getWhereExpression() instanceof GPKWhereExpression) {
			return createWherePKRecord(query);
		}
		return createWhereNormalRecord(query, apiType);

	}
	private String createWhereUKRecord(GEntityDelete query) {
		StringBuilder output = new StringBuilder();
		int i = 0;
		for (String uniqueKeyName : query.getEntity().getUniqueKeys().keySet().stream().sorted().toList()) {
			if (i == 0) {
				output.append(createWhereRecord(query.getEntity().getUniqueKeys().get(uniqueKeyName).getReferenceColumns()));
			} else {
				String uniqueKeyColumns = "/*" + createWhereRecordValues(query.getEntity().getUniqueKeys().get(uniqueKeyName).getReferenceColumns()) + "*/";
				String comment = String.format("//ユーニックキー「%s」用のカラム", uniqueKeyName);
				output.append(comment).append(System.lineSeparator()).append(uniqueKeyColumns).append(System.lineSeparator());
			}
			i++;
		}
		if (Objects.nonNull(query.getTargetRecordList())) {
			output.append("List<GRecord> whereParamsList = new ArrayList<>();").append(System.lineSeparator());
			output.append("whereParamsList.add(whereParams);").append(System.lineSeparator());
		}
		return output.toString();
	}
	private String createWherePKRecord(GEntityDelete query) {
		String output = createWhereRecord(query.getEntity().getPrimaryKey().getReferenceColumns());
		if (Objects.nonNull(query.getTargetRecordList())) {
			output += "List<GRecord> whereParamsList = new ArrayList<>();" + System.lineSeparator();
			output += "whereParamsList.add(whereParams);" + System.lineSeparator();
		}
		return output;
	}
	private String createWhereNormalRecord(GEntityDelete query, GCompoundApi apiType) {
		String output = "";
		if (isExpMap()) {
			Map<String, Object> whereParams = GJdbcToolsUtil.getParamsMapFromExpression(query.getWhereExpression());
			if (!whereParams.isEmpty()) {
				output += createWhereObjectMap(query.getWhereExpression(), isNotList(apiType));
			}
		} else {
			Object[] whereParams = GJdbcToolsUtil.getParamsFromExpression(query.getWhereExpression());
			if (whereParams.length > 0) {
				output += createWhereObject(whereParams.length, isNotList(apiType));
			}
		}

		return output;
	}
	private boolean isNotList(GCompoundApi apiType) {
		return apiType.getTerminatorType() == GTerminatorApi.EXECUTE;
	}
	private String createWhereRecord(List<GColumn> targetColumns) {
		return "GRecord whereParams = createRecord();" + System.lineSeparator() + createWhereRecordValues(targetColumns);
	}
	private String createWhereRecordValues(List<GColumn> targetColumns) {
		StringBuilder output = new StringBuilder();
		for (GColumn referenceColumn : targetColumns) {
			output.append(String.format("whereParams.setObject(\"%s\",);%n", referenceColumn.getName()));
		}
		return output.toString();
	}
	private String createWhereObject(int size, boolean isNotList) {
		String output = "";
		if (!isNotList) {
			output = String.format("Object[] whereParam = new Object[]{%s};%n", ",".repeat(size - 1));
			output += "List<Object[]> whereParams = new ArrayList<>();" + System.lineSeparator();
			output += "whereParams.add(whereParam);" + System.lineSeparator();
		} else {
			output = String.format("Object[] whereParams = new Object[]{%s};%n", ",".repeat(size - 1));
		}
		return output;
	}
	private String createWhereObjectMap(GExpression expression, boolean isNotList) {
		String output = "";
		if (!isNotList) {
			output = createParamMap(expression, "whereParam");
			output += "List<Map<String, Object>> whereParams = new ArrayList<>();" + System.lineSeparator();
			output += "whereParams.add(whereParam);" + System.lineSeparator();
		} else {
			output = createParamMap(expression, "whereParams");
		}
		return output;
	}
}
