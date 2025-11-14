package jp.co.kccs.greenearth.framework.jdbc.entity;

import jp.co.kccs.greenearth.framework.jdbc.GSelect;
import jp.co.kccs.greenearth.framework.jdbc.entity.sql.GEntityResultSetHandler;
import jp.co.kccs.greenearth.framework.jdbc.entity.sql.GEntitySQLGenerator;
import jp.co.kccs.greenearth.framework.jdbc.sql.GSQLExecuter;
import lombok.Getter;
import java.util.Map;

@Getter
public class GXFormEntityInsert extends GEntityInsertImpl {
	private GSelect<?> select = null;


	public GXFormEntityInsert(Map<String, GEntitySQLGenerator> entitySQLGeneratorMap, Map<String, GSQLExecuter> sqlExecuterMap, Map<String, GEntityResultSetHandler> entityResultSetHandlerMap) {
		super(entitySQLGeneratorMap, sqlExecuterMap, entityResultSetHandlerMap);
	}

	@Override
	public GEntityInsert values(GSelect<?> select) {
		this.select = select;
		return this;
	}

}
