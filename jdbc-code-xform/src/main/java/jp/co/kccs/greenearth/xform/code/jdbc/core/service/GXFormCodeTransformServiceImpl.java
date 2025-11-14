package jp.co.kccs.greenearth.xform.code.jdbc.core.service;

import jp.co.kccs.greenearth.commons.GFrameworkUtils;
import jp.co.kccs.greenearth.commons.collection.GListMap;
import jp.co.kccs.greenearth.commons.collection.GListMapImpl;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GColumn;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GEntity;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GApiCode;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GCompoundApi;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.GXFormCodeTransformer;
import jp.co.kccs.greenearth.xform.code.jdbc.core.metadata.GXFormScriptMetadata;
import jp.co.kccs.greenearth.xform.code.jdbc.core.metadata.GXFormScriptMetadataImpl;
import jp.co.kccs.greenearth.xform.jdbc.common.GXFormEntity;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import static jp.co.kccs.greenearth.xform.code.jdbc.core.util.GJdbcToolsUtil.reformatSql;

public class GXFormCodeTransformServiceImpl implements GXFormCodeTransformService {
	@Override
	public GXFormCodeResult transform(GXFormScript formScript) {
		if (Objects.isNull(formScript)) {
			return null;
		}
		GXFormScriptMetadata metadata = createFormScriptMetadata(formScript);
		Map<GCompoundApi, String> apiResults = transformApis(formScript, metadata);
		return createCodeResult(formScript, apiResults);
	}
	private GXFormCodeResult createCodeResult(GXFormScript formScript, Map<GCompoundApi, String> apiResults) {
		GXFormCodeResult result = new GXFormCodeResultImpl();
		result.setDescription(formScript.getDescription());
		result.setType(formScript.getCrudType());
		result.setSqlScript(reformatSql(formScript.getScript()));
		result.setApiCodes(apiResults);
		return result;
	}
	private Map<GCompoundApi, String> transformApis(GXFormScript formScript, GXFormScriptMetadata metadata) {
		GXFormCodeTransformer transformer = GFrameworkUtils.getComponent(GXFormCodeTransformer.class);
		Map<GCompoundApi, String> apiResults = new GListMapImpl<>();
		for (GCompoundApi apiType : formScript.getApiTypes()) {
			GSqlDescriptor sqlDescriptor = createSqlDescriptor(formScript, apiType);
			GApiCode apiCode = transformer.transform(sqlDescriptor, metadata);
			if (Objects.nonNull(apiCode) && Objects.nonNull(apiCode.getApiCode()) && !apiCode.getApiCode().isEmpty()) {
				apiResults.put(apiCode.getApiType(), apiCode.getApiCode());
			}
		}
		return apiResults;
	}
	private GSqlDescriptor createSqlDescriptor(GXFormScript formScript, GCompoundApi compoundApi) {
		GSqlDescriptor sqlDescriptor = new GSqlDescriptorImpl();
		sqlDescriptor.setSqlScript(formScript.getScript());
		sqlDescriptor.setDescription(formScript.getDescription());
		sqlDescriptor.setCrudType(formScript.getCrudType());
		sqlDescriptor.setApiType(compoundApi);
		return sqlDescriptor;
	}
	private GXFormScriptMetadata createFormScriptMetadata(GXFormScript formScript) {
		GXFormScriptMetadata metadata = new GXFormScriptMetadataImpl();
		if (Objects.isNull(formScript)) {
			return null;
		}
		GListMap<GColumn, GXFormScriptMetadata.WhereColumnAttribute> whereColumns = createWhereColumns(formScript);
		GListMap<GColumn, String> selectColumns = createSelectColumns(formScript);

		metadata.setWhereColumns(whereColumns);
		metadata.setSelectColumns(selectColumns);
		metadata.setExclusiveFlagColumn(createExclusiveFlagColumn(formScript));

		metadata.setEntities(convertEntityMap(formScript.getEntities()));
		return metadata;
	}
	private Map<String, GEntity> convertEntityMap(Map<String, GXFormEntity> entityMap) {
		Map<String, GEntity> entities = new HashMap<>();
		entityMap.forEach((name, entity)-> {
			entities.put(name, entity.toEntity());
		});
		return entities;
	}
	private GColumn createExclusiveFlagColumn(GXFormScript formScript) {
		return Objects.isNull(formScript.getExclusiveColumn()) ?
				null
				:
				toGColumn(formScript.getExclusiveColumn());
	}
	private GListMap<GColumn, GXFormScriptMetadata.WhereColumnAttribute> createWhereColumns(GXFormScript formScript) {
		GListMap<GColumn, GXFormScriptMetadata.WhereColumnAttribute> columns = new GListMapImpl<>();
		if (Objects.nonNull(formScript.getWhereColumns())) {
			formScript.getWhereColumns().forEach(scriptColumn -> {
				GColumn column = scriptColumn.toColumn();
				GXFormScriptMetadata.WhereColumnAttribute whereColumnAttribute = new GXFormScriptMetadataImpl.WhereColumnAttributeImpl();
				whereColumnAttribute.setTrimColumn(scriptColumn.getTrimColumn());
				whereColumnAttribute.setTrimValue(scriptColumn.getTrimValue());
				whereColumnAttribute.setLikeType(scriptColumn.getLikeType());
				whereColumnAttribute.setOptional(scriptColumn.isOptional());
				columns.put(column, whereColumnAttribute);
			});
		}
		return columns;
	}
	private GListMap<GColumn, String> createSelectColumns(GXFormScript formScript) {
		GListMap<GColumn, String> columns = new GListMapImpl<>();
		formScript.getSelectColumns().forEach(scriptColumn -> {
			columns.put(scriptColumn.toColumn(), scriptColumn.getAlias());
		});
		return columns;
	}
	private GColumn toGColumn(GXFormScriptColumn scriptColumn) {
		GColumn column = scriptColumn.toColumn();
		column.setEntity(scriptColumn.getEntity().toEntity());
		return column;
	}
}
