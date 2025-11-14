package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler;

import jp.co.kccs.greenearth.commons.GFrameworkUtils;
import jp.co.kccs.greenearth.framework.jdbc.entity.GEntityDelete;
import jp.co.kccs.greenearth.framework.jdbc.entity.GPKWhereExpression;
import jp.co.kccs.greenearth.framework.jdbc.entity.GUKWhereExpression;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GEntity;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GEntityImpl;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GTerminatorApi;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GSqlStatement;
import lombok.AllArgsConstructor;
import net.sf.jsqlparser.schema.Table;
import net.sf.jsqlparser.statement.Statement;
import net.sf.jsqlparser.statement.delete.Delete;
import java.util.List;
import java.util.Objects;

@AllArgsConstructor
public class GSqlStatement2DeleteHandler implements GSqlStatement2GQueryHandler<GEntityDelete, Statement> {
	private List<GSqlStatement2QueryPartHandler<GEntityDelete, Statement>> partHandlers;

	@Override
	public boolean canHandle(GSqlStatement<Statement> statement) {
		return statement.getStatement() instanceof Delete;
	}

	@Override
	public GEntityDelete handle(GSqlStatement<Statement> statement) {
		Delete delete = (Delete) statement.getStatement();
		GEntityDelete entityDelete = createEntity(delete, statement.getMetadata().getEntities().get(delete.getTable().getName()));
		for (GSqlStatement2QueryPartHandler<GEntityDelete, Statement> partHandler : partHandlers) {
			entityDelete = partHandler.handle(entityDelete, statement);
		}
		if (Objects.isNull(entityDelete) || (
				(!(entityDelete.getWhereExpression() instanceof GUKWhereExpression)
						&&
				!(entityDelete.getWhereExpression() instanceof GPKWhereExpression))
			&&
				(statement.getApiType().getTerminatorType() == GTerminatorApi.EXECUTE_BATCH
						||
				statement.getApiType().getTerminatorType() == GTerminatorApi.EXECUTE_LIST))) {
			return null;
		}
		return entityDelete;
	}
	protected GEntityDelete createEntity(Delete delete, GEntity entity) {
		GEntityDelete entityDelete = GFrameworkUtils.getComponent(GEntityDelete.class);
		String tableName = delete.getTable().getName();
		if (Objects.isNull(entity)) {
			entityDelete.init(new GEntityImpl(tableName), tableName);
		} else {
			entityDelete.init(entity, entity.getName());
		}
		return entityDelete;
	}
}
