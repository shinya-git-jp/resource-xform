package jp.co.kccs.greenearth.xform.jdbc.common;

import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GColumn;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GColumnImpl;
import lombok.Getter;
import lombok.Setter;

import java.util.Objects;

@Getter
@Setter
public class GXFormEntityColumnImpl implements GXFormEntityColumn {
	protected GColumnType type;
	protected String name;
	protected int size;
	protected int scale;
	protected String phyName;
	protected boolean exclusiveKey;
	protected GGenerateType generateType;
	protected GXFormEntity entity;
	protected GColumn convertedColumn;

	public GXFormEntityColumnImpl(GColumnType type, String name, int size, int scale, String phyName, boolean exclusiveKey, GGenerateType generateType, GXFormEntity entity) {
		this.type = type;
		this.name = name;
		this.size = size;
		this.scale = scale;
		this.phyName = phyName;
		this.exclusiveKey = exclusiveKey;
		this.generateType = generateType;
		this.entity = entity;
	}

	public GXFormEntityColumnImpl(
			GColumnType type,
			String name,
			int size,
			int scale,
			String phyName,
			boolean exclusiveKey,
			GGenerateType generateType) {
		this.type = type;
		this.name = name;
		this.size = size;
		this.scale = scale;
		this.phyName = phyName;
		this.exclusiveKey = exclusiveKey;
		this.generateType = generateType;
	}
	public GXFormEntityColumnImpl(GXFormEntityColumn column, GXFormEntity parent) {
		this(column.getType(),
				column.getName(),
				column.getSize(),
				column.getScale(),
				column.getPhyName(),
				column.isExclusiveKey(),
				column.getGenerateType());
		this.entity = parent;
	}
	public String getName() {
		if (Objects.nonNull(name)) {
			return name;
		}
		return phyName;
	}
	@Override
	public GColumn toColumn() {
		if (Objects.isNull(convertedColumn)) {
			convertedColumn = new GColumnImpl();
			if (Objects.nonNull(type)) {
				convertedColumn.setType(jp.co.kccs.greenearth.framework.jdbc.GColumnType.valueOf(type.getName()));
			}
			convertedColumn.setName(name);
			convertedColumn.setSize(size);
			convertedColumn.setPhyName(phyName);
			convertedColumn.setScale(scale);
			convertedColumn.setExclusiveKey(exclusiveKey);
			convertedColumn.setEntity(entity.toEntity());
			if (Objects.nonNull(generateType)) {
				convertedColumn.setGenerateType(generateType.getValue());
			}
		}
		return convertedColumn;
	}
}
