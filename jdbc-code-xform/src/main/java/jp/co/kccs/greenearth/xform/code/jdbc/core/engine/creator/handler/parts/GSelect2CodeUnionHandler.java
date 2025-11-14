package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts;

import jp.co.kccs.greenearth.commons.collection.GPair;
import jp.co.kccs.greenearth.framework.jdbc.GSelect;
import jp.co.kccs.greenearth.framework.jdbc.entity.GEntitySelect;
import jp.co.kccs.greenearth.framework.jdbc.entity.GXFormEntitySelect;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GApiCode;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GApiCodeImpl;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GSqlStatement;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.GQuery2CodePartHandler;
import net.sf.jsqlparser.statement.Statement;

import java.util.List;

public class GSelect2CodeUnionHandler implements GQuery2CodePartHandler<GEntitySelect, Statement> {
	@Override
	public GApiCode handle(GEntitySelect query, GSqlStatement<Statement> statement) {
		StringBuilder output = new StringBuilder();
		List<GPair<GSelect<?>, Boolean>> unionList = query.getUnionList();
		for (GPair<GSelect<?>, Boolean> gSelectBooleanGPair : unionList) {
			if (gSelectBooleanGPair.getFirst() instanceof GXFormEntitySelect unionEntitySelect) {
				if (gSelectBooleanGPair.getSecond()) {
					output.append(String.format(".unionAll(%s)", unionEntitySelect.getName()));
				} else {
					output.append(String.format(".union(%s)", unionEntitySelect.getName()));
				}
			}
		}
		return new GApiCodeImpl(output.toString(), null);
	}
}
