package jp.co.kccs.greenearth.xform.jdbc.common;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class GXFormEntityUniqueKeyBuilderImpl implements GXFormEntityUniqueKeyBuilder {
	private String name;
	private final List<GXFormEntityColumn> columnList = new ArrayList<>();
	private final GXFormEntityBuilder parent;
	private final Map<String, List<GXFormEntityColumn>> uniqueKeyMap;
	public GXFormEntityUniqueKeyBuilderImpl(GXFormEntityBuilder parent, Map<String, List<GXFormEntityColumn>> uniqueKeyMap) {
		this.parent = parent;
		this.uniqueKeyMap = uniqueKeyMap;
	}
	@Override
	public GXFormEntityUniqueKeyBuilder name(String name) {
		this.name = name;
		return this;
	}

	@Override
	public GXFormEntityColumnBuilder<GXFormEntityUniqueKeyBuilder> addColumn() {
		return new GXFormEntityColumnByUniqueKeyBuilder(this, columnList);
	}

	@Override
	public GXFormEntityBuilder finish() {
		uniqueKeyMap.put(name, columnList);
		return parent;
	}
}
