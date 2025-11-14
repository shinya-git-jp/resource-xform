package jp.co.kccs.greenearth.xform.jdbc.common;

import jp.co.kccs.greenearth.commons.GFrameworkUtils;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GJoinColumn;

import java.io.Serializable;

public interface GXFormEntityForeignKeyColumn extends Serializable {
	GXFormEntityForeignKey getForeignKey();
	String getSrcColumn();
	String getRefColumn();
	String getConstValue();
	boolean isNull();
	boolean isBindParameter();
	GJoinColumn toJoinColumn();
	static GXFormEntityForeignKeyColumnBuilder builder() {
		return GFrameworkUtils.getComponent(GXFormEntityForeignKeyColumnBuilder.class.getName());
	}
}
