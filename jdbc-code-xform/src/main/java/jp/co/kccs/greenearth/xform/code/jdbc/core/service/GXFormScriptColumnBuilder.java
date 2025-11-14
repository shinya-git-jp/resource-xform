package jp.co.kccs.greenearth.xform.code.jdbc.core.service;

import jp.co.kccs.greenearth.xform.code.jdbc.core.GLikeType;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GTrimType;
import jp.co.kccs.greenearth.xform.jdbc.common.*;

public interface GXFormScriptColumnBuilder extends GXFormEntityColumnBuilder<GXFormScriptBuilder> {
	GXFormScriptColumnBuilder type(GColumnType columnType);
	GXFormScriptColumnBuilder phyName(String name);
	GXFormScriptColumnBuilder name(String name);
	GXFormScriptColumnBuilder size(int size);
	GXFormScriptColumnBuilder scale(int scale);
	GXFormScriptColumnBuilder exclusiveKey(boolean exclusiveKeyFlag);
	GXFormScriptColumnBuilder generateType(GGenerateType generateType);
	GXFormScriptColumnBuilder trimColumn(GTrimType trimType);
	GXFormScriptColumnBuilder trimValue(GTrimType trimType);
	GXFormScriptColumnBuilder entity(GXFormEntity entity);
	GXFormScriptColumnBuilder like(GLikeType likeType);
	GXFormScriptColumnBuilder optional(boolean optional);
	GXFormScriptColumnBuilder fromColumn(GXFormEntityColumn column);
	GXFormScriptColumnBuilder alias(String alias);
	GXFormScriptColumnBuilder isSelectColumn(boolean flag);
	GXFormScriptColumnBuilder isWhereColumn(boolean flag);
	GXFormScriptBuilder finish();
}
