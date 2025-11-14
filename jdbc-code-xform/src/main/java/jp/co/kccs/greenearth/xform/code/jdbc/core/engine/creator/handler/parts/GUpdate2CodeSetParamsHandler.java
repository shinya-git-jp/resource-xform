package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts;

import jp.co.kccs.greenearth.framework.jdbc.entity.GEntityUpdate;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GApiCode;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GApiCodeImpl;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GSqlStatement;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.GQuery2CodePartHandler;
import net.sf.jsqlparser.statement.Statement;

import java.util.Objects;

public class GUpdate2CodeSetParamsHandler implements GQuery2CodePartHandler<GEntityUpdate, Statement> {
	@Override
	public GApiCode handle(GEntityUpdate query, GSqlStatement<Statement> statement) {
		return new GApiCodeImpl(createSetRecord(query), null);
	}
	protected String createSetRecord(GEntityUpdate query) {
		StringBuilder output = new StringBuilder();
		if (Objects.nonNull(query.getTargetRecordList())) {
			output.append(createRecordList(query));
		} else if (Objects.nonNull(query.getTargetRecord())) {
			output.append(createSingleRecord(query));
		}
		return output.toString();
	}
	private String createSingleRecord(GEntityUpdate query) {
		StringBuilder output = new StringBuilder();
		output.append("GRecord record = createRecord();").append(System.lineSeparator());
		for (String key : query.getTargetRecord().getVariants().keySet()) {
			output.append(String.format("record.setObject(\"%s\",);%n", key));
		}
		return output.toString();
	}
	private String createRecordList(GEntityUpdate query) {
		StringBuilder output = new StringBuilder();
		output.append("List<GRecord> recordList = new ArrayList<>();").append(System.lineSeparator());
		output.append("GRecord record = createRecord();").append(System.lineSeparator());
		for (String key : query.getTargetRecordList().get(0).getVariants().keySet()) {
			output.append(String.format("record.setObject(\"%s\",);%n", key));
		}
		output.append("recordList.add(record);").append(System.lineSeparator());
		return output.toString();
	}
}
