package jp.co.kccs.greenearth.xform.code.jdbc.core.service;

import jp.co.kccs.greenearth.commons.GFrameworkUtils;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GLikeType;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GTrimType;
import jp.co.kccs.greenearth.xform.jdbc.common.GXFormEntityColumn;

public interface GXFormScriptColumn extends GXFormEntityColumn {
	GTrimType getTrimColumn();
	GTrimType getTrimValue();
	GLikeType getLikeType();
	boolean isOptional();
	String getAlias();
	static GXFormScriptColumnBuilder getBuilder() {
		return GFrameworkUtils.getComponent(GXFormScriptColumnBuilder.class.getName());
	}
}
