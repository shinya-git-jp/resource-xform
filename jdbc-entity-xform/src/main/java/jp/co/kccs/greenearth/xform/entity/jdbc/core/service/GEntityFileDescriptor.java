package jp.co.kccs.greenearth.xform.entity.jdbc.core.service;

import jp.co.kccs.greenearth.xform.jdbc.common.GXFormEntity;

public interface GEntityFileDescriptor {

	String getName();

	byte[] getResult();

	GXFormEntity getMetadata();
	void setName(String name);
	void setResult(byte[] result);
	void setMetadata(GXFormEntity metadata);
}
