/*
 * Copyright 2024 Kyocera Communication Systems Co., Ltd All rights reserved.
 */
package jp.co.kccs.greenearth.xform.code.jdbc.core.service;

import jp.co.kccs.greenearth.xform.code.jdbc.core.GCompoundApi;
import jp.co.kccs.greenearth.xform.jdbc.common.GCrudType;
import java.util.Map;

/**
 * @author KCCS XXXXX
 * @create GEF_NEXT_DATE
 * @since GEF_NEXT_VERSION
 */
public interface GXFormCodeResult {
	String getDescription();
	String getSqlScript();
	GCrudType getType();
	Map<GCompoundApi, String> getApiCodes();
	void setDescription(String description);
	void setSqlScript(String sqlScript);
	void setApiCodes(Map<GCompoundApi, String> apiCodes);
	void setType(GCrudType type);
}
