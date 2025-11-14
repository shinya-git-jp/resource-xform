package jp.co.kccs.greenearth.xform.entity.jdbc.core.service;

import jp.co.kccs.greenearth.commons.GFrameworkUtils;
import jp.co.kccs.greenearth.xform.entity.jdbc.core.engine.exporter.GEntityFileTransformer;
import jp.co.kccs.greenearth.xform.jdbc.common.GXFormEntity;

import java.util.Objects;

public class GEntityFileTransformServiceImpl implements GEntityFileTransformService {
	@Override
	public GEntityFileDescriptor transform(GXFormEntity entity) {
		GEntityFileTransformer transformer = GFrameworkUtils.getComponent(GEntityFileTransformer.class);
		if (Objects.nonNull(entity)) {
			return transformer.export(entity.toEntity());
		}
		return null;
	}
}
