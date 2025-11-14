package jp.co.kccs.greenearth.xform.code.jdbc;

import jp.co.kccs.greenearth.xform.code.jdbc.core.GLikeType;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GTrimType;
import jp.co.kccs.greenearth.xform.code.jdbc.core.service.GXFormScript;
import jp.co.kccs.greenearth.xform.code.jdbc.core.service.GXFormScriptBuilder;
import jp.co.kccs.greenearth.xform.code.jdbc.core.service.GXFormScriptColumn;
import jp.co.kccs.greenearth.xform.code.jdbc.core.service.GXFormScriptColumnBuilder;
import jp.co.kccs.greenearth.xform.jdbc.common.*;

import java.util.*;

import static jp.co.kccs.greenearth.xform.jdbc.common.GCommonUtils.getGenerateType;
import static jp.co.kccs.greenearth.xform.jdbc.common.GCommonUtils.isExclusion;

public class GXFormScriptMapper {
	public GXFormScript map(Map<String, Object> parameter) {
		if (Objects.isNull(parameter)) {
			return null;
		}
		String script = parameter.containsKey("script") ? (String) parameter.get("script") : null;
		String crudType = parameter.containsKey("crudType") ? (String) parameter.get("crudType") : null;
		String description = parameter.containsKey("description") ? (String) parameter.get("description") : null;
		List<Map<String, Object>> entities = parameter.containsKey("entities") ? ((List<Map<String, Object>>)parameter.get("entities")) : Collections.emptyList();
		List<Map<String, Object>> whereColumns = parameter.containsKey("whereColumns") ? (List<Map<String, Object>>)parameter.get("whereColumns") : Collections.emptyList();
		List<Map<String, Object>> selectColumns = parameter.containsKey("selectColumns") ? (List<Map<String, Object>>)parameter.get("selectColumns") : Collections.emptyList();
		GXFormScriptBuilder scriptBuilder = GXFormScript.getBuilder()
				.script(script)
				.crudType(Objects.nonNull(crudType) ? GCrudType.valueOf(crudType) : null)
				.description(description);
		Map<String, GXFormEntity> entityMap = new HashMap<>();
		for (Map<String, Object> entity : entities) {
			GXFormEntity entity1 = convertFromDBEntity(entity);
			scriptBuilder.addEntity(entity1);
			entityMap.put(entity1.getName(), entity1);

		}
		for (Map<String, Object> whereColumn : whereColumns) {
			scriptBuilder = mappingScriptColumn(whereColumn, true, scriptBuilder, entityMap);
		}
		for (Map<String, Object> selectColumn : selectColumns) {
			scriptBuilder = mappingScriptColumn(selectColumn, false, scriptBuilder, entityMap);
		}
		return scriptBuilder.build();
	}


	public static GXFormEntity convertFromDBEntity(Map<String, Object> entityParameter) {
		String name = entityParameter.containsKey("name") ? (String) entityParameter.get("name") : null;
		String databaseName = entityParameter.containsKey("databaseName") ? (String) entityParameter.get("databaseName") : null;
		String phyName = entityParameter.containsKey("phyName") ? (String) entityParameter.get("phyName") : null;
		List<Map<String, Object>> columns = entityParameter.containsKey("columns") ? (List<Map<String, Object>>)entityParameter.get("columns") : Collections.emptyList();
		List<Map<String, Object>> primaryKeys = entityParameter.containsKey("primaryKey") ? (List<Map<String, Object>>) entityParameter.get("primaryKey") : Collections.emptyList();
		List<Map<String, Object>> uniqueKeys = entityParameter.containsKey("uniqueKeys") ? (List<Map<String, Object>>)entityParameter.get("uniqueKeys") : Collections.emptyList();
		List<Map<String, Object>> foreignKeys = entityParameter.containsKey("foreignKeys") ? (List<Map<String, Object>>)entityParameter.get("foreignKeys") : Collections.emptyList();
		GXFormEntityBuilder builder = GXFormEntity.builder()
				.name(name)
				.databaseName(databaseName)
				.phyName(phyName);
		columns.forEach(col-> {
			addColumn(builder, col);
		});
		if (Objects.nonNull(primaryKeys)) {
			primaryKeys.forEach(primaryKey -> {
				addPrimaryKey(builder, primaryKey);
			});
		}
		if (Objects.nonNull(uniqueKeys)) {
			uniqueKeys.forEach(uniqueKey-> {
				addUniqueKey(builder, uniqueKey);
			});
		}

		if (Objects.nonNull(foreignKeys)) {
			foreignKeys.forEach(value -> {
				addForeignKey(builder, value);
			});
		}

		return builder.build();
	}

