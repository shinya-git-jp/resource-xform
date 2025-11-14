package jp.co.kccs.greenearth.xform.jdbc.common;

import jp.co.kccs.greenearth.commons.GFrameworkUtils;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GForeignKey;

import java.io.Serializable;
import java.util.List;

public interface GXFormEntityForeignKey extends Serializable {
	String getName();
	GXFormEntity getEntity();
	String getRefEntity();
	List<GXFormEntityForeignKeyColumn> getColumns();
	GForeignKey toForeignKey();
	static GXFormEntityForeignKeyBuilder builder() {
		return GFrameworkUtils.getComponent(GXFormEntityForeignKeyBuilder.class.getName());
	}
}
