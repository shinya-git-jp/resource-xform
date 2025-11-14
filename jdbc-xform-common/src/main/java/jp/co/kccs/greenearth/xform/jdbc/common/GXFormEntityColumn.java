package jp.co.kccs.greenearth.xform.jdbc.common;

import jp.co.kccs.greenearth.commons.GFrameworkUtils;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GColumn;

import java.io.Serializable;

public interface GXFormEntityColumn extends Serializable {
	GColumnType getType();
	String getName();
	int getSize();
	int getScale();
	String getPhyName();
	boolean isExclusiveKey();
	GGenerateType getGenerateType();
	GXFormEntity getEntity();
	GColumn toColumn();
	static GXFormEntityColumnBuilder builder() {
		return GFrameworkUtils.getComponent(GXFormEntityColumnBuilder.class.getName());
	}
}
