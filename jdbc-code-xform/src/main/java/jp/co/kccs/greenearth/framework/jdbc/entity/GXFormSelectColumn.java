package jp.co.kccs.greenearth.framework.jdbc.entity;

import jp.co.kccs.greenearth.framework.jdbc.GExpression;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GColumn;

public class GXFormSelectColumn extends GSelectColumnImpl {
	public GXFormSelectColumn(String entityAlias, GColumn column) {
		super(entityAlias, column);
	}
	public GXFormSelectColumn(GExpression exp) {
		super(exp);
	}

	public String getResultSetKey() {
		if (this.getColumn() != null || this.getAlias() != null) {
			return this.getEntityAlias() + "." + this.getColumn().getName();
		} else {
			throw new IllegalStateException("Column alias need to be specified.");
		}
	}
}
