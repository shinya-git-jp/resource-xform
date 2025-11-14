package jp.co.kccs.greenearth.xform.entity.jdbc.core.service;

import jp.co.kccs.greenearth.xform.jdbc.common.GXFormEntity;

public class GEntityFileDescriptorImpl implements GEntityFileDescriptor {
	
	private String name;
	private byte[] result;
	private GXFormEntity metadata;

	@Override
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@Override
	public byte[] getResult() {
		return result;
	}

	public void setResult(byte[] result) {
		this.result = result;
	}

	@Override
	public GXFormEntity getMetadata() {
		return metadata;
	}

	public void setMetadata(GXFormEntity metadata) {
		this.metadata = metadata;
	}
}
