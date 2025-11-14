package jp.co.kccs.greenearth.xform.jdbc.common;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GXFormEntityBuilderImpl implements GXFormEntityBuilder {
	protected String name;
	protected List<GXFormEntityColumn> columns = new ArrayList<>();
	protected Map<String, GXFormEntityForeignKey> foreignKeys = new HashMap<>();
	protected String databaseName;
	protected List<GXFormEntityColumn> primaryKey = new ArrayList<>();
	protected String phyName;
	protected Map<String, List<GXFormEntityColumn>> uniqueKeys = new HashMap<>();
	@Override
	public GXFormEntityBuilder name(String name) {
		this.name = name;
		return this;
	}

	@Override
	public GXFormEntityColumnBuilder<GXFormEntityBuilder> addColumn() {
		return new GXFormEntityColumnByEntityBuilder(this, columns);
	}

	@Override
	public GXFormEntityForeignKeyBuilder addForeignKey() {
		return new GXFormEntityForeignKeyBuilderImpl(this, foreignKeys);
	}

	@Override
	public GXFormEntityBuilder databaseName(String databaseName) {
		this.databaseName = databaseName;
		return this;
	}

	@Override
	public GXFormEntityColumnBuilder<GXFormEntityBuilder> addPrimaryKeyColumn() {
		return new GXFormEntityColumnByEntityBuilder(this, primaryKey);
	}

	@Override
	public GXFormEntityBuilder phyName(String physicalName) {
		this.phyName = physicalName;
		return this;
	}

	@Override
	public GXFormEntityUniqueKeyBuilder addUniqueKey() {
		return new GXFormEntityUniqueKeyBuilderImpl(this, uniqueKeys);
	}

	@Override
	public GXFormEntity build() {
		GXFormEntity entity = new GXFormEntityImpl(
				name,
				columns,
				foreignKeys,
				databaseName,
				primaryKey,
				phyName,
				uniqueKeys
		);
		setForeignKeysParent(entity);
		setColumnParent(entity);
		setPrimaryKeyParent(entity);
		setUniqueKeysParent(entity);
		return entity;
	}
	private void setForeignKeysParent(GXFormEntity entity) {
		for (Map.Entry<String, GXFormEntityForeignKey> foreignKeyEntrySet: entity.getForeignKeys().entrySet()) {
			entity.getForeignKeys()
				.replace(
					foreignKeyEntrySet.getKey(),
					new GXFormEntityForeignKeyImpl(foreignKeyEntrySet.getValue(), entity)
				);
		}
	}
	private void setColumnParent(GXFormEntity entity) {
		entity.getColumns()
				.replaceAll(column -> new GXFormEntityColumnImpl(column, entity));
	}
	private void setPrimaryKeyParent(GXFormEntity entity) {
		entity.getPrimaryKey()
				.replaceAll(column -> new GXFormEntityColumnImpl(column, entity));
	}
	private void setUniqueKeysParent(GXFormEntity entity) {
		for (Map.Entry<String, List<GXFormEntityColumn>> columnEntry: entity.getUniqueKeys().entrySet()) {
			columnEntry.getValue().replaceAll(column -> new GXFormEntityColumnImpl(column, entity));
			uniqueKeys.replace(columnEntry.getKey(), columnEntry.getValue());
		}
	}
}
