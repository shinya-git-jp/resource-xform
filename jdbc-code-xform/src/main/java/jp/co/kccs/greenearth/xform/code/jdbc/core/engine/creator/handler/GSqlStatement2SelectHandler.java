package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler;

import jp.co.kccs.greenearth.commons.GFrameworkUtils;
import jp.co.kccs.greenearth.framework.jdbc.entity.GEntitySelect;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GEntity;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GEntityImpl;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GSqlStatement;
import lombok.AllArgsConstructor;
import net.sf.jsqlparser.schema.Table;
import net.sf.jsqlparser.statement.Statement;
import net.sf.jsqlparser.statement.select.PlainSelect;

import java.util.List;
import java.util.Objects;

@AllArgsConstructor
public class GSqlStatement2SelectHandler implements GSqlStatement2GQueryHandler<GEntitySelect, Statement> {
	private List<GSqlStatement2QueryPartHandler<GEntitySelect, Statement>> partHandlers;

	@Override
	public boolean canHandle(GSqlStatement<Statement> statement) {
		return statement.getStatement() instanceof PlainSelect;
	}

	@Override
	public GEntitySelect handle(GSqlStatement<Statement> statement) {
		PlainSelect select = (PlainSelect) statement.getStatement();
		GEntitySelect entitySelect = createSelect(select, statement.getMetadata().getEntities().get(((Table) select.getFromItem()).getName()));
		for (GSqlStatement2QueryPartHandler<GEntitySelect, Statement> partHandler : partHandlers) {
			entitySelect = partHandler.handle(entitySelect, statement);
		}
		return entitySelect;
	}

	protected GEntitySelect createSelect(PlainSelect select, GEntity entity) {
		GEntitySelect entitySelect = GFrameworkUtils.getComponent(GEntitySelect.class);
		Table table = (Table) select.getFromItem();
		String alias = table.getName();
		if (Objects.nonNull(table.getAlias())) {
			alias = table.getAlias().getName();
		}
		if (Objects.isNull(entity)) {
			entitySelect.init(new GEntityImpl(table.getName()), alias);
		} else {
			entitySelect.init(entity, alias);
		}
		return entitySelect;
	}
}
