package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator;

import jp.co.kccs.greenearth.xform.code.jdbc.core.GCompoundApi;
import jp.co.kccs.greenearth.xform.code.jdbc.core.metadata.GXFormScriptMetadata;
import jp.co.kccs.greenearth.xform.code.jdbc.core.metadata.GXFormScriptMetadataImpl;
import lombok.Getter;
import lombok.Setter;
import net.sf.jsqlparser.statement.Statement;

@Getter
@Setter
public class GJSqlParserStatement implements GSqlStatement<Statement> {
	private Statement statement;
	private String description;
	private GXFormScriptMetadata metadata = new GXFormScriptMetadataImpl();
	private GCompoundApi apiType;
	public GJSqlParserStatement(Statement statement) {
		this.statement = statement;
	}

}
