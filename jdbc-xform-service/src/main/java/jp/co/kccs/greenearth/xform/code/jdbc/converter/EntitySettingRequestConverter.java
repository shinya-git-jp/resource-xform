package jp.co.kccs.greenearth.xform.code.jdbc.converter;

import jp.co.kccs.greenearth.xform.configuration.GTransformSetting;
import jp.co.kccs.greenearth.xform.configuration.GTransformSettingImpl;

import java.util.Map;

public class EntitySettingRequestConverter {
	public EntitySetting convert(Map<String, Object> setting) {
		EntitySetting entitySetting = new EntitySetting();
		entitySetting.setTransformSetting(getGeneralTransform(setting));
		return entitySetting;
	}
	protected GTransformSetting getGeneralTransform(Map<String, Object> parameter) {
		GTransformSettingImpl transformSetting = new GTransformSettingImpl();
		if (parameter.containsKey("generalTransform")) {
			Map<String, Object> transformMap = (Map<String, Object>) parameter.get("generalTransform");
			if (transformMap.containsKey("encoding")) {
				transformSetting.setEncoding((String) transformMap.get("encoding"));
			}
		}
		return transformSetting;
	}

}
