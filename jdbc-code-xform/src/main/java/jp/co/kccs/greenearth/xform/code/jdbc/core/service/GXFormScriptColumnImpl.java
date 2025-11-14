package jp.co.kccs.greenearth.xform.code.jdbc.core.service;

import jp.co.kccs.greenearth.xform.code.jdbc.core.GLikeType;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GTrimType;
import jp.co.kccs.greenearth.xform.jdbc.common.*;
import lombok.Getter;

@Getter
public class GXFormScriptColumnImpl extends GXFormEntityColumnImpl implements GXFormScriptColumn {
	private GTrimType trimColumn;
	private GTrimType trimValue;
	private boolean optional;
	private GLikeType likeType;
	private String alias;
	public GXFormScriptColumnImpl(GXFormEntityColumn column, GXFormEntity entity, GTrimType trimColumn, GTrimType trimValue, boolean optional, GLikeType likeType, String alias) {
		super(column.getType(), column.getName(), column.getSize(), column.getScale(), column.getPhyName(), column.isExclusiveKey(), column.getGenerateType(), entity);
		this.trimColumn = trimColumn;
		this.trimValue = trimValue;
		this.optional = optional;
		this.likeType = likeType;
		this.alias = alias;
	}
	public GXFormScriptColumnImpl(GColumnType type, String name, int size, int scale, String phyName, boolean exclusiveKey, GGenerateType generateType, GXFormEntity entity, GTrimType trimColumn, GTrimType trimValue, boolean optional, GLikeType likeType, String alias) {
		super(type, name, size, scale, phyName, exclusiveKey, generateType, entity);
		this.trimColumn = trimColumn;
		this.trimValue = trimValue;
		this.optional = optional;
		this.likeType = likeType;
		this.alias = alias;
	}
}
