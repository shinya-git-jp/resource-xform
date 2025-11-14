package jp.co.kccs.greenearth.xform.code.jdbc.core.export;

public interface GExporterResult<T, F> {
	String getMediaType();
	F getResult();
	T getData();
	int getDataSize();
	void setMediaType(String mediaType);
	void setData(T data);
	void setResult(F result);
}
