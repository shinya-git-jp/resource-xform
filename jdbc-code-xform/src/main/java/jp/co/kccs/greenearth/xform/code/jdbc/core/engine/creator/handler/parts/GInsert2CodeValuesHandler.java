package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts;

import jp.co.kccs.greenearth.framework.jdbc.entity.GEntityInsert;
import jp.co.kccs.greenearth.framework.jdbc.entity.GXFormEntityInsert;
import jp.co.kccs.greenearth.framework.jdbc.entity.GXFormEntitySelect;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GApiCode;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GApiCodeImpl;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GSqlStatement;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.GQuery2CodePartHandler;
import net.sf.jsqlparser.statement.Statement;

import java.util.Objects;

public class GInsert2CodeValuesHandler implements GQuery2CodePartHandler<GEntityInsert, Statement> {
	@Override
	public GApiCode handle(GEntityInsert query, GSqlStatement<Statement> statement) {
		if (Objects.nonNull(query.getTargetRecord())) {
			return  new GApiCodeImpl(".values(record)", null);
		} else if (Objects.nonNull(query.getTargetRecordList())) {
			return new GApiCodeImpl(".values(recordList)", null);
		} else {
			GXFormEntityInsert insert = (GXFormEntityInsert) query;
			GXFormEntitySelect select = (GXFormEntitySelect) insert.getSelect();
			return new GApiCodeImpl(String.format(".values(%s)", select.getName()), null);
		}
	}
}
