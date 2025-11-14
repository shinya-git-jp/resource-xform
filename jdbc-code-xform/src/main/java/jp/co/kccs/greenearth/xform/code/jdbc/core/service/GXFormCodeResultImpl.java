/*
 * Copyright 2024 Kyocera Communication Systems Co., Ltd All rights reserved.
 */
package jp.co.kccs.greenearth.xform.code.jdbc.core.service;

import jp.co.kccs.greenearth.xform.code.jdbc.core.GCompoundApi;
import jp.co.kccs.greenearth.xform.jdbc.common.GCrudType;
import lombok.Getter;
import lombok.Setter;

import java.util.Map;

/**
 * @author KCCS XXXXX
 * @create GEF_NEXT_DATE
 * @since GEF_NEXT_VERSION
 */
@Setter
@Getter
public class GXFormCodeResultImpl implements GXFormCodeResult {
	private String description;
	private String sqlScript;
	private Map<GCompoundApi, String> apiCodes;
	private GCrudType type;
}
