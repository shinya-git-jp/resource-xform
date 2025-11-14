/*
 * Copyright 2024 Kyocera Communication Systems Co., Ltd All rights reserved.
 */
package jp.co.kccs.greenearth.xform.entity.jdbc.core.engine.exporter;

import jp.co.kccs.greenearth.commons.GFrameworkUtils;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GEntity;
import jp.co.kccs.greenearth.xform.entity.jdbc.core.service.GEntityFileDescriptor;

public interface GEntityFileTransformer {
	GEntityFileDescriptor export(GEntity entity);
	static GEntityFileTransformer getInstance() {
		return GFrameworkUtils.getComponent(GEntityFileTransformer.class.getName());
	}
}
