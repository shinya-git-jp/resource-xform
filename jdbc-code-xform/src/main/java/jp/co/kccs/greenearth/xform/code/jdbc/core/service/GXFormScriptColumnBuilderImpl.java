package jp.co.kccs.greenearth.xform.code.jdbc.core.service;

import jp.co.kccs.greenearth.xform.code.jdbc.core.GLikeType;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GTrimType;
import jp.co.kccs.greenearth.xform.jdbc.common.GColumnType;
import jp.co.kccs.greenearth.xform.jdbc.common.GGenerateType;
import jp.co.kccs.greenearth.xform.jdbc.common.GXFormEntity;
import jp.co.kccs.greenearth.xform.jdbc.common.GXFormEntityColumn;
import java.util.List;

public class GXFormScriptColumnBuilderImpl implements GXFormScriptColumnBuilder {
	private GColumnType type;
	private String name;
	private int size;
	private int scale;
	private String phyName;
	private boolean exclusiveKey;
	private GGenerateType generateType;
	private GTrimType trimColumn;
	private GTrimType trimValue;
	private GLikeType likeType;
	private boolean optional;
	private GXFormEntity entity;
	private GXFormScriptBuilder parent;
	private List<GXFormScriptColumn> whereColumns;
	private List<GXFormScriptColumn> selectColumns;
	private List<GXFormScriptColumn> scriptColumns;
	private String alias;
	private boolean isWhereColumn;
	private boolean isSelectColumn;

	GXFormScriptColumnBuilderImpl(GXFormScriptBuilder parent, List<GXFormScriptColumn> scriptColumns, List<GXFormScriptColumn> whereColumns, List<GXFormScriptColumn> selectColumns) {
		this.parent = parent;
		this.scriptColumns = scriptColumns;
		this.whereColumns = whereColumns;
		this.selectColumns = selectColumns;
	}

	@Override
	public GXFormScriptColumnBuilder type(GColumnType columnType) {
		this.type = columnType;
		return this;
	}

	@Override
	public GXFormScriptColumnBuilder name(String name) {
		this.name = name;
		return this;
	}

	@Override
	public GXFormScriptColumnBuilder size(int size) {
		this.size = size;
		return this;
	}

	@Override
	public GXFormScriptColumnBuilder scale(int scale) {
		this.scale = scale;
		return this;
	}

	@Override
	public GXFormScriptColumnBuilder exclusiveKey(boolean exclusiveKeyFlag) {
		this.exclusiveKey = exclusiveKeyFlag;
		return this;
	}

	@Override
	public GXFormScriptColumnBuilder generateType(GGenerateType generateType) {
		this.generateType = generateType;
		return this;
	}

	@Override
	public GXFormScriptColumnBuilder phyName(String phyName) {
		this.phyName = phyName;
		return this;
	}

	@Override
	public GXFormScriptColumnBuilder trimColumn(GTrimType trimColumn) {
		this.trimColumn = trimColumn;
		return this;
	}

	@Override
	public GXFormScriptColumnBuilder trimValue(GTrimType trimValue) {
		this.trimValue = trimValue;
		return this;
	}

	@Override
	public GXFormScriptColumnBuilder entity(GXFormEntity entity) {
		this.entity = entity;
		return this;
	}

	@Override
	public GXFormScriptColumnBuilder like(GLikeType likeType) {
		this.likeType = likeType;
		return this;
	}

	@Override
	public GXFormScriptColumnBuilder optional(boolean optional) {
		this.optional = optional;
		return this;
	}

	@Override
	public GXFormScriptColumnBuilder fromColumn(GXFormEntityColumn column) {
		this.type = column.getType();
		this.name = column.getName();
		this.size = column.getSize();
		this.scale = column.getScale();
		this.phyName = column.getPhyName();
		this.generateType = column.getGenerateType();
		this.exclusiveKey = column.isExclusiveKey();
		this.entity = column.getEntity();
		return this;
	}

	@Override
	public GXFormScriptColumnBuilder alias(String alias) {
		this.alias = alias;
		return this;
	}

	@Override
	public GXFormScriptColumnBuilder isSelectColumn(boolean flag) {
		this.isSelectColumn = flag;
		return this;
	}

	@Override
	public GXFormScriptColumnBuilder isWhereColumn(boolean flag) {
		this.isWhereColumn = flag;
		return this;
	}

	@Override
	public GXFormScriptBuilder finish() {
		GXFormScriptColumn column = new GXFormScriptColumnImpl(
				type,
				name,
				size,
				scale,
				phyName,
				exclusiveKey,
				generateType,
				entity,
				this.trimColumn,
				this.trimValue,
				this.optional,
				this.likeType,
				this.alias
		);
		if (isWhereColumn) {
			whereColumns.add(column);
		}
		if (isSelectColumn) {
			selectColumns.add(column);
		}
		scriptColumns.add(column);
		return parent;
	}
}
