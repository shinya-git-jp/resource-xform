package jp.co.kccs.greenearth.xform.code.jdbc.core.service;

import jp.co.kccs.greenearth.xform.jdbc.common.GCrudType;
import jp.co.kccs.greenearth.xform.jdbc.common.GXFormEntity;

public interface GXFormScriptBuilder {
	GXFormScriptBuilder description(String description);
	GXFormScriptBuilder script(String script);
	GXFormScriptBuilder addEntity(GXFormEntity entity);
	GXFormScriptColumnBuilder addScriptColumn();
	GXFormScriptBuilder crudType(GCrudType crudType);
	GXFormScript build();
}
