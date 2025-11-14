package jp.co.kccs.greenearth.xform.jdbc.common;

import java.io.Serializable;

public enum GGenerateType implements Serializable {
	RANDOM_ID("RandomID"),
	REGISTERED_DATE("RegisteredDate"),
	UPDATED_DATE("UpdatedDate");

	String value;
	GGenerateType(String value) {
		this.value = value;
	}

	public String getValue() {
		return value;
	}

	public GGenerateType mapping(String value) {
		return GGenerateType.valueOf(value);
	}

}
