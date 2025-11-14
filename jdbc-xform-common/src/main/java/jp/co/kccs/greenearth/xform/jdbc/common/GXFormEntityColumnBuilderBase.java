package jp.co.kccs.greenearth.xform.jdbc.common;


import java.util.List;

public abstract class GXFormEntityColumnBuilderBase<T> implements GXFormEntityColumnBuilder<T> {
	protected GColumnType type;
	protected String name;
	protected int size;
	protected int scale;
	protected String phyName;
	protected boolean exclusiveKey;
	protected GGenerateType generateType;
	protected T parent;
	protected List<GXFormEntityColumn> columns;

	@Override
	public GXFormEntityColumnBuilder<T> type(GColumnType type) {
		this.type = type;
		return this;
	}

	@Override
	public GXFormEntityColumnBuilder<T> name(String name) {
		this.name = name;
		return this;
	}

	@Override
	public GXFormEntityColumnBuilder<T> size(int size) {
		this.size = size;
		return this;
	}

	@Override
	public GXFormEntityColumnBuilder<T> scale(int scale) {
		this.scale = scale;
		return this;
	}

	@Override
	public GXFormEntityColumnBuilder<T> exclusiveKey(boolean exclusiveKeyFlag) {
		this.exclusiveKey = exclusiveKeyFlag;
		return this;
	}

	@Override
	public GXFormEntityColumnBuilder<T> generateType(GGenerateType generateType) {
		this.generateType = generateType;
		return this;
	}

	@Override
	public GXFormEntityColumnBuilder<T> phyName(String phyName) {
		this.phyName = phyName;
		return this;
	}

	public T finish() {
		columns.add(new GXFormEntityColumnImpl(
				type,
				name,
				size,
				scale,
				phyName,
				exclusiveKey,
				generateType
		));
		return parent;
	}
}
