package jp.co.kccs.greenearth.xform.code.jdbc.core.service;

import jp.co.kccs.greenearth.commons.GFrameworkUtils;

public interface GXFormCodeTransformService {
	GXFormCodeResult transform(GXFormScript formScript);
	static GXFormCodeTransformService getInstance() {
		return GFrameworkUtils.getComponent(GXFormCodeTransformService.class.getName());
	}
}
