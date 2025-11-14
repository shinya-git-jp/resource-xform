package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler;

import jp.co.kccs.greenearth.commons.GFrameworkUtils;
import jp.co.kccs.greenearth.framework.jdbc.entity.GEntityUpdate;
import jp.co.kccs.greenearth.framework.jdbc.entity.GPKWhereExpression;
import jp.co.kccs.greenearth.framework.jdbc.entity.GUKWhereExpression;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GEntity;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GEntityImpl;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GTerminatorApi;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GSqlStatement;
import lombok.AllArgsConstructor;
import net.sf.jsqlparser.statement.Statement;
import net.sf.jsqlparser.statement.update.Update;
import java.util.List;
import java.util.Objects;

@AllArgsConstructor
public class GSqlStatement2UpdateHandler implements GSqlStatement2GQueryHandler<GEntityUpdate, Statement> {
	private List<GSqlStatement2QueryPartHandler<GEntityUpdate, Statement>> partHandlers;

	@Override
	public boolean canHandle(GSqlStatement<Statement> statement) {
		return statement.getStatement() instanceof Update;
	}

	@Override
	public GEntityUpdate handle(GSqlStatement<Statement> statement) {
		Update update = (Update) statement.getStatement();
		GEntityUpdate entityUpdate = createEntityUpdate(update, statement.getMetadata().getEntities().get(update.getTable().getName()));
		for (GSqlStatement2QueryPartHandler<GEntityUpdate, Statement> partHandler : partHandlers) {
			entityUpdate = partHandler.handle(entityUpdate, statement);
		}
		if (Objects.isNull(entityUpdate) || (
				(!(entityUpdate.getWhereExpression() instanceof GUKWhereExpression)
						&&
						!(entityUpdate.getWhereExpression() instanceof GPKWhereExpression))
						&&
						(statement.getApiType().getTerminatorType() == GTerminatorApi.EXECUTE_BATCH
								||
								statement.getApiType().getTerminatorType() == GTerminatorApi.EXECUTE_LIST))) {
			return null;
		}
		return entityUpdate;
	}
	protected GEntityUpdate createEntityUpdate(Update update, GEntity entity) {
		GEntityUpdate entityUpdate = GFrameworkUtils.getComponent(GEntityUpdate.class);
		String tableName = update.getTable().getName();
		if (Objects.isNull(entity)) {
			entityUpdate.init(new GEntityImpl(tableName), tableName);
		} else {
			entityUpdate.init(entity, tableName);
		}
		return entityUpdate;
	}
}
