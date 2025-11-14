package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator;

import jp.co.kccs.greenearth.xform.code.jdbc.core.GCompoundApi;
import jp.co.kccs.greenearth.xform.code.jdbc.core.metadata.GXFormScriptMetadata;

public interface GSqlStatement<T> {
	T getStatement();
	String getDescription();
	GXFormScriptMetadata getMetadata();
	void setDescription(String description);
	void setMetadata(GXFormScriptMetadata metadata);
	GCompoundApi getApiType();
	void setApiType(GCompoundApi apiType);
}
