/*
 * Copyright 2024 Kyocera Communication Systems Co., Ltd All rights reserved.
 */
package jp.co.kccs.greenearth.xform.entity.jdbc.core.engine.exporter;

import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GEntity;
import jp.co.kccs.greenearth.xform.common.GXFormUtils;
import jp.co.kccs.greenearth.xform.entity.jdbc.core.service.GEntityFileDescriptor;
import jp.co.kccs.greenearth.xform.entity.jdbc.core.service.GEntityFileDescriptorImpl;
import jp.co.kccs.greenearth.xform.configuration.GTransformSetting;
import jp.co.kccs.greenearth.xform.configuration.GXFormSettingHolder;

public class GEntityFileTransformerImpl implements GEntityFileTransformer {
	@Override
	public GEntityFileDescriptor export(GEntity entity) {
		GEntityFileSerializer<GEntity> serializer = GEntityFileSerializer.getInstance();
		String entityResult = serializer.serialize(entity);
		GEntityFileDescriptorImpl entityFileDescriptor = new GEntityFileDescriptorImpl();
		entityFileDescriptor.setName(entity.getName());
		entityFileDescriptor.setResult(GXFormUtils.getStringByteWithEncoding(entityResult, GXFormSettingHolder.getSetting(GTransformSetting.class).getEncoding()));
		return entityFileDescriptor;
	}
}
