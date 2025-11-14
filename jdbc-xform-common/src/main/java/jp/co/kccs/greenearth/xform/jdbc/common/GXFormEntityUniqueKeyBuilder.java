package jp.co.kccs.greenearth.xform.jdbc.common;

public interface GXFormEntityUniqueKeyBuilder {
	GXFormEntityUniqueKeyBuilder name(String name);
	GXFormEntityColumnBuilder<GXFormEntityUniqueKeyBuilder> addColumn();
	GXFormEntityBuilder finish();
}
