package jp.co.kccs.greenearth.xform.code.jdbc.core.service;

import jp.co.kccs.greenearth.commons.GFrameworkUtils;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GCompoundApi;
import jp.co.kccs.greenearth.xform.jdbc.common.GCrudType;
import jp.co.kccs.greenearth.xform.jdbc.common.GXFormEntity;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.Set;

public interface GXFormScript extends Serializable {
	String getScript();

	GCrudType getCrudType();

	String getDescription();
	Map<String, GXFormEntity> getEntities();
	Set<GCompoundApi> getApiTypes();
	List<GXFormScriptColumn> getWhereColumns();
	List<GXFormScriptColumn> getSelectColumns();

	GXFormScriptColumn getExclusiveColumn();
	static GXFormScriptBuilder getBuilder() {
		return GFrameworkUtils.getComponent(GXFormScriptBuilder.class.getName());
	}
}