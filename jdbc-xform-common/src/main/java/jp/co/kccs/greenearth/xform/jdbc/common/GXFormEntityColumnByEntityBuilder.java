package jp.co.kccs.greenearth.xform.jdbc.common;

import java.util.List;

public class GXFormEntityColumnByEntityBuilder extends GXFormEntityColumnBuilderBase<GXFormEntityBuilder> {
	public GXFormEntityColumnByEntityBuilder(GXFormEntityBuilder parent, List<GXFormEntityColumn> columnList) {
		this.parent = parent;
		this.columns = columnList;
	}
}
