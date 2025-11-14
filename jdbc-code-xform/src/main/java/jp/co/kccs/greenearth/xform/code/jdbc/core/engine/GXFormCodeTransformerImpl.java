/*
 * Copyright 2024 Kyocera Communication Systems Co., Ltd All rights reserved.
 */
package jp.co.kccs.greenearth.xform.code.jdbc.core.engine;

import jp.co.kccs.greenearth.commons.GFrameworkUtils;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GApiCode;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GJSqlParserStatement;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GXFormScriptCodeCreator;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.sql.GJSqlParser;
import jp.co.kccs.greenearth.xform.code.jdbc.core.metadata.GXFormScriptMetadata;
import jp.co.kccs.greenearth.xform.code.jdbc.core.service.GSqlDescriptor;
import net.sf.jsqlparser.statement.Statement;

import java.util.Objects;

/**
 * @author KCCS XXXXX
 * @create GEF_NEXT_DATE
 * @since GEF_NEXT_VERSION
 */
public class GXFormCodeTransformerImpl implements GXFormCodeTransformer {
	private GJSqlParser sqlParser;

	public GXFormCodeTransformerImpl(GJSqlParser parser) {
		this.sqlParser = parser;
	}
	@Override
	public GApiCode transform(GSqlDescriptor sqlDescriptor, GXFormScriptMetadata jdbcMetadata) {
		GJSqlParserStatement sqlStatement = (GJSqlParserStatement) sqlParser.execute(sqlDescriptor.getSqlScript());
		if (Objects.nonNull(sqlStatement.getStatement())) {
			GXFormScriptCodeCreator<Statement> creator = GFrameworkUtils.getComponent(GXFormScriptCodeCreator.class.getName());
			sqlStatement.setDescription(sqlDescriptor.getDescription());
			sqlStatement.setMetadata(jdbcMetadata);
			sqlStatement.setApiType(sqlDescriptor.getApiType());
			return creator.process(sqlStatement);
		}
		return null;
	}
}
