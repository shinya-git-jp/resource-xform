package jp.co.kccs.greenearth.xform.code.jdbc.core.export;

import java.lang.reflect.Type;

public interface GExporterForm<T> {
	void setMediaType(String mediaType);
	String getMediaType();
	T getData();
	void setData(T data);
	Type getDataType();

}
