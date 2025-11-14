package jp.co.kccs.greenearth.xform.jdbc.common;

import java.util.List;

public class GXFormEntityForeignKeyColumnBuilderImpl implements GXFormEntityForeignKeyColumnBuilder {
	private String srcColumn;
	private String refColumn;
	private String constValue;
	private boolean isNull;
	private boolean bindParameter;
	private GXFormEntityForeignKeyBuilder parent;
	private List<GXFormEntityForeignKeyColumn> columnList;
	public GXFormEntityForeignKeyColumnBuilderImpl(GXFormEntityForeignKeyBuilder parent, List<GXFormEntityForeignKeyColumn> columns) {
		this.parent = parent;
		this.columnList = columns;
	}

	@Override
	public GXFormEntityForeignKeyColumnBuilder srcColumn(String srcColumn) {
		this.srcColumn = srcColumn;
		return this;
	}

	@Override
	public GXFormEntityForeignKeyColumnBuilder refColumn(String refColumn) {
		this.refColumn = refColumn;
		return this;
	}

	@Override
	public GXFormEntityForeignKeyColumnBuilder constValue(String constValue) {
		this.constValue = constValue;
		return this;
	}

	@Override
	public GXFormEntityForeignKeyColumnBuilder isNull(boolean isNull) {
		this.isNull = isNull;
		return this;
	}

	@Override
	public GXFormEntityForeignKeyColumnBuilder bindParameter(boolean bindParameter) {
		this.bindParameter = bindParameter;
		return this;
	}

	@Override
	public GXFormEntityForeignKeyBuilder finish() {
		columnList.add(new GXFormEntityForeignKeyColumnImpl(
				srcColumn,
				refColumn,
				constValue,
				isNull,
				bindParameter,
				null
		));
		return parent;
	}
}
