package jp.co.kccs.greenearth.xform.code.jdbc.core.util;

import com.github.vertical_blank.sqlformatter.SqlFormatter;
import com.github.vertical_blank.sqlformatter.core.FormatConfig;
import jp.co.kccs.greenearth.commons.collection.GListMap;
import jp.co.kccs.greenearth.framework.jdbc.GAssembledFactorExpression;
import jp.co.kccs.greenearth.framework.jdbc.GExpression;
import jp.co.kccs.greenearth.framework.jdbc.GExpressionFactor;
import jp.co.kccs.greenearth.framework.jdbc.GReplaceExpression;
import jp.co.kccs.greenearth.framework.jdbc.GSelect;
import jp.co.kccs.greenearth.framework.jdbc.entity.GEntitySelect;
import jp.co.kccs.greenearth.framework.jdbc.entity.GPKWhereExpression;
import jp.co.kccs.greenearth.framework.jdbc.entity.GUKWhereExpression;
import jp.co.kccs.greenearth.framework.jdbc.entity.GXFormEntitySelect;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GColumn;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GEntity;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GForeignKey;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GJoinColumn;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GPrimaryKey;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GUniqueKey;
import jp.co.kccs.greenearth.xform.code.jdbc.configuration.GCodeTransformSetting;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GCompoundApi;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GLikeType;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GTrimType;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GWhereApi;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GSqlStatement;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.GFunction;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.GLikeExpression;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.GOptionalColumnExpression;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.GParenthesedSelect;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.GTrimFunction;
import jp.co.kccs.greenearth.xform.configuration.GXFormSettingHolder;
import net.sf.jsqlparser.expression.BinaryExpression;
import net.sf.jsqlparser.expression.Expression;
import net.sf.jsqlparser.expression.Function;
import net.sf.jsqlparser.expression.JdbcParameter;
import net.sf.jsqlparser.expression.NotExpression;
import net.sf.jsqlparser.expression.TrimFunction;
import net.sf.jsqlparser.expression.operators.conditional.AndExpression;
import net.sf.jsqlparser.expression.operators.conditional.OrExpression;
import net.sf.jsqlparser.expression.operators.relational.EqualsTo;
import net.sf.jsqlparser.expression.operators.relational.ExpressionList;
import net.sf.jsqlparser.expression.operators.relational.InExpression;
import net.sf.jsqlparser.expression.operators.relational.IsNullExpression;
import net.sf.jsqlparser.expression.operators.relational.LikeExpression;
import net.sf.jsqlparser.expression.operators.relational.ParenthesedExpressionList;
import net.sf.jsqlparser.schema.Column;
import net.sf.jsqlparser.schema.Table;
import net.sf.jsqlparser.statement.Statement;
import net.sf.jsqlparser.statement.select.ParenthesedSelect;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Random;
import java.util.stream.Collectors;

import static jp.co.kccs.greenearth.framework.jdbc.GQueryAssistants.$;
import static jp.co.kccs.greenearth.framework.jdbc.GQueryAssistants.NOT;
import static jp.co.kccs.greenearth.framework.jdbc.GQueryAssistants.exp;
import static jp.co.kccs.greenearth.framework.jdbc.GQueryAssistants.expMap;
import static jp.co.kccs.greenearth.framework.jdbc.GQueryAssistants.querys;

public class GJdbcToolsUtil {

