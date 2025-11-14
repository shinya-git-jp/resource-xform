package jp.co.kccs.greenearth.xform.code.jdbc.core.metadata;

import jp.co.kccs.greenearth.commons.collection.GListMap;
import jp.co.kccs.greenearth.commons.collection.GListMapImpl;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GColumn;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GEntity;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GLikeType;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GTrimType;
import lombok.Getter;
import lombok.Setter;
import java.util.HashMap;
import java.util.Map;

/**
 * @author KCCS XXXXX
 * @create GEF_NEXT_DATE
 * @since GEF_NEXT_VERSION
 */
@Getter
@Setter
public class GXFormScriptMetadataImpl implements GXFormScriptMetadata {
	private String description;
	private GListMap<GColumn, WhereColumnAttribute> whereColumns = new GListMapImpl<>();
	private GListMap<GColumn, String> selectColumns = new GListMapImpl<>();
	private GColumn exclusiveFlagColumn;
	private Map<String, GEntity> entities = new HashMap<>();

	@Override
	public GListMap<GColumn, GTrimType> getTrimColumnWhereColumns() {
		GListMap<GColumn, GTrimType> trimTypes = new GListMapImpl<>();
		whereColumns.forEach((key, value) -> trimTypes.put(key, value.getTrimColumn()));
		return trimTypes;
	}

	@Override
	public GListMap<GColumn, GTrimType> getTrimValueWhereColumns() {
		GListMap<GColumn, GTrimType> trimTypes = new GListMapImpl<>();
		whereColumns.forEach((key, value) -> trimTypes.put(key, value.getTrimValue()));
		return trimTypes;
	}

	@Override
	public GListMap<GColumn, Boolean> getOptionalWhereColumns() {
		GListMap<GColumn, Boolean> optionals = new GListMapImpl<>();
		whereColumns.forEach((key, value) -> optionals.put(key, value.isOptional()));
		return optionals;
	}

	@Override
	public GListMap<GColumn, GLikeType> getLikeWhereColumns() {
		GListMap<GColumn, GLikeType> likeTypes = new GListMapImpl<>();
		whereColumns.forEach((key, value) -> likeTypes.put(key, value.getLikeType()));
		return likeTypes;
	}


	@Getter
	@Setter
	public static class WhereColumnAttributeImpl implements WhereColumnAttribute {
		private GTrimType trimValue;
		private GTrimType trimColumn;
		private GLikeType likeType;
		private boolean optional;
	}
}
