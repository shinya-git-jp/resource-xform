package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts;

import jp.co.kccs.greenearth.framework.jdbc.GSelect;
import jp.co.kccs.greenearth.framework.jdbc.entity.GEntityInsert;
import jp.co.kccs.greenearth.framework.jdbc.entity.GXFormEntityInsert;
import jp.co.kccs.greenearth.framework.jdbc.entity.GEntitySelect;
import jp.co.kccs.greenearth.framework.jdbc.entity.GXFormEntitySelect;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GApiCode;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GApiCodeImpl;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GSqlStatement;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.GQuery2CodePartHandler;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.GSelect2CodeHandler;
import net.sf.jsqlparser.statement.Statement;

import java.util.List;
import java.util.Objects;

public class GInsert2CodeValuesParamsHandler implements GQuery2CodePartHandler<GEntityInsert, Statement> {
	@Override
	public GApiCode handle(GEntityInsert query, GSqlStatement<Statement> statement) {
		return createRecord(query, statement);
	}
	protected GApiCode createRecord(GEntityInsert query, GSqlStatement<Statement> statement) {
		if (Objects.nonNull(query.getTargetRecord())) {
			return new GApiCodeImpl(createSingleRecord(query), null);
		} else if (Objects.nonNull(query.getTargetRecordList())) {
			return new GApiCodeImpl(createRecordList(query), null);
		} else {
			GXFormEntityInsert entityInsert = (GXFormEntityInsert) query;
			return getCodeHandler(entityInsert.getSelect()).handle((GEntitySelect) entityInsert.getSelect(), statement);
		}
	}
	private String createSingleRecord(GEntityInsert query) {
		StringBuilder output = new StringBuilder("GRecord record = createRecord();" + System.lineSeparator());
		for (String key : query.getTargetRecord().getVariants().keySet()) {
			output.append(String.format("record.setObject(\"%s\",);%n", key));
		}
		return output.toString();
	}
	private String createRecordList(GEntityInsert query) {
		StringBuilder output = new StringBuilder("List<GRecord> recordList = new ArrayList<>();" + System.lineSeparator());
		output.append("GRecord record = createRecord();").append(System.lineSeparator());
		for (String key : query.getTargetRecordList().get(0).getVariants().keySet()) {
			output.append(String.format("record.setObject(\"%s\",);%n", key));
		}
		output.append("recordList.add(record);").append(System.lineSeparator());
		return output.toString();
	}
	private GSelect2CodeHandler getCodeHandler(GSelect<?> subQueryEntitySelect) {
		String subQueryName = ((GXFormEntitySelect) subQueryEntitySelect).getName();
		return new GSelect2CodeHandler(
				List.of(
						new GSelect2CodeUnionParamHandler(),
						new GSelect2CodeSubQueryParamHandler(),
						new GSelect2CodeHavingParamHandler(String.format("havingParams%s", subQueryName)),
						new GSelect2CodeWhereParamsHandler(String.format("whereParams%s", subQueryName)),
						new GSelect2CodeJoinParamsHandler(String.format("joinParams%s", subQueryName)),
						new GSelect2CodeSubQuerySelectHandler(String.format("%s", subQueryName)),
						new GSelect2CodeFieldsHandler(),
						new GSelect2CodeDistinctHandler(),
						new GSelect2CodeGroupByHandler(),
						new GSelect2CodeJoinHandler(String.format("joinParams%s", subQueryName)),
						new GSelect2CodeHavingHandler(String.format("havingParams%s", subQueryName)),
						new GSelect2CodeOrderByHandler(),
						new GSelect2CodeUnionHandler(),
						new GSelect2CodeWhereHandler(String.format("whereParams%s", subQueryName))
				)
		);
	}
}