	private static GXFormEntityBuilder addColumn(GXFormEntityBuilder builder, Map<String, Object> col) {
		String name = col.containsKey("name") ? (String) col.get("name") : null;
		String type = col.containsKey("dataType") ? (String) col.get("dataType") : null;
		String phyName = col.containsKey("phyName") ? (String) col.get("phyName") : null;
		boolean exclusiveKey = col.containsKey("exclusiveKey") && (boolean) col.get("exclusiveKey");
		GGenerateType generateType = col.containsKey("generateType") ? getGenerateType((String) col.get("generateType")) : null;
		Integer scale = col.containsKey("scale") ? Integer.valueOf((String) col.get("scale")) : 0;
		Integer size = col.containsKey("size") ? Integer.valueOf((String) col.get("size")) : 0;
		return builder.addColumn()
				.name(name)
				.type(convertStringToGColumnTypeVE(type))
				.generateType(generateType)
				.phyName(phyName)
				.exclusiveKey(exclusiveKey)
				.scale(scale)
				.size(size)
				.finish();
	}
	private static GXFormEntityBuilder addPrimaryKey(GXFormEntityBuilder builder, Map<String, Object> col) {
		String name = col.containsKey("name") ? (String) col.get("name") : null;
		String type = col.containsKey("dataType") ? (String) col.get("dataType") : null;
		String phyName = col.containsKey("phyName") ? (String) col.get("phyName") : null;
		boolean exclusiveKey = col.containsKey("exclusiveKey") ? (boolean) col.get("exclusiveKey") : false;
		GGenerateType generateType = col.containsKey("generateType") ? getGenerateType((String) col.get("generateType")) : null;
		Integer scale = col.containsKey("scale") ? Integer.valueOf((String) col.get("scale")) : 0;
		Integer size = col.containsKey("size") ? Integer.valueOf((String) col.get("size")) : 0;
		return builder.addColumn()
				.name(name)
				.type(convertStringToGColumnTypeVE(type))
				.generateType(generateType)
				.phyName(phyName)
				.exclusiveKey(exclusiveKey)
				.scale(scale)
				.size(size)
				.finish();
	}
	private static GXFormEntityBuilder addUniqueKey(GXFormEntityBuilder builder, Map<String, Object> uniqueKey) {
		String name = uniqueKey.containsKey("name") ? (String) uniqueKey.get("name") : null;
		List<Map<String, Object>> columns = uniqueKey.containsKey("columns") ? (List<Map<String, Object>>)uniqueKey.get("columns") : Collections.emptyList();
		GXFormEntityUniqueKeyBuilder uniqueKeyBuilder =	builder.addUniqueKey()
				.name(name);
		if (Objects.nonNull(columns)) {
			columns.forEach(col->{
				String colName = col.containsKey("name") ? (String) col.get("name") : null;
				uniqueKeyBuilder
						.addColumn()
						.name(colName)
						.finish();
			});
		}
		return uniqueKeyBuilder.finish();
	}
	private static GXFormEntityBuilder addForeignKey(GXFormEntityBuilder builder, Map<String, Object> foreignKey) {
		String name = foreignKey.containsKey("name") ? (String) foreignKey.get("name") : null;
		String referenceEntity = foreignKey.containsKey("entity") ? (String) foreignKey.get("entity") : null;
		List<Map<String, Object>> columns = foreignKey.containsKey("columns") ? (List<Map<String, Object>>)foreignKey.get("columns") : Collections.emptyList();
		GXFormEntityForeignKeyBuilder fkBuilder = builder.addForeignKey()
				.name(name)
				.refEntity(referenceEntity);
		if (Objects.nonNull(columns)) {
			for (Map<String, Object> fkCol : columns) {
				fkBuilder = buildForeignKey(fkBuilder, fkCol);
			}
		}
		return fkBuilder.finish();
	}
	private static GXFormEntityForeignKeyBuilder buildForeignKey(GXFormEntityForeignKeyBuilder fkBuilder, Map<String, Object> foreignKeyColumn) {
		String sourceColumn = foreignKeyColumn.containsKey("srcColumn") ? (String) foreignKeyColumn.get("srcColumn") : null;
		String referenceColumn = foreignKeyColumn.containsKey("refColumn") ? (String) foreignKeyColumn.get("refColumn") : null;
		GXFormEntityForeignKeyColumnBuilder fkColBuilder = fkBuilder
				.addColumn();
		if (Objects.nonNull(sourceColumn)) {
			fkColBuilder = fkColBuilder.srcColumn(sourceColumn);
		}
		String constValue = foreignKeyColumn.containsKey("fixedValue") &&
				Objects.nonNull(foreignKeyColumn.get("fixedValue")) &&
				foreignKeyColumn.get("fixedValue").toString().isEmpty() ? null : (String) foreignKeyColumn.get("fixedValue");
		return fkColBuilder.refColumn(referenceColumn)
				.constValue(constValue)
				.isNull(false)
				.bindParameter(false)
				.finish();
	}