	public static String reformatSql(String sql) {
		return SqlFormatter.format(sql,
					FormatConfig.builder()
						.indent("    ")
						.maxColumnLength(1000)
						.build());
	}
	public static List<Column> getWhereColumns(Expression expression) {
		if (Objects.isNull(expression)) {
			return Collections.emptyList();
		}
		List<Column> columns = new ArrayList<>();
		if (expression instanceof Column) {
			columns.add((Column) expression);
		} else if (BinaryExpression.class.isAssignableFrom(expression.getClass())) {
			BinaryExpression binaryExpression = (BinaryExpression) expression;
			columns.addAll(getWhereColumns(binaryExpression.getLeftExpression()));
			columns.addAll(getWhereColumns(binaryExpression.getRightExpression()));
		} else if (InExpression.class.isAssignableFrom(expression.getClass())) {
			InExpression inExpression = (InExpression) expression;
			columns.addAll(getWhereColumns(inExpression.getLeftExpression()));
			columns.addAll(getWhereColumns(inExpression.getRightExpression()));
		} else if (TrimFunction.class.isAssignableFrom(expression.getClass())) {
			TrimFunction trimFunction = (TrimFunction) expression;
			columns.addAll(getWhereColumns(trimFunction.getExpression()));
		} else if (Function.class.isAssignableFrom(expression.getClass())) {
			Function function = (Function) expression;
			for (Expression ex : function.getParameters()) {
				columns.addAll(getWhereColumns(ex));
			}
		} else if (ExpressionList.class.isAssignableFrom(expression.getClass())) {
			for (Expression ex : (ExpressionList<?>) expression) {
				columns.addAll(getWhereColumns(ex));
			}
		} else if (NotExpression.class.isAssignableFrom(expression.getClass())) {
			NotExpression notExpression = (NotExpression) expression;
			columns.addAll(getWhereColumns(notExpression));
		}
		return columns;
	}
	public static GUniqueKey getFirstUniqueKey(Map<String, GUniqueKey> uniqueKeyMap) {
		if (Objects.nonNull(uniqueKeyMap)) {
			List<String> sortedKeys = new ArrayList<>(uniqueKeyMap.keySet());
			Collections.sort(sortedKeys);
			String firstKey = sortedKeys.isEmpty() ? null : sortedKeys.get(0);
			return uniqueKeyMap.get(firstKey);
		}
		return null;
	}
	public static boolean isWherePK(GCompoundApi apiType) {
		return apiType.getWhereType() == GWhereApi.WHERE_PK;
	}
	public static boolean isWhereUK(GCompoundApi apiType) {
		return apiType.getWhereType() == GWhereApi.WHERE_UK;
	}
	public static boolean isWhere(GCompoundApi apiType) {
		return apiType.getWhereType() == GWhereApi.WHERE;
	}
	public static int countExpressionJdbcParameter(Expression expression) {
		if (Objects.isNull(expression)) {
			return 0;
		}
		int count = 0;
		if (expression instanceof JdbcParameter) {
			count += 1;
		} else if (BinaryExpression.class.isAssignableFrom(expression.getClass())) {
			BinaryExpression binaryExpression = (BinaryExpression) expression;
			count += countExpressionJdbcParameter(binaryExpression.getLeftExpression());
			count += countExpressionJdbcParameter(binaryExpression.getRightExpression());
		} else if (InExpression.class.isAssignableFrom(expression.getClass())) {
			InExpression inExpression = (InExpression) expression;
			count += countExpressionJdbcParameter(inExpression.getLeftExpression());
			count += countExpressionJdbcParameter(inExpression.getRightExpression());
		} else if (TrimFunction.class.isAssignableFrom(expression.getClass())) {
			TrimFunction trimFunction = (TrimFunction) expression;
			count += countExpressionJdbcParameter(trimFunction.getExpression());
		} else if (Function.class.isAssignableFrom(expression.getClass())) {
			Function function = (Function) expression;
			for (Expression ex : function.getParameters()) {
				count += countExpressionJdbcParameter(ex);
			}
		} else if (ExpressionList.class.isAssignableFrom(expression.getClass())) {
			for (Expression ex : (ExpressionList<?>) expression) {
				count += countExpressionJdbcParameter(ex);
			}
		}
		return count;
	}
	public static GPrimaryKey getMatchedPrimaryKey(GEntity entity, Expression expression, String sqlMainTableName) {
		List<Column> whereColumns = GJdbcToolsUtil.getWhereColumns(expression);
		if (Objects.nonNull(entity)) {
			GPrimaryKey primaryKey = entity.getPrimaryKey();
			Map<String, GColumn> pkMap = new HashMap<>();
			if (whereColumns.isEmpty()) {
				return null;
			}
			if (primaryKey.getReferenceColumns().isEmpty()) {
				return null;
			}
			primaryKey.getReferenceColumns().forEach(col-> {
				pkMap.put(String.format("%s.%s", col.getEntity().getName(), col.getName()), col);
			});
			for (Column column : whereColumns) {
				if (!pkMap.containsKey(String.format("%s.%s", Objects.isNull(column.getTable()) ? sqlMainTableName : column.getTable().getName(), column.getColumnName()))) {
					return null;
				}
			}
			return primaryKey;
		}
		return null;
	}
	public static GUniqueKey getMatchedUniqueKey(GEntity entity, Expression expression, String sqlMainTableName) {
		List<Column> whereColumns = GJdbcToolsUtil.getWhereColumns(expression);
		if (Objects.nonNull(entity)) {
			Map<String, GUniqueKey> uniqueKeys = entity.getUniqueKeys();
			Map<GUniqueKey, Map<String, GColumn>> uniqueKeyMaps = new HashMap<>();

			if (whereColumns.isEmpty()) {
				return null;
			}

			uniqueKeys.forEach((key, value) -> {
				Map<String, GColumn> uniqueKeyMap = new HashMap<>();
				value.getReferenceColumns().forEach(col -> {
					uniqueKeyMap.put(String.format("%s.%s", col.getEntity().getName(), col.getName()), col);
				});
				uniqueKeyMaps.put(value, uniqueKeyMap);
			});
			for (Map.Entry<GUniqueKey, Map<String, GColumn>> ukMap : uniqueKeyMaps.entrySet()) {
				boolean notMatch = false;
				for (Column column : whereColumns) {
					if (!ukMap.getValue().containsKey(String.format("%s.%s", Objects.isNull(column.getTable()) ? sqlMainTableName : column.getTable().getName(), column.getColumnName()))) {
						notMatch = true;
						break;
					}
				}
				if (!notMatch && ukMap.getValue().size() == whereColumns.size()) {
					return ukMap.getKey();
				}
			}
		}
		return null;
	}
	public static GForeignKey getMatchedForeignKey(GEntity entity, Expression expression, GEntitySelect select, Table joinTable) {
		if (Objects.nonNull(entity)) {
			for (Map.Entry<String, GForeignKey> fk : entity.getForeignKeys().entrySet()) {
				List<GJoinColumn> joinColumns = fk.getValue().getJoinColumns();
				if (isJoinColumnMatch(expression, joinColumns, select, joinTable)) {
					return fk.getValue();
				}
			}
		}

		return null;
	}
	private static Map<String, Expression> getJoinColumnFromExpression(Expression expression) {
		Map<String, Expression> joinColumns = new HashMap<>();
		if (expression instanceof EqualsTo equalsTo) {
			Column leftColumn = (Column) equalsTo.getLeftExpression();
			String leftJoinColumnName = String.format("%s.%s", leftColumn.getTable().getName().toLowerCase(), leftColumn.getColumnName().toLowerCase());
			if (equalsTo.getRightExpression() instanceof Column rightColumn) {
				String rightJoinColumnName = String.format("%s.%s", rightColumn.getTable().getName().toLowerCase(), rightColumn.getColumnName().toLowerCase());
				joinColumns.put(concatenateAlphabetically(leftJoinColumnName, rightJoinColumnName), equalsTo);
			} else if (equalsTo.getRightExpression() instanceof JdbcParameter) {
				String rightJoinColumnName = "?";
				joinColumns.put(concatenateAlphabetically(leftJoinColumnName, rightJoinColumnName), equalsTo);
			}
		} else if (expression instanceof IsNullExpression isNullExpression) {
			Column leftColumn = (Column) isNullExpression.getLeftExpression();
			String leftJoinColumnName = String.format("%s.%s", leftColumn.getTable().getName().toLowerCase(), leftColumn.getColumnName().toLowerCase());
			String rightJoinColumnName = "null";
			joinColumns.put(concatenateAlphabetically(leftJoinColumnName, rightJoinColumnName), isNullExpression);
		}
		else if (expression instanceof AndExpression andExpression) {
			joinColumns.putAll(getJoinColumnFromExpression(andExpression.getLeftExpression()));
			joinColumns.putAll(getJoinColumnFromExpression(andExpression.getRightExpression()));
		}
		return joinColumns;
	}
	private static Map<String, GJoinColumn> mappingJoinColumns(List<GJoinColumn> joinColumns, GEntitySelect entitySelect, Table joinTable) {
		Map<String, GJoinColumn> joinColumnMap = new HashMap<>();
		joinColumns.forEach(joinColumn -> {
			String srcEntity = null;
			String refEntity = null;
			if (Objects.nonNull(joinColumn.getSourceColumn())) {
				srcEntity = joinColumn.getSourceColumn().getEntity().getName();
				if (joinColumn.getSourceColumn().getEntity().getName().equals(entitySelect.getEntity().getName())) {
					if (Objects.isNull(entitySelect.getEntityAlias())) {
						srcEntity = entitySelect.getEntity().getName();
					} else {
						srcEntity = entitySelect.getEntityAlias();
					}
				}
			}
			if (Objects.nonNull(joinColumn.getReferenceColumn())) {
				refEntity = joinColumn.getReferenceColumn().getEntity().getName();
				if (joinColumn.getReferenceColumn().getEntity().getName().equals(joinTable.getName())) {
					refEntity = joinTable.getAlias().getName();
				}
			}

			if (joinColumn.isUseBindParameter() || Objects.nonNull(joinColumn.getConstValue())) {
				String column = null;
				if (Objects.isNull(joinColumn.getReferenceColumn())) {
					column = String.format("%s.%s", srcEntity.toLowerCase(), joinColumn.getSourceColumn().getName().toLowerCase());
				} else if (Objects.isNull(joinColumn.getSourceColumn())) {
					column = String.format("%s.%s", refEntity.toLowerCase(), joinColumn.getReferenceColumn().getName().toLowerCase());
				}
				joinColumnMap.put(concatenateAlphabetically(column, "?"), joinColumn);
			} else if (joinColumn.getIsNull()) {
				String column = String.format("%s.%s", refEntity.toLowerCase(), joinColumn.getReferenceColumn().getName().toLowerCase());
				joinColumnMap.put(concatenateAlphabetically(column, "null"), joinColumn);
			} else {
				if (Objects.nonNull(srcEntity)) {

				}
				String sourceColumn = String.format("%s.%s", srcEntity.toLowerCase(), joinColumn.getSourceColumn().getName().toLowerCase());
				String refColumn = String.format("%s.%s", refEntity.toLowerCase(), joinColumn.getReferenceColumn().getName().toLowerCase());
				joinColumnMap.put(concatenateAlphabetically(sourceColumn, refColumn), joinColumn);
			}
		});
		return joinColumnMap;
	}
	private static boolean isJoinColumnMatch(Expression expression, List<GJoinColumn> joinColumns, GEntitySelect entity, Table joinTable) {
		Map<String, Expression> expressionColumnMap = getJoinColumnFromExpression(expression);
		Map<String, GJoinColumn> joinColumnMap = mappingJoinColumns(joinColumns, entity, joinTable);
		if (expressionColumnMap.size() != joinColumns.size()) {
			return false;
		}
		for (Map.Entry<String, Expression> stringExpressionEntry : expressionColumnMap.entrySet()) {
			joinColumnMap.remove(stringExpressionEntry.getKey());
		}
		return joinColumnMap.isEmpty();
	}
	private static String concatenateAlphabetically(String str1, String str2) {
		if (Objects.isNull(str1)) {
			return str2;
		} else if (Objects.isNull(str2)) {
			return str1;
		}
		return str1.compareTo(str2) < 0 ? str1 + str2 : str2 + str1;
	}
	public static GExpression createExpression(Expression expression, GSqlStatement<Statement> sqlStatement) {
		if (isExpMap()) {
			return createExpressionMap(expression, createParams(expression), sqlStatement);
		}
		return createExpression(expression, (Object[]) createParams(expression), sqlStatement);
	}
	public static GExpression createExpression(Expression expression, Object[] params, GSqlStatement<Statement> sqlStatement) {
		if (Objects.isNull(expression)) {
			return null;
		}
		List<GSelect<?>> subQueryParams = new ArrayList<>();
		expression = processSubQuery(expression, subQueryParams);
		expression = removeScheme(expression);
		expression = processFunction(expression);
		if (!sqlStatement.getMetadata().getOptionalWhereColumns().isEmpty()) {
			expression = processOptionalExpression(expression, sqlStatement.getMetadata().getOptionalWhereColumns());
		}
		if (!sqlStatement.getMetadata().getTrimValueWhereColumns().isEmpty()) {
			expression = processTrimExpression(expression, sqlStatement.getMetadata().getTrimValueWhereColumns(), true);
		}
		if (!sqlStatement.getMetadata().getTrimColumnWhereColumns().isEmpty()) {
			expression = processTrimExpression(expression, sqlStatement.getMetadata().getTrimColumnWhereColumns(), false);
		}
		if (!sqlStatement.getMetadata().getLikeWhereColumns().isEmpty()) {
			expression = processLikeFunction(expression, sqlStatement.getMetadata().getLikeWhereColumns());
		}
//		if (!sqlStatement.getMetadata().getOptionalWhereColumns().values().stream().filter(optional-> optional).toList().isEmpty()) {
//			return exp(createExpressionFactor(expression), querys(subQueryParams.toArray(GXFormEntitySelect[]::new)), params);
//		}
		return exp(createExpressionFactor(expression, null), querys(subQueryParams.toArray(GXFormEntitySelect[]::new)), params);
	}
	public static GExpression createExpressionMap(Expression expression, Map<String, Object> params, GSqlStatement<Statement> sqlStatement) {
		if (Objects.isNull(expression)) {
			return null;
		}
		List<GSelect<?>> subQueryParams = new ArrayList<>();
		expression = processSubQuery(expression, subQueryParams);
		expression = removeScheme(expression);
		expression = processFunction(expression);
		if (!sqlStatement.getMetadata().getOptionalWhereColumns().isEmpty()) {
			expression = processOptionalExpression(expression, sqlStatement.getMetadata().getOptionalWhereColumns());
		}
		if (!sqlStatement.getMetadata().getTrimValueWhereColumns().isEmpty()) {
			expression = processTrimExpression(expression, sqlStatement.getMetadata().getTrimValueWhereColumns(), true);
		}
		if (!sqlStatement.getMetadata().getTrimColumnWhereColumns().isEmpty()) {
			expression = processTrimExpression(expression, sqlStatement.getMetadata().getTrimColumnWhereColumns(), false);
		}
		if (!sqlStatement.getMetadata().getLikeWhereColumns().isEmpty()) {
			expression = processLikeFunction(expression, sqlStatement.getMetadata().getLikeWhereColumns());
		}
		expression = replaceParameter(expression, params, sqlStatement, null);

//		if (!sqlStatement.getMetadata().getOptionalWhereColumns().values().stream().filter(optional-> optional).toList().isEmpty()) {
//			return expMap($(expression.toString()), querys(subQueryParams.toArray(GXFormEntitySelect[]::new)), params);
//		}
		return expMap(createExpressionFactor(expression, null), querys(subQueryParams.toArray(GXFormEntitySelect[]::new)), params);
	}
	public static GExpressionFactor createExpressionFactor(Expression expression, Expression parent) {
		if (expression instanceof AndExpression andExpression) {
			return createExpressionFactor(andExpression.getLeftExpression(), andExpression).AND(createExpressionFactor(andExpression.getRightExpression(), andExpression));
		} else if (expression instanceof OrExpression orExpression) {
			return createExpressionFactor(orExpression.getLeftExpression(), orExpression).OR(createExpressionFactor(orExpression.getRightExpression(), orExpression));
		} else if (expression instanceof NotExpression notExpression) {
			return NOT(createExpressionFactor(notExpression.getExpression(), notExpression));
		} else if (expression instanceof ParenthesedExpressionList<?> parenthesedExpressionList) {
			if (parent instanceof NotExpression) {
				return createExpressionFactor(parenthesedExpressionList.get(0), parenthesedExpressionList);
			}
			return $(createExpressionFactor(parenthesedExpressionList.get(0), parenthesedExpressionList));
		}
		return $(expression.toString());
	}
	private static Expression replaceParameter(Expression expression, Map<String, Object> params, GSqlStatement<Statement> sqlStatement, String parentColumnName) {
		if (Objects.isNull(expression)) {
			return expression;
		}
		if (expression instanceof JdbcParameter jdbcParameter) {
			jdbcParameter.setParameterCharacter(":" + parentColumnName);
			params.put(parentColumnName, null);
			return jdbcParameter;
		} else if (expression instanceof GOptionalColumnExpression optionalColumnExpression) {
			optionalColumnExpression.setExpression(replaceParameter(optionalColumnExpression.getExpression(), params, sqlStatement, parentColumnName));
		} else if (expression instanceof GLikeExpression likeExpression) {
			likeExpression.setExpression((LikeExpression) replaceParameter(likeExpression.getExpression(), params, sqlStatement, parentColumnName));;
		} else if (BinaryExpression.class.isAssignableFrom(expression.getClass())) {
			BinaryExpression binaryExpression = (BinaryExpression) expression;
			Expression leftExpression = binaryExpression.getLeftExpression();
			if (leftExpression instanceof Column column) {
				binaryExpression.setRightExpression(replaceParameter(binaryExpression.getRightExpression(), params, sqlStatement, getColumnName(column)));
				return binaryExpression;
			} else if (leftExpression instanceof GTrimFunction trimFunction) {
				if (trimFunction.getExpression() instanceof Column column) {
					binaryExpression.setRightExpression(replaceParameter(binaryExpression.getRightExpression(), params, sqlStatement, getColumnName(column)));
					return binaryExpression;
				}
			}
			binaryExpression.setRightExpression(replaceParameter(binaryExpression.getRightExpression(), params, sqlStatement, parentColumnName));
			binaryExpression.setLeftExpression(replaceParameter(binaryExpression.getLeftExpression(), params, sqlStatement, parentColumnName));
			return binaryExpression;
		} else if (InExpression.class.isAssignableFrom(expression.getClass())) {
			InExpression inExpression = (InExpression) expression;
			Expression leftExpression = inExpression.getLeftExpression();
			if (leftExpression instanceof Column column) {
				inExpression.setRightExpression(replaceParameter(inExpression.getRightExpression(), params, sqlStatement, getColumnName(column)));
			} else if (leftExpression instanceof GTrimFunction trimFunction) {
				if (trimFunction.getExpression() instanceof Column column) {
					inExpression.setRightExpression(replaceParameter(inExpression.getRightExpression(), params, sqlStatement, getColumnName(column)));
					return inExpression;
				}
			}
			return inExpression;
		} else if (TrimFunction.class.isAssignableFrom(expression.getClass())) {
			GTrimFunction trimFunction = (GTrimFunction) expression;
			trimFunction.setExpression(replaceParameter(trimFunction.getExpression(), params, sqlStatement, parentColumnName));
			return trimFunction;
		} else if (ExpressionList.class.isAssignableFrom(expression.getClass())) {
			ExpressionList<Expression> expressionList = (ExpressionList<Expression>) expression;
			for (int i = 0; i < expressionList.size(); i++) {
				expressionList.set(i, replaceParameter(expressionList.get(i), params, sqlStatement, parentColumnName));
			}
			return expressionList;
		} else if (expression instanceof NotExpression notExpression) {
			notExpression.setExpression(replaceParameter(notExpression.getExpression(), params, sqlStatement, parentColumnName));
			return notExpression;
		} else if (Function.class.isAssignableFrom(expression.getClass())) {
			Function function = (Function) expression;
			ExpressionList<Expression> expressionList = (ExpressionList<Expression>) function.getParameters();
			for (int i = 0; i < expressionList.size(); i++) {
				expressionList.set(i, replaceParameter(expressionList.get(i), params, sqlStatement, parentColumnName));
			}
			function.setParameters(expressionList);
		}
		return expression;
	}
	private static Expression processTrimExpression(Expression expression, GListMap<GColumn, GTrimType> trimColumns, boolean isValue) {
		if (expression instanceof BinaryExpression binaryExpression) {
			if (binaryExpression.getLeftExpression() instanceof Column column) {
				GColumn matchedColumn = getMatchedColumn(trimColumns.keySet().stream().toList(), column);
				if (Objects.nonNull(matchedColumn)) {
					GTrimType trimType = trimColumns.get(matchedColumn);
					if (Objects.nonNull(trimType)) {
						if (isValue) {
							binaryExpression.setRightExpression(new GTrimFunction(binaryExpression.getRightExpression(), trimType));
						} else {
							binaryExpression.setLeftExpression(new GTrimFunction(binaryExpression.getLeftExpression(), trimType));
						}
					}
					trimColumns.remove(matchedColumn);
				}
			}
			binaryExpression.setLeftExpression(processTrimExpression(binaryExpression.getLeftExpression(), trimColumns, isValue));
			binaryExpression.setRightExpression(processTrimExpression(binaryExpression.getRightExpression(), trimColumns, isValue));
			return expression;
		} else if (expression.getClass().equals(TrimFunction.class)) {
			return new GTrimFunction(((TrimFunction) expression).getExpression());
		} else if (expression instanceof ExpressionList expressionList) {
			for (int i = 0; i < expressionList.size(); i++) {
				Expression expression1 = processTrimExpression((Expression) expressionList.get(i), trimColumns, isValue);
				expressionList.set(i, expression1);
			}
			return expressionList;
		}
		return expression;
	}
	private static Expression processOptionalExpression(Expression expression, GListMap<GColumn, Boolean> optionalColumns) {
		if (expression instanceof BinaryExpression binaryExpression) {
			if (binaryExpression.getLeftExpression() instanceof Column column) {
				GColumn matchedColumn = getMatchedColumn(optionalColumns.keySet().stream().toList(), column);
				if (Objects.nonNull(matchedColumn)) {
					if (optionalColumns.get(matchedColumn)) {
						binaryExpression.setRightExpression(new GOptionalColumnExpression(binaryExpression.getRightExpression()));
					}
					optionalColumns.remove(matchedColumn);
				}

			}
			binaryExpression.setLeftExpression(processOptionalExpression(binaryExpression.getLeftExpression(), optionalColumns));
			binaryExpression.setRightExpression(processOptionalExpression(binaryExpression.getRightExpression(), optionalColumns));
			return expression;
		} else if (expression instanceof ExpressionList parenthesedExpressionList) {
			for (int i = 0; i < parenthesedExpressionList.size(); i++) {
				Expression expression1 = processOptionalExpression((Expression) parenthesedExpressionList.get(i), optionalColumns);
				parenthesedExpressionList.set(i, expression1);
			}
			return parenthesedExpressionList;
		}
		return expression;
	}
	private static Expression processLikeFunction(Expression expression, Map<GColumn, GLikeType> likeTypeMap) {
		if (expression instanceof LikeExpression likeExpression) {
			Expression leftExpression = likeExpression.getLeftExpression();
			if (leftExpression instanceof GTrimFunction trimFunction) {
				leftExpression = trimFunction.getExpression();
			}
			if (leftExpression instanceof Column column) {
				GColumn matchedColumn = getMatchedColumn(likeTypeMap.keySet().stream().toList(), column);
				if (Objects.nonNull(matchedColumn)) {
					GLikeType likeType = likeTypeMap.get(matchedColumn);
					GLikeExpression gLikeExpression = null;
					if (Objects.nonNull(likeType)) {
						gLikeExpression =  new GLikeExpression(likeType, likeExpression);
					}
					likeTypeMap.remove(matchedColumn);
					if (Objects.nonNull(gLikeExpression)) {
						return gLikeExpression;
					}
				}
			}
			return likeExpression;
		} else if (expression instanceof BinaryExpression binaryExpression) {
			binaryExpression.setLeftExpression(processLikeFunction(binaryExpression.getLeftExpression(), likeTypeMap));
			binaryExpression.setRightExpression(processLikeFunction(binaryExpression.getRightExpression(), likeTypeMap));
			return expression;
		} else if (expression instanceof ExpressionList parenthesedExpressionList) {
			for (int i = 0; i < parenthesedExpressionList.size(); i++) {
				Expression expression1 = processLikeFunction((Expression) parenthesedExpressionList.get(i), likeTypeMap);
				parenthesedExpressionList.set(i, expression1);
			}
			return parenthesedExpressionList;
		}
		return expression;
	}
	private static Expression processFunction(Expression expression) {
		if (expression instanceof BinaryExpression binaryExpression) {
			binaryExpression.setLeftExpression(processFunction(binaryExpression.getLeftExpression()));
			binaryExpression.setRightExpression(processFunction(binaryExpression.getRightExpression()));
			return expression;
		} else if (expression.getClass().equals(Function.class)) {
			return new GFunction((Function) expression);
		} else if (expression instanceof ExpressionList expressionList) {
			for (int i = 0; i < expressionList.size(); i++) {
				Expression expression1 = processFunction((Expression) expressionList.get(i));
				expressionList.set(i, expression1);
			}
			return expressionList;
		} else if (expression instanceof InExpression inExpression) {
			inExpression.setLeftExpression(processFunction(inExpression.getLeftExpression()));
			inExpression.setRightExpression(processFunction(inExpression.getRightExpression()));
		}
		return expression;
	}
	private static GColumn getMatchedColumn(List<GColumn> columns, Column column) {
		for (GColumn gxFormScriptColumn : columns) {
			if ((Objects.isNull(gxFormScriptColumn.getEntity()) || Objects.isNull(column.getTable())) && gxFormScriptColumn.getName().equals(column.getColumnName())) {
				return gxFormScriptColumn;
			} else if (Objects.nonNull(gxFormScriptColumn.getEntity()) && Objects.nonNull(column.getTable()) && gxFormScriptColumn.getEntity().getName().equals(column.getTable().getName()) && gxFormScriptColumn.getName().equals(column.getColumnName())) {
				return gxFormScriptColumn;
			}
		}
		return null;
	}

