/*
 * Copyright 2024 Kyocera Communication Systems Co., Ltd All rights reserved.
 */
package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.sql;

public interface GSqlParser<T> {
	T execute(String sqlScript);
}
