package jp.co.kccs.greenearth.xform.jdbc.common;

import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GEntity;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GEntityImpl;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GForeignKey;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GForeignKeyImpl;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GJoinColumn;
import lombok.Getter;
import java.util.List;
import java.util.Objects;

@Getter
public class GXFormEntityForeignKeyImpl implements GXFormEntityForeignKey {
	protected String name;
	protected String refEntity;
	protected List<GXFormEntityForeignKeyColumn> columns;
	protected GXFormEntity entity;
	protected GForeignKey convertedForeignKey;

	public GXFormEntityForeignKeyImpl(String name, String refEntity, List<GXFormEntityForeignKeyColumn> columns, GXFormEntity entity) {
		this.name = name;
		this.refEntity = refEntity;
		this.columns = columns;
		this.entity = entity;
	}

	public GXFormEntityForeignKeyImpl(GXFormEntityForeignKey foreignKey, GXFormEntity parent) {
		this.refEntity = foreignKey.getRefEntity();
		this.columns = foreignKey.getColumns();
		this.name = foreignKey.getName();
		this.columns.replaceAll(column -> new GXFormEntityForeignKeyColumnImpl(column, this));

		this.entity = parent;
	}


	@Override
	public GForeignKey toForeignKey() {
		if (Objects.isNull(convertedForeignKey)) {
			GEntity entity = new GEntityImpl(refEntity);
			List<GJoinColumn> joinColumns = columns.stream().map(GXFormEntityForeignKeyColumn::toJoinColumn).toList();
			convertedForeignKey = new GForeignKeyImpl();
			convertedForeignKey.setName(name);
			convertedForeignKey.setReferenceEntity(entity);
			convertedForeignKey.setEntity(this.entity.toEntity());
			convertedForeignKey.setJoinColumns(joinColumns);
		}
		return convertedForeignKey;
	}
}
