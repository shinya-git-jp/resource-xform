package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts;

import jp.co.kccs.greenearth.framework.jdbc.entity.GEntitySelect;
import jp.co.kccs.greenearth.framework.jdbc.entity.GSelectColumn;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.GQuery2CodePartHandler;
import net.sf.jsqlparser.statement.Statement;

import java.util.Objects;

public abstract class GAbstractSelect2CodePartHandler implements GQuery2CodePartHandler<GEntitySelect, Statement> {
	protected String getColumnName(GSelectColumn selectColumn) {
		return (Objects.nonNull(selectColumn.getColumn().getEntity()) ?
				selectColumn.getColumn().getEntity().getName() + "." : "") +
				selectColumn.getColumn().getName();
	}
}
