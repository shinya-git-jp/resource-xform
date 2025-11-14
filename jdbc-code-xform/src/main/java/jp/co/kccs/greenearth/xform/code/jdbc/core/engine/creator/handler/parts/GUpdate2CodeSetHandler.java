package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts;

import jp.co.kccs.greenearth.framework.jdbc.entity.GEntityUpdate;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GApiCode;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GApiCodeImpl;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GSqlStatement;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.GQuery2CodePartHandler;
import net.sf.jsqlparser.statement.Statement;

import java.util.Objects;

public class GUpdate2CodeSetHandler implements GQuery2CodePartHandler<GEntityUpdate, Statement> {
	@Override
	public GApiCode handle(GEntityUpdate query, GSqlStatement<Statement> statement) {
		return new GApiCodeImpl(createSet(query), null);
	}
	protected String createSet(GEntityUpdate query) {
		if (Objects.nonNull(query.getTargetRecord())) {
			return ".set(record)";
		} else if (Objects.nonNull(query.getTargetRecordList())) {
			return ".set(recordList)";
		}
		return "";
	}
}
