package jp.co.kccs.greenearth.xform.jdbc.common;

public interface GXFormEntityForeignKeyBuilder {
	GXFormEntityForeignKeyBuilder name(String name);
	GXFormEntityForeignKeyBuilder entity(GXFormEntity entity);
	GXFormEntityForeignKeyBuilder refEntity(String refEntity);
	GXFormEntityForeignKeyColumnBuilder addColumn();
	GXFormEntityBuilder finish();
}