	public static GExpression createExpression(Expression expression, List<Object[]> params, GSqlStatement<Statement> statement) {
		return createExpression(expression, params.get(0), statement);
	}
	private static Expression removeScheme(Expression expression) {
		if (expression instanceof BinaryExpression binaryExpression) {
			binaryExpression.setLeftExpression(removeScheme(binaryExpression.getLeftExpression()));
			binaryExpression.setRightExpression(removeScheme(binaryExpression.getRightExpression()));
			return expression;
		} else if (expression instanceof Column column) {
			if (Objects.nonNull(column.getTable())) {
				column.getTable().setSchemaName(null);
			}
			return column;
		} else if (expression instanceof IsNullExpression isNullExpression) {
			isNullExpression.setLeftExpression(removeScheme(isNullExpression.getLeftExpression()));
			return expression;
		}
		else if (expression instanceof ExpressionList expressionList) {
			for (int i = 0; i < expressionList.size(); i++) {
				Expression expression1 = removeScheme((Expression) expressionList.get(i));
				expressionList.set(i, expression1);
			}
			return expressionList;
		} else if (expression instanceof InExpression inExpression) {
			inExpression.setLeftExpression(removeScheme(inExpression.getLeftExpression()));
			inExpression.setRightExpression(removeScheme(inExpression.getRightExpression()));
		}
		return expression;
	}
	public static String convertExpressionFactorToString(GExpressionFactor expressionFactor, int depthLevel, GExpressionFactor parent) {
		StringBuilder output = new StringBuilder();
		String condition = "";
		if (Objects.nonNull(expressionFactor.getChild())) {
			condition = convertExpressionFactorToString(expressionFactor.getChild(), depthLevel + 1, expressionFactor);
		} else {
			condition = "\"" + expressionFactor.getCondition() + "\"";
		}
		switch (expressionFactor.getOperator()) {
			case NOT -> {
				output = new StringBuilder(String.format("NOT%s", condition));
			} case OR -> {
				output = new StringBuilder(String.format(".OR%s", condition));
			} case AND -> {
				output = new StringBuilder(String.format(".AND%s", condition));
			} case $ -> {
				if (Objects.isNull(parent)) {
					output = new StringBuilder(String.format("$(%s)", condition));
				} else {
					if (parent.getOperator() == GExpressionFactor.Operator.AND
							|| parent.getOperator() == GExpressionFactor.Operator.OR
							|| parent.getOperator() == GExpressionFactor.Operator.NOT) {
						output = new StringBuilder(String.format("(%s)", condition));
					} else {
						output = new StringBuilder(String.format("$(%s)", condition));
					}
				}
			}
		}

		for (GExpressionFactor sibling : expressionFactor.getSiblings()) {
			output.append(convertExpressionFactorToString(sibling, depthLevel, parent));
		}
		return output.toString();
	}
	public static String convertExpressionToString(GExpression expression, String whereParamsName) {
		String output = "";
		if (!isExpMap()) {
//			if (expression instanceof GAssembledFactorExpression assembledFactorExpression) {
//				output += String.format("exp($(\"%s\")", assembledFactorExpression.getRootFactor().getCondition());
//			}  else if (expression instanceof GStringExpression stringExpression) {
//				output += String.format("exp(\"%s\"", stringExpression.getSource());
//			}
			if (expression instanceof GAssembledFactorExpression assembledFactorExpression) {
				output += String.format("exp(%s", convertExpressionFactorToString(assembledFactorExpression.getRootFactor(), 0, null));
			}
		} else {
//			if (expression instanceof GAssembledFactorExpression assembledFactorExpression) {
//				output += String.format("expMap($(\"%s\")", assembledFactorExpression.getRootFactor().getCondition());
//			}  else if (expression instanceof GStringExpression stringExpression) {
//				output += String.format("expMap(\"%s\"", stringExpression.getSource());
//			}
			if (expression instanceof GAssembledFactorExpression assembledFactorExpression) {
				output += String.format("expMap(%s", convertExpressionFactorToString(assembledFactorExpression.getRootFactor(), 0, null));
			}
		}

		if (expression instanceof GReplaceExpression replaceExpression) {
			if (Objects.nonNull(replaceExpression.getSubQueryList()) && !replaceExpression.getSubQueryList().isEmpty()) {
				output += String.format(", querys(%s)",
						replaceExpression
								.getSubQueryList()
								.stream()
								.map(
										subQuery->
												((GXFormEntitySelect) subQuery).getName()
								)
								.collect(Collectors.joining(",")));
			}
		}

		if (!isExpMap()) {
			Object[] whereParams = getParamsFromExpression(expression);
			if (Objects.isNull(whereParams)) {
				whereParams = new Object[0];
			}
			if (whereParams.length > 0 && !whereParamsName.isEmpty()) {
				output += String.format(", %s", whereParamsName);
			}
		} else {
			Map<String, Object> whereParams = getParamsMapFromExpression(expression);
			if (!whereParams.isEmpty() && !whereParamsName.isEmpty()) {
				output += String.format(", %s", whereParamsName);
			} else {
				output += ", Collections.emptyMap()";
			}
		}

		return output + ")";
	}
	public static String convertExpressionToString(GExpression expression) {
		return convertExpressionToString(expression, "");
	}
	public static List<Object[]> getParamsFromExpressionList(GExpression expression) {
		if (Objects.nonNull(expression) && GReplaceExpression.class.isAssignableFrom(expression.getClass())) {
			return ((GReplaceExpression) expression).getArrayParamsList();
		} else if (expression instanceof GPKWhereExpression gpkWhereExpression) {
			return new ArrayList<>(Collections.singleton(gpkWhereExpression.getPrimaryKeys()));
		} else if (expression instanceof GUKWhereExpression gukWhereExpression) {
			return new ArrayList<>(Collections.singleton(gukWhereExpression.getUniqueKeys()));
		}
		return Collections.emptyList();
	}
	public static List<Map<String, Object>> getParamsMapFromExpressionList(GExpression expression) {
		if (Objects.nonNull(expression) && GReplaceExpression.class.isAssignableFrom(expression.getClass())) {
			return ((GReplaceExpression) expression).getMapParamsList();
		}
		return Collections.emptyList();
	}
	public static Object[] getParamsFromExpression(GExpression expression) {
		List<Object[]> objects = getParamsFromExpressionList(expression);
		if (objects.isEmpty()) {
			return new Object[0];
		}
		return objects.get(0);
	}
	public static Map<String, Object> getParamsMapFromExpression(GExpression expression) {
		List<Map<String, Object>> objects = getParamsMapFromExpressionList(expression);
		if (Objects.nonNull(objects)) {
			if (objects.isEmpty()) {
				return new HashMap<>();
			}
			return objects.get(0);
		}
		return new HashMap<>();

	}
	private static Expression processSubQuery(Expression expression, List<GSelect<?>> subQueries) {
		if (expression instanceof BinaryExpression binaryExpression) {
			binaryExpression.setLeftExpression(processSubQuery(binaryExpression.getLeftExpression(), subQueries));
			binaryExpression.setRightExpression(processSubQuery(binaryExpression.getRightExpression(), subQueries));
			return expression;
		} else if (expression instanceof ParenthesedSelect parenthesedSelect) {
			GParenthesedSelect select = new GParenthesedSelect(parenthesedSelect);
			subQueries.add(new GXFormEntitySelect(select.getEntitySelect(), "SubQuery_" + generateRandomChars(5)));
			return select;
		} else if (expression instanceof ExpressionList expressionList) {
			for (int i = 0; i < expressionList.size(); i++) {
				Expression expression1 = processSubQuery((Expression) expressionList.get(i), subQueries);
				expressionList.set(i, expression1);
			}
			return expressionList;
		} else if (expression instanceof InExpression inExpression) {
			inExpression.setLeftExpression(processSubQuery(inExpression.getLeftExpression(), subQueries));
			inExpression.setRightExpression(processSubQuery(inExpression.getRightExpression(), subQueries));
		}
		return expression;
	}
	public static String generateRandomChars(int max) {
		String characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
		Random random = new Random();
		StringBuilder randomString = new StringBuilder();

		for (int i = 0; i < max; i++) {
			int index = random.nextInt(characters.length());
			randomString.append(characters.charAt(index));
		}
		return randomString.toString();
	}

	private static String getColumnName(Column column) {
		String columnName = column.getColumnName();
		if (Objects.nonNull(column.getTableName())) {
			columnName = column.getTableName() + "." + columnName;
		}
		return columnName;
	}
	private static <T>T createParams(Expression expression) {
		if (isExpMap()) {
			return (T) new HashMap<>();
		}
		int countWhere = countExpressionJdbcParameter(expression);
		if (countWhere > 0) {
			return (T) new Object[countWhere];
		}
		return (T) new Object[0];
	}
	public static boolean isExpMap() {
		return GCodeTransformSetting.getInstance().isUseExpMap();
	}
	public static String createParamMap(GExpression expression, String paramName) {
		Map<String, Object> whereParams = getParamsMapFromExpression(expression);
		if (!whereParams.isEmpty()) {
			StringBuffer output = new StringBuffer();
			output.append(String.format("Map<String, Object> %s = new HashMap<>();%n", paramName));
			int i = 0;
			for (String key : whereParams.keySet()) {
				output.append(String.format("%s.put(\"%s\",);", paramName, key));
				if (i < whereParams.keySet().size() - 1) {
					output.append(System.lineSeparator());
				}
				i++;
			}
			return output.toString();
		}
		return "";
	}
}
