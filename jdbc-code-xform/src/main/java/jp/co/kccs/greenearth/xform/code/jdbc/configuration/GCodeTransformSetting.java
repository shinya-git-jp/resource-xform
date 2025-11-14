package jp.co.kccs.greenearth.xform.code.jdbc.configuration;

import jp.co.kccs.greenearth.xform.configuration.GXFormSetting;
import jp.co.kccs.greenearth.xform.configuration.GXFormSettingHolder;

import java.util.Objects;

public interface GCodeTransformSetting extends GXFormSetting {
	boolean isUseForeignKey();
	boolean isForceAliasColumn();
	boolean isEntityQuery();
	boolean isUseExpMap();
	void setUseForeignKey(boolean useForeignKey);
	void setForceAliasColumn(boolean forceAliasColumn);
	void setEntityQuery(boolean queryMode);
	void setUseExpMap(boolean useExpMap);

	static GCodeTransformSetting getInstance() {
		GCodeTransformSetting codeTransformSetting = GXFormSettingHolder.getSetting(GCodeTransformSetting.class);
		if (Objects.isNull(codeTransformSetting)) {
			return new GCodeTransformSettingImpl();
		}
		return codeTransformSetting;
	}
}
