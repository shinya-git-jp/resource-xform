package jp.co.kccs.greenearth.xform.jdbc.common;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class GXFormEntityForeignKeyBuilderImpl implements GXFormEntityForeignKeyBuilder {
	private String name;
	private String refEntity;
	private List<GXFormEntityForeignKeyColumn> columns = new ArrayList<>();
	private GXFormEntity entity;
	private GXFormEntityBuilder parent;
	private Map<String, GXFormEntityForeignKey> foreignKeyMap;

	public GXFormEntityForeignKeyBuilderImpl(GXFormEntityBuilder parent, Map<String, GXFormEntityForeignKey> foreignKeyMap) {
		this.parent = parent;
		this.foreignKeyMap = foreignKeyMap;
	}

	@Override
	public GXFormEntityForeignKeyBuilder name(String name) {
		this.name = name;
		return this;
	}

	@Override
	public GXFormEntityForeignKeyBuilder entity(GXFormEntity entity) {
		this.entity = entity;
		return this;
	}

	@Override
	public GXFormEntityForeignKeyBuilder refEntity(String refEntity) {
		this.refEntity = refEntity;
		return this;
	}

	@Override
	public GXFormEntityForeignKeyColumnBuilder addColumn() {
		return new GXFormEntityForeignKeyColumnBuilderImpl(this, columns);
	}

	@Override
	public GXFormEntityBuilder finish() {
		GXFormEntityForeignKey foreignKey = new GXFormEntityForeignKeyImpl(name, refEntity, columns, entity);
		setForeignKeyColumnParent(foreignKey);
		foreignKeyMap.put(name, foreignKey);
		return parent;
	}
	private void setForeignKeyColumnParent(GXFormEntityForeignKey foreignKey) {
		foreignKey.getColumns()
				.replaceAll(
						column -> new GXFormEntityForeignKeyColumnImpl(column, foreignKey));
	}
}
