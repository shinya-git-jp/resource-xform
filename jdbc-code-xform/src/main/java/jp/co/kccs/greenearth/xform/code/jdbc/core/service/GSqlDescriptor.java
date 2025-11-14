/*
 * Copyright 2024 Kyocera Communication Systems Co., Ltd All rights reserved.
 */
package jp.co.kccs.greenearth.xform.code.jdbc.core.service;

import jp.co.kccs.greenearth.xform.code.jdbc.core.GCompoundApi;
import jp.co.kccs.greenearth.xform.jdbc.common.GCrudType;

/**
 * @author KCCS XXXXX
 * @create GEF_NEXT_DATE
 * @since GEF_NEXT_VERSION
 */
public interface GSqlDescriptor {
	String getDescription();
	GCrudType getCrudType();
	String getSqlScript();
	GCompoundApi getApiType();
	void setDescription(String description);
	void setCrudType(GCrudType crudType);
	void setSqlScript(String sqlScript);
	void setApiType(GCompoundApi apiType);
}
