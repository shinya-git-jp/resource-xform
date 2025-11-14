package jp.co.kccs.greenearth.xform.code.jdbc.core.service;

import jp.co.kccs.greenearth.xform.code.jdbc.configuration.GCodeTransformSetting;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GCompoundApi;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GCompoundApiImpl;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GTerminatorApi;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GWhereApi;
import jp.co.kccs.greenearth.xform.configuration.GXFormSettingHolder;
import jp.co.kccs.greenearth.xform.jdbc.common.GCrudType;
import jp.co.kccs.greenearth.xform.jdbc.common.GXFormEntity;

import java.util.*;

public class GXFormScriptBuilderImpl implements GXFormScriptBuilder {
	private String script;
	private GCrudType crudType;
	private String description;
	private List<GXFormScriptColumn> whereColumns = new ArrayList<>();
	private List<GXFormScriptColumn> selectColumns = new ArrayList<>();
	private List<GXFormScriptColumn> scriptColumns = new ArrayList<>();
	private Map<String, GXFormEntity> entities = new HashMap<>();
	private Set<GCompoundApi> apiTypes = new LinkedHashSet<>();
	@Override
	public GXFormScriptBuilder description(String description) {
		this.description = description;
		return this;
	}

	@Override
	public GXFormScriptBuilder script(String script) {
		this.script = script;
		return this;
	}

	@Override
	public GXFormScriptBuilder addEntity(GXFormEntity entity) {
		this.entities.put(entity.getName(), entity);
		return this;
	}

	@Override
	public GXFormScriptColumnBuilder addScriptColumn() {
		return new GXFormScriptColumnBuilderImpl(this, scriptColumns, whereColumns, selectColumns);
	}

	@Override
	public GXFormScriptBuilder crudType(GCrudType crudType) {
		this.crudType = crudType;
		if (crudType == GCrudType.SELECT) {
			apiTypes.add(new GCompoundApiImpl(GTerminatorApi.FIND_LIST, GWhereApi.WHERE));
			apiTypes.add(new GCompoundApiImpl(GTerminatorApi.FIND_LIST, GWhereApi.WHERE_PK));
			apiTypes.add(new GCompoundApiImpl(GTerminatorApi.FIND_LIST, GWhereApi.WHERE_UK));
			apiTypes.add(new GCompoundApiImpl(GTerminatorApi.FIND_RECORD, GWhereApi.WHERE));
			apiTypes.add(new GCompoundApiImpl(GTerminatorApi.FIND_RECORD, GWhereApi.WHERE_PK));
			apiTypes.add(new GCompoundApiImpl(GTerminatorApi.FIND_RECORD, GWhereApi.WHERE_UK));
			apiTypes.add(new GCompoundApiImpl(GTerminatorApi.FIND_RECORD_SET, GWhereApi.WHERE));
			apiTypes.add(new GCompoundApiImpl(GTerminatorApi.FIND_RECORD_SET, GWhereApi.WHERE_PK));
			apiTypes.add(new GCompoundApiImpl(GTerminatorApi.FIND_RECORD_SET, GWhereApi.WHERE_UK));
		} else if (crudType == GCrudType.INSERT) {
			apiTypes.add(new GCompoundApiImpl(GTerminatorApi.EXECUTE, null));
			apiTypes.add(new GCompoundApiImpl(GTerminatorApi.EXECUTE_BATCH, null));
			apiTypes.add(new GCompoundApiImpl(GTerminatorApi.EXECUTE_LIST, null));
		} else {
			apiTypes.add(new GCompoundApiImpl(GTerminatorApi.EXECUTE, GWhereApi.WHERE));
			apiTypes.add(new GCompoundApiImpl(GTerminatorApi.EXECUTE, GWhereApi.WHERE_PK));
			apiTypes.add(new GCompoundApiImpl(GTerminatorApi.EXECUTE, GWhereApi.WHERE_UK));
			apiTypes.add(new GCompoundApiImpl(GTerminatorApi.EXECUTE_LIST, GWhereApi.WHERE));
			apiTypes.add(new GCompoundApiImpl(GTerminatorApi.EXECUTE_LIST, GWhereApi.WHERE_PK));
			apiTypes.add(new GCompoundApiImpl(GTerminatorApi.EXECUTE_LIST, GWhereApi.WHERE_UK));
			apiTypes.add(new GCompoundApiImpl(GTerminatorApi.EXECUTE_BATCH, GWhereApi.WHERE));
			apiTypes.add(new GCompoundApiImpl(GTerminatorApi.EXECUTE_BATCH, GWhereApi.WHERE_PK));
			apiTypes.add(new GCompoundApiImpl(GTerminatorApi.EXECUTE_BATCH, GWhereApi.WHERE_UK));
		}
		return this;
	}

	@Override
	public GXFormScript build() {
		if (!GCodeTransformSetting.getInstance().isForceAliasColumn()) {
			selectColumns = new ArrayList<>();
		}
		GXFormScriptColumn exclusiveColumn = null;
		for (GXFormScriptColumn scriptColumn : scriptColumns) {
			if (scriptColumn.isExclusiveKey()) {
				exclusiveColumn = scriptColumn;
				break;
			}
		}
		return new GXFormScriptImpl(
				script,
				crudType,
				description,
				whereColumns,
				selectColumns,
				exclusiveColumn,
				apiTypes,
				entities
		);
	}
}
