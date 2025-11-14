package jp.co.kccs.greenearth.xform.entity.jdbc.core.service;

import jp.co.kccs.greenearth.commons.GFrameworkUtils;
import jp.co.kccs.greenearth.xform.jdbc.common.GXFormEntity;

public interface GEntityFileTransformService {
	GEntityFileDescriptor transform(GXFormEntity entity);
	static GEntityFileTransformService getInstance() {
		return GFrameworkUtils.getComponent(GEntityFileTransformService.class.getName());
	}
}
