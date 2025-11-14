package jp.co.kccs.greenearth.xform.jdbc.common;


public interface GXFormEntityColumnBuilder<P> {
	GXFormEntityColumnBuilder<P> type(GColumnType type);
	GXFormEntityColumnBuilder<P> name(String name);
	GXFormEntityColumnBuilder<P> size(int size);
	GXFormEntityColumnBuilder<P> scale(int scale);
	GXFormEntityColumnBuilder<P> exclusiveKey(boolean exclusiveKeyFlag);
	GXFormEntityColumnBuilder<P> generateType(GGenerateType generateType);
	GXFormEntityColumnBuilder<P> phyName(String phyName);
	P finish();
}
