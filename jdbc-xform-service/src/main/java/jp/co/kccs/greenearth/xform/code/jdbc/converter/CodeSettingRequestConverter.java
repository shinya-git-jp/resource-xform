package jp.co.kccs.greenearth.xform.code.jdbc.converter;

import jp.co.kccs.greenearth.xform.code.jdbc.configuration.GCodeTransformSetting;
import jp.co.kccs.greenearth.xform.code.jdbc.configuration.GCodeTransformSettingImpl;
import jp.co.kccs.greenearth.xform.configuration.GTransformSetting;
import jp.co.kccs.greenearth.xform.configuration.GTransformSettingImpl;

import java.util.HashMap;
import java.util.Map;

public class CodeSettingRequestConverter {
	public CodeSetting convert(Map<String, Object> setting) {
		CodeSetting codeSetting = new CodeSetting();
		codeSetting.setTransformSetting(getGeneralTransform(setting));
		codeSetting.setCodeTransformSetting(getCodeTransform(setting));
		return codeSetting;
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

	protected GCodeTransformSetting getCodeTransform(Map<String, Object> parameter) {
		GCodeTransformSetting transformSetting = new GCodeTransformSettingImpl();
		if (parameter.containsKey("codeTransform")) {
			Map<String, Object> transformMap = (Map<String, Object>) parameter.get("codeTransform");

			if (transformMap.containsKey("useForeignKey")) {
				boolean joinMode = (boolean) transformMap.get("useForeignKey");
				transformSetting.setUseForeignKey(joinMode);
			}
			if (transformMap.containsKey("forceAliasColumn")) {
				boolean forceAliasColumn = (boolean) transformMap.get("forceAliasColumn");
				transformSetting.setForceAliasColumn(forceAliasColumn);
			}
			if (transformMap.containsKey("entityQuery")) {
				boolean queryMode = (boolean) transformMap.get("entityQuery");
				transformSetting.setEntityQuery(queryMode);
			}
			if (transformMap.containsKey("useExpMap")) {
				boolean useExpMap = (boolean) transformMap.get("useExpMap");
				transformSetting.setUseExpMap(useExpMap);
			}
		}
		return transformSetting;
	}
}
