package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts;

import jp.co.kccs.greenearth.framework.jdbc.GRecord;
import jp.co.kccs.greenearth.framework.jdbc.GRecordImpl;
import jp.co.kccs.greenearth.framework.jdbc.entity.GEntityInsert;
import jp.co.kccs.greenearth.framework.jdbc.entity.GXFormEntitySelect;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GCompoundApi;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GTerminatorApi;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GJSqlParserStatement;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GSqlStatement;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.GSqlStatement2QueryPartHandler;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.GSqlStatement2SelectHandler;
import net.sf.jsqlparser.expression.operators.relational.ParenthesedExpressionList;
import net.sf.jsqlparser.statement.Statement;
import net.sf.jsqlparser.statement.insert.Insert;
import net.sf.jsqlparser.statement.select.ParenthesedSelect;
import net.sf.jsqlparser.statement.select.PlainSelect;
import net.sf.jsqlparser.statement.select.Values;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import static jp.co.kccs.greenearth.xform.code.jdbc.core.util.GJdbcToolsUtil.generateRandomChars;

public class GSqlStatement2InsertValuesHandler implements GSqlStatement2QueryPartHandler<GEntityInsert, Statement> {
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
	public GEntityInsert handle(GEntityInsert query, GSqlStatement<Statement> statement) {
		return setValues(query, (Insert) statement.getStatement(), statement);
	}

	protected GEntityInsert setValues(GEntityInsert entityInsert, Insert insert, GSqlStatement<Statement> sqlStatement) {
		GCompoundApi apiType = sqlStatement.getApiType();
		if (insert.getSelect() instanceof Values values) {
			if (values.getExpressions() instanceof ParenthesedExpressionList<?>) {
				if (apiType.getTerminatorType() == GTerminatorApi.EXECUTE_LIST || apiType.getTerminatorType() == GTerminatorApi.EXECUTE_BATCH) {
					List<GRecord> recordList = new ArrayList<>();
					recordList.add(createRecord(insert));
					return entityInsert.values(recordList);
				}
				return entityInsert.values(createRecord(insert));
			}
			if (values.getExpressions().size() == 1 && values.getExpressions().get(0) instanceof ParenthesedSelect parenthesedSelect) {
				PlainSelect plainSelect = (PlainSelect) parenthesedSelect.getSelect();
				return entityInsert.values(new GXFormEntitySelect(selectHandler.handle(new GJSqlParserStatement(plainSelect)), generateRandomChars(5)));

			}
		}
		return null;
	}

	protected GRecord createRecord(Insert insert) {
		GRecord record = new GRecordImpl();
		if (Objects.nonNull(insert.getColumns())) {
			insert.getColumns().forEach(column -> {
				record.setObject(column.getColumnName(), new Object());
			});
		}
		return record;
	}
}
