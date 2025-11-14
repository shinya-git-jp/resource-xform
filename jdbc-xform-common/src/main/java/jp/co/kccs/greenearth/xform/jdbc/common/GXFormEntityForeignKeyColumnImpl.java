package jp.co.kccs.greenearth.xform.jdbc.common;

import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GColumn;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GColumnImpl;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GEntityImpl;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GJoinColumn;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GJoinColumnImpl;
import lombok.Getter;
import java.util.Objects;

@Getter
public class GXFormEntityForeignKeyColumnImpl implements GXFormEntityForeignKeyColumn {
	protected String srcColumn;
	protected String refColumn;
	protected String constValue;
	protected boolean isNull;
	protected boolean bindParameter;
	protected GXFormEntityForeignKey foreignKey;
	protected GJoinColumn convertedColumn;

	public GXFormEntityForeignKeyColumnImpl(String srcColumn, String refColumn, String constValue, boolean isNull, boolean bindParameter, GXFormEntityForeignKey foreignKey) {
		this.srcColumn = srcColumn;
		this.refColumn = refColumn;
		this.constValue = constValue;
		this.isNull = isNull;
		this.bindParameter = bindParameter;
		this.foreignKey = foreignKey;
	}

	public GXFormEntityForeignKeyColumnImpl(String srcColumn,
											String refColumn,
											String constValue,
											boolean isNull,
											boolean bindParameter) {
		this.srcColumn = srcColumn;
		this.refColumn = refColumn;
		this.constValue = constValue;
		this.isNull = isNull;
		this.bindParameter = bindParameter;
	}
	public GXFormEntityForeignKeyColumnImpl(GXFormEntityForeignKeyColumn column, GXFormEntityForeignKey parent) {
		this(column.getSrcColumn(),
			column.getRefColumn(),
			column.getConstValue(),
			column.isNull(),
			column.isBindParameter());
		this.foreignKey = parent;
	}

	@Override
	public GJoinColumn toJoinColumn() {
		if (Objects.isNull(convertedColumn)) {
			return createConvertedColumn();
		}
		return convertedColumn;
	}
	private GJoinColumn createConvertedColumn() {
		GColumn refJoinColumn = createRefJoinColumn();
		GColumn srcJoinColumn = createSrcJoinColumn();
		convertedColumn = new GJoinColumnImpl();
		convertedColumn.setForeignKey(foreignKey.toForeignKey());
		convertedColumn.setReferenceColumn(refJoinColumn);
		convertedColumn.setSourceColumn(srcJoinColumn);
		convertedColumn.setIsNull(isNull);
		convertedColumn.setUseBindParameter(bindParameter);
		convertedColumn.setConstValue(constValue);
		return convertedColumn;
	}
	private GColumn createRefJoinColumn() {
		GColumn refJoinColumn = new GColumnImpl();
		refJoinColumn.setName(refColumn);
		refJoinColumn.setEntity(new GEntityImpl(foreignKey.getRefEntity()));
		return refJoinColumn;
	}
	private GColumn createSrcJoinColumn() {
		GColumn srcJoinColumn = new GColumnImpl();
		srcJoinColumn.setName(srcColumn);
		srcJoinColumn.setEntity(new GEntityImpl(foreignKey.getEntity().getName()));
		return srcJoinColumn;
	}
}
