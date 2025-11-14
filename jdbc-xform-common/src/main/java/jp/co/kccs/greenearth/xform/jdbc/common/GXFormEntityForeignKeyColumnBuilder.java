package jp.co.kccs.greenearth.xform.jdbc.common;

public interface GXFormEntityForeignKeyColumnBuilder {
	GXFormEntityForeignKeyColumnBuilder srcColumn(String srcColumn);
	GXFormEntityForeignKeyColumnBuilder refColumn(String refColumn);
	GXFormEntityForeignKeyColumnBuilder constValue(String constValue);
	GXFormEntityForeignKeyColumnBuilder isNull(boolean isNull);
	GXFormEntityForeignKeyColumnBuilder bindParameter(boolean bindParameter);
	GXFormEntityForeignKeyBuilder finish();
}
