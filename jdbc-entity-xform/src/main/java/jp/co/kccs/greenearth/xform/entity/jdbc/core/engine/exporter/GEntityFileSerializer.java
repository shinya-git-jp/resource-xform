/*
 * Copyright 2024 Kyocera Communication Systems Co., Ltd All rights reserved.
 */
package jp.co.kccs.greenearth.xform.entity.jdbc.core.engine.exporter;

import jp.co.kccs.greenearth.commons.GFrameworkUtils;

/**
 * @author KCCS XXXXX
 * @create GEF_NEXT_DATE
 * @since GEF_NEXT_VERSION
 */
public interface GEntityFileSerializer<T> {

	String serialize(T t);
	static GEntityFileSerializer getInstance() {
		return GFrameworkUtils.getComponent(GEntityFileSerializer.class.getName());
	}
}
