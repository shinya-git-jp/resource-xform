package jp.co.kccs.greenearth.xform.code.jdbc;

import jp.co.kccs.greenearth.xform.jdbc.common.*;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import static jp.co.kccs.greenearth.xform.jdbc.common.GCommonUtils.getGenerateType;

public class GXFormEntityMapper {

	public GXFormEntity convertFromDBEntity(Map<String, Object> entityParameter) {
		if (Objects.isNull(entityParameter)) {
			return null;
		}
		Map<String, Object> entity = (Map<String, Object>) entityParameter.get("entity");
		if (Objects.isNull(entity)) {
			return null;
		}
		String name = entity.containsKey("name") ? (String) entity.get("name") : null;
		String databaseName = entity.containsKey("databaseName") ? (String) entity.get("databaseName") : null;
		String phyName = entity.containsKey("phyName") ? (String) entity.get("phyName") : null;
		List<Map<String, Object>> columns = entity.containsKey("columns") ? (List<Map<String, Object>>)entity.get("columns") : Collections.emptyList();
		List<Map<String, Object>> primaryKeys = entity.containsKey("primaryKey") ? (List<Map<String, Object>>) entity.get("primaryKey") : Collections.emptyList();
		List<Map<String, Object>> uniqueKeys = entity.containsKey("uniqueKeys") ? (List<Map<String, Object>>)entity.get("uniqueKeys") : Collections.emptyList();
		List<Map<String, Object>> foreignKeys = entity.containsKey("foreignKeys") ? (List<Map<String, Object>>)entity.get("foreignKeys") : Collections.emptyList();
		GXFormEntityBuilder builder = GXFormEntity.builder()
				.name(name)
				.databaseName(databaseName)
				.phyName(phyName);
		columns.forEach(col-> {
			addColumn(builder, col);
		});
		primaryKeys.forEach(primaryKey -> {
			addPrimaryKey(builder, primaryKey);
		});
		uniqueKeys.forEach(uniqueKey-> {
			addUniqueKey(builder, uniqueKey);
		});
		foreignKeys.forEach(value -> {
			addForeignKey(builder, value);
		});

		return builder.build();
	}

	private GXFormEntityBuilder addColumn(GXFormEntityBuilder builder, Map<String, Object> col) {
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
	private GXFormEntityBuilder addPrimaryKey(GXFormEntityBuilder builder, Map<String, Object> col) {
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
	private GXFormEntityBuilder addUniqueKey(GXFormEntityBuilder builder, Map<String, Object> uniqueKey) {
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
	private GXFormEntityBuilder addForeignKey(GXFormEntityBuilder builder, Map<String, Object> foreignKey) {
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
	private GXFormEntityForeignKeyBuilder buildForeignKey(GXFormEntityForeignKeyBuilder fkBuilder, Map<String, Object> foreignKeyColumn) {
		String sourceColumn = foreignKeyColumn.containsKey("srcColumn") ? (String) foreignKeyColumn.get("srcColumn") : null;
		String referenceColumn = foreignKeyColumn.containsKey("refColumn") ? (String) foreignKeyColumn.get("refColumn") : null;
		GXFormEntityForeignKeyColumnBuilder fkColBuilder = fkBuilder
				.addColumn();
		if (Objects.nonNull(sourceColumn)) {
			fkColBuilder = fkColBuilder.srcColumn(sourceColumn);
		}
		String constValue = foreignKeyColumn.containsKey("fixedValue") && Objects.nonNull(foreignKeyColumn.get("fixedValue")) && foreignKeyColumn.get("fixedValue").toString().isEmpty() ? null : (String) foreignKeyColumn.get("fixedValue");
		return fkColBuilder.refColumn(referenceColumn)
				.constValue(constValue)
				.isNull(false)
				.bindParameter(false)
				.finish();
	}

	private GColumnType convertStringToGColumnTypeVE(String dataType) {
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
}
