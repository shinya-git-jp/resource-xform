/*
 * Copyright 2024 Kyocera Communication Systems Co., Ltd All rights reserved.
 */
package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.sql;

import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GJSqlParserStatement;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GSqlStatement;
import net.sf.jsqlparser.JSQLParserException;
import net.sf.jsqlparser.parser.CCJSqlParserManager;
import net.sf.jsqlparser.statement.Statement;

import java.io.StringReader;

public class GJSqlParser implements GSqlParser<GSqlStatement<Statement>> {
	@Override
	public GSqlStatement<Statement> execute(String sqlScript) {
		CCJSqlParserManager parserManager = new CCJSqlParserManager();
		try {
			Statement statement = parserManager.parse(new StringReader(sqlScript));
			return new GJSqlParserStatement(statement);
		} catch (JSQLParserException e) {
			return new GJSqlParserStatement(null);
		}
	}
}
