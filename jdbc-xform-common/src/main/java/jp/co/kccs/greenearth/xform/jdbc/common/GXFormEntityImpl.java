package jp.co.kccs.greenearth.xform.jdbc.common;

import jp.co.kccs.greenearth.commons.collection.GListMap;
import jp.co.kccs.greenearth.commons.collection.GListMapImpl;
import jp.co.kccs.greenearth.framework.jdbc.GDatabase;
import jp.co.kccs.greenearth.framework.jdbc.GDatabaseImpl;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GColumn;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GEntity;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GEntityImpl;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GForeignKey;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GPrimaryKey;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GPrimaryKeyImpl;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GUniqueKey;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GUniqueKeyImpl;
import lombok.AllArgsConstructor;
import lombok.Getter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

@Getter
@AllArgsConstructor
public class GXFormEntityImpl implements GXFormEntity {
	protected String name;
	protected List<GXFormEntityColumn> columns;
	protected Map<String, GXFormEntityForeignKey> foreignKeys;
	protected String databaseName;
	protected List<GXFormEntityColumn> primaryKey;
	protected String phyName;
	protected Map<String, List<GXFormEntityColumn>> uniqueKeys;

	public String getName() {
		if (Objects.nonNull(name)) {
			return name;
		}
		return phyName;
	}
	@Override
	public GEntity toEntity() {
		GEntity entity = new GEntityImpl(name);
		GDatabase database = new GDatabaseImpl();
		database.setName(databaseName);
		entity.setDatabase(database);
		entity.setPhyName(phyName);

		GListMap<String, GColumn> entityColumns = new GListMapImpl<>();
		columns.forEach(column-> {
			GColumn gColumn = column.toColumn();
			entityColumns.put(column.getName(), gColumn);
		});
		entity.setColumns(entityColumns);
		entity.setPrimaryKey(createPrimaryKey());
		entity.setUniqueKeys(createUniqueKeys());
		entity.setForeignKeys(createForeignKeys());
		return entity;
	}
	private GPrimaryKey createPrimaryKey() {
		GPrimaryKey gPrimaryKey = new GPrimaryKeyImpl();
		List<GColumn> primaryKeyColumns = primaryKey.stream()
				.map(GXFormEntityColumn::toColumn).toList();
		gPrimaryKey.setReferenceColumns(primaryKeyColumns);
		return gPrimaryKey;
	}
	private Map<String, GUniqueKey> createUniqueKeys() {
		Map<String, GUniqueKey> uniqueKeyMap = new HashMap<>();
		uniqueKeys.forEach((key, value)-> {
			uniqueKeyMap.put(key, createUniqueKey(key, value));
		});
		return uniqueKeyMap;
	}
	private GUniqueKey createUniqueKey(String uniqueKeyName, List<GXFormEntityColumn> uniqueKeyColumns) {
		GUniqueKey uniqueKey = new GUniqueKeyImpl();
		uniqueKey.setName(uniqueKeyName);
		uniqueKey.setReferenceColumns(uniqueKeyColumns.stream()
				.map(GXFormEntityColumn::toColumn).toList());
		return uniqueKey;
	}
	private Map<String, GForeignKey> createForeignKeys() {
		Map<String, GForeignKey> foreignKeyMap = new HashMap<>();
		foreignKeys.forEach((key, fk)-> {
			GForeignKey foreignKey = fk.toForeignKey();
			foreignKey.setName(key);
			foreignKeyMap.put(key, foreignKey);
		});
		return foreignKeyMap;
	}
}
