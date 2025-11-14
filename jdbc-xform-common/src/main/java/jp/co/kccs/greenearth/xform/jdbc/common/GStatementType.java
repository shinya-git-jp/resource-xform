/*
 * Copyright 2024 Kyocera Communication Systems Co., Ltd All rights reserved.
 */
package jp.co.kccs.greenearth.xform.jdbc.common;

/**
 * @author KCCS XXXXX
 * @create GEF_NEXT_DATE
 * @since GEF_NEXT_VERSION
 */
public enum GStatementType {
	SELECT(1),
	INSERT(2),
	UPDATE(3),
	DELETE(4);

	/** データ型 **/
	int value;

	public int getValue() {
		return value;
	}

	GStatementType(int value) {
		this.value = value;
	}
}