	public static GColumnType convertStringToGColumnTypeVE(String dataType) {
		if (dataType.equals("INTEGER")) {
			return GColumnType.INTEGER;
		} else if (dataType.equals("VARCHAR")) {
			return GColumnType.VARCHAR;
		} else if (dataType.equals("CHAR")) {
			return GColumnType.CHAR;
		} else if (dataType.equals("LONGVARCHAR")) {
			return GColumnType.LONGVARCHAR;
		} else if (dataType.equals("BOOLEAN")) {
			return GColumnType.BOOLEAN;
		} else if (dataType.equals("NUMERIC")) {
			return GColumnType.NUMERIC;
		} else if (dataType.equals("BYTE")) {
			return GColumnType.BYTE;
		} else if (dataType.equals("SHORT")) {
			return GColumnType.SHORT;
		} else if (dataType.equals("INTEGER")) {
			return GColumnType.INTEGER;
		} else if (dataType.equals("LONG")) {
			return GColumnType.LONG;
		} else if (dataType.equals("FLOAT")) {
			return GColumnType.FLOAT;
		} else if (dataType.equals("DOUBLE")) {
			return GColumnType.DOUBLE;
		} else if (dataType.equals("DATE")) {
			return GColumnType.DATE;
		} else if (dataType.equals("TIMESTAMP")) {
			return GColumnType.TIMESTAMP;
		} else if (dataType.equals("BLOB")) {
			return GColumnType.BLOB;
		} else if (dataType.equals("CLOB")) {
			return GColumnType.CLOB;
		} else if (dataType.equals("BINARY")) {
			return GColumnType.BINARY;
		} else if (dataType.equals("TEXT")) {
			return GColumnType.TEXT;
		} else if (dataType.equals("RESULTSET")) {
			return GColumnType.RESULTSET;
		}
		return null;
	}

	private static GXFormScriptBuilder mappingScriptColumn(Map<String, Object> col, boolean isWhere,  GXFormScriptBuilder builder, Map<String, GXFormEntity> entities) {
		Map<String, Object> colDetail = (Map<String, Object>) col.get("column");
		String name = colDetail.containsKey("columnName") ? (String) colDetail.get("columnName") : null;
		String type = colDetail.containsKey("dataType") ? (String) colDetail.get("dataType") : null;
		String phyName = colDetail.containsKey("phyName") ? (String) colDetail.get("phyName") : null;
		boolean exclusiveKey = colDetail.containsKey("exclusiveKey") && (boolean) colDetail.get("exclusiveKey");
		GGenerateType generateType = colDetail.containsKey("generateType") ? getGenerateType((String) colDetail.get("generateType")) : null;
		Integer scale = colDetail.containsKey("scale") ? Integer.valueOf((String) colDetail.get("scale")) : 0;
		Integer size = colDetail.containsKey("size") ? Integer.valueOf((String) colDetail.get("size")) : 0;
		GTrimType trimColumn = col.containsKey("trimColumn") && Objects.nonNull(col.get("trimColumn")) ? GTrimType.valueOf((String) col.get("trimColumn")) : null;
		GTrimType trimValue = col.containsKey("trimValue") && Objects.nonNull(col.get("trimValue")) ? GTrimType.valueOf((String) col.get("trimValue")) : null;
		GLikeType likeType = col.containsKey("like") && Objects.nonNull(col.get("like")) ? GLikeType.valueOf((String) col.get("like")) : null;
		boolean optional = col.containsKey("optional") ? (boolean) col.get("optional") : false;
		String alias = col.containsKey("alias") ? (String) col.get("alias") : null;
		String entity = colDetail.containsKey("entity") ? (String) ((Map<String, Object>)colDetail.get("entity")).get("name") : null;
		return builder
				.addScriptColumn()
				.name(name)
				.type(convertStringToGColumnTypeVE(type))
				.generateType(generateType)
				.phyName(phyName)
				.exclusiveKey(exclusiveKey)
				.scale(scale)
				.size(size)
				.trimColumn(trimColumn)
				.trimValue(trimValue)
				.like(likeType)
				.optional(Boolean.valueOf(optional))
				.alias(alias)
				.isWhereColumn(isWhere)
				.isSelectColumn(!isWhere)
				.entity(entities.get(entity))
				.finish();
	}
}
