package jp.co.kccs.greenearth.xform.jdbc.common;

import jp.co.kccs.greenearth.commons.GFrameworkUtils;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GEntity;

import java.io.Serializable;
import java.util.List;
import java.util.Map;

public interface GXFormEntity extends Serializable {
	String getName();
	List<GXFormEntityColumn> getColumns();
	Map<String, GXFormEntityForeignKey> getForeignKeys();
	String getDatabaseName();
	List<GXFormEntityColumn> getPrimaryKey();
	String getPhyName();
	Map<String, List<GXFormEntityColumn>> getUniqueKeys();
	GEntity toEntity();
	static GXFormEntityBuilder builder() {
		return GFrameworkUtils.getComponent(GXFormEntityBuilder.class.getName());
	}
}
