/*
 * Copyright 2024 Kyocera Communication Systems Co., Ltd All rights reserved.
 */
package jp.co.kccs.greenearth.xform.code.jdbc.core.metadata;

import jp.co.kccs.greenearth.commons.collection.GListMap;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GColumn;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GEntity;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GLikeType;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GTrimType;
import java.util.Map;

/**
 * @author KCCS XXXXX
 * @create GEF_NEXT_DATE
 * @since GEF_NEXT_VERSION
 */
public interface GXFormScriptMetadata {
	GListMap<GColumn, WhereColumnAttribute> getWhereColumns();
	GListMap<GColumn, GTrimType> getTrimColumnWhereColumns();
	GListMap<GColumn, GTrimType> getTrimValueWhereColumns();
	GListMap<GColumn, Boolean> getOptionalWhereColumns();
	GListMap<GColumn, GLikeType> getLikeWhereColumns();
	GListMap<GColumn, String> getSelectColumns();
	GColumn getExclusiveFlagColumn();
	Map<String, GEntity> getEntities();
	void setWhereColumns(GListMap<GColumn, WhereColumnAttribute> columns);
	void setSelectColumns(GListMap<GColumn, String> columns);
	void setExclusiveFlagColumn(GColumn column);
	void setEntities(Map<String, GEntity> entities);

	interface WhereColumnAttribute {
		GTrimType getTrimColumn();
		GTrimType getTrimValue();
		GLikeType getLikeType();
		boolean isOptional();
		void setTrimColumn(GTrimType trimColumn);
		void setTrimValue(GTrimType trimValue);
		void setLikeType(GLikeType likeType);
		void setOptional(boolean optional);
	}
}
