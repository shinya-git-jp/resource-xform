package jp.co.kccs.greenearth.xform.jdbc.common;

import java.util.List;

public class GXFormEntityColumnByUniqueKeyBuilder extends GXFormEntityColumnBuilderBase<GXFormEntityUniqueKeyBuilder> {
	public GXFormEntityColumnByUniqueKeyBuilder(GXFormEntityUniqueKeyBuilder parent, List<GXFormEntityColumn> columnList) {
		this.parent = parent;
		this.columns = columnList;
	}
}
