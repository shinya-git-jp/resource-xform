/*
 * Copyright 2024 Kyocera Communication Systems Co., Ltd All rights reserved.
 */
package jp.co.kccs.greenearth.xform.code.jdbc.core.service;

import jp.co.kccs.greenearth.xform.code.jdbc.core.GCompoundApi;
import jp.co.kccs.greenearth.xform.jdbc.common.GCrudType;
import lombok.Getter;
import lombok.Setter;

/**
 * @author KCCS XXXXX
 * @create GEF_NEXT_DATE
 * @since GEF_NEXT_VERSION
 */
@Setter
@Getter
public class GSqlDescriptorImpl implements GSqlDescriptor {
	private String description;
	private String sqlScript;
	private GCrudType crudType;
	private GCompoundApi apiType;
}
