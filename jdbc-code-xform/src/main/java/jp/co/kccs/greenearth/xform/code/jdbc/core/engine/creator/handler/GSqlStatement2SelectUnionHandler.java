package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler;

import jp.co.kccs.greenearth.commons.GFrameworkUtils;
import jp.co.kccs.greenearth.framework.jdbc.entity.GEntitySelect;
import jp.co.kccs.greenearth.framework.jdbc.entity.GXFormEntitySelect;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GJSqlParserStatement;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GSqlStatement;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts.GSqlStatement2SelectDistinctHandler;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts.GSqlStatement2SelectFieldHandler;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts.GSqlStatement2SelectGroupByHandler;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts.GSqlStatement2SelectHavingHandler;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts.GSqlStatement2SelectJoinHandler;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts.GSqlStatement2SelectOrderByHandler;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts.GSqlStatement2SelectWhereHandler;
import net.sf.jsqlparser.statement.Statement;
import net.sf.jsqlparser.statement.select.SetOperationList;
import java.util.List;
import static jp.co.kccs.greenearth.xform.code.jdbc.core.util.GJdbcToolsUtil.generateRandomChars;

public class GSqlStatement2SelectUnionHandler implements GSqlStatement2GQueryHandler<GEntitySelect, Statement> {
	private GSqlStatement2SelectHandler selectHandler = new GSqlStatement2SelectHandler(
			List.of(new GSqlStatement2SelectJoinHandler(),
					new GSqlStatement2SelectFieldHandler(),
					new GSqlStatement2SelectDistinctHandler(),
					new GSqlStatement2SelectGroupByHandler(),
					new GSqlStatement2SelectHavingHandler(),
					new GSqlStatement2SelectOrderByHandler(),
					new GSqlStatement2SelectWhereHandler())
	);

	@Override
	public boolean canHandle(GSqlStatement<Statement> statement) {
		return statement.getStatement() instanceof SetOperationList;
	}

	@Override
	public GEntitySelect handle(GSqlStatement<Statement> statement) {
		GSqlStatement2SelectHandler handler = GFrameworkUtils.getComponent(GSqlStatement2SelectHandler.class);
		if (statement.getStatement() instanceof SetOperationList setOperationList) {
			GSqlStatement<Statement> childStatement = new GJSqlParserStatement(setOperationList.getSelect(0));
			childStatement.setApiType(statement.getApiType());
			childStatement.setMetadata(statement.getMetadata());
			GEntitySelect select = handler.handle(childStatement);
			for (int i = 1; i < setOperationList.getSelects().size(); i++) {
				GSqlStatement<Statement> childStatement2 = new GJSqlParserStatement(setOperationList.getSelect(i));
				childStatement.setMetadata(statement.getMetadata());
				GEntitySelect unionSelect = new GXFormEntitySelect(selectHandler.handle(childStatement2), "UnionQuery_" + generateRandomChars(5));
				if (setOperationList.getOperation(i - 1).toString().equals("UNION ALL")) {
					select = select.unionAll(unionSelect);
				} else {
					select = select.union(unionSelect);
				}
			}
			return select;
		}
		return null;
	}
}
