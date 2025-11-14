package jp.co.kccs.greenearth.xform.jdbc.common;

public interface GXFormEntityBuilder {
	GXFormEntityBuilder name(String name);
	GXFormEntityColumnBuilder<GXFormEntityBuilder> addColumn();
	GXFormEntityForeignKeyBuilder addForeignKey();
	GXFormEntityBuilder databaseName(String databaseName);
	GXFormEntityColumnBuilder<GXFormEntityBuilder> addPrimaryKeyColumn();
	GXFormEntityBuilder phyName(String physicalName);
	GXFormEntityUniqueKeyBuilder addUniqueKey();
	GXFormEntity build();

}
