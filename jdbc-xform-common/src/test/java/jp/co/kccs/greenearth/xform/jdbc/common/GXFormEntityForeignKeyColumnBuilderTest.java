package jp.co.kccs.greenearth.xform.jdbc.common;

import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GJoinColumn;
import org.junit.Assert;
import org.junit.Test;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GXFormEntityForeignKeyColumnBuilderTest {

	@Test
	public void testEmptyBuild() {
		
		List<GXFormEntityForeignKeyColumn> columns = new ArrayList<>();
		GXFormEntityForeignKeyBuilder foreignKeyBuilder = new GXFormEntityForeignKeyBuilderImpl(null, null);
		GXFormEntityForeignKeyColumnBuilder builder = new GXFormEntityForeignKeyColumnBuilderImpl(foreignKeyBuilder, columns);
		GXFormEntityForeignKeyBuilder parent = builder.finish();

		GXFormEntityForeignKeyColumn foreignKeyColumn = columns.get(0);
		Assert.assertEquals(parent, foreignKeyBuilder);
		Assert.assertEquals(foreignKeyColumn.getSrcColumn(), null);
		Assert.assertEquals(foreignKeyColumn.getRefColumn(), null);
		Assert.assertEquals(foreignKeyColumn.getConstValue(), null);
		Assert.assertEquals(foreignKeyColumn.isNull(), false);
		Assert.assertEquals(foreignKeyColumn.isBindParameter(), false);
		Assert.assertEquals(foreignKeyColumn.getForeignKey(), null);
	}

	@Test
	public void testFullBuild() {

		List<GXFormEntityForeignKeyColumn> columns = new ArrayList<>();
		Map<String, GXFormEntityForeignKey> foreignKeyMap = new HashMap<>();
		GXFormEntityForeignKeyBuilder foreignKeyBuilder = new GXFormEntityForeignKeyBuilderImpl(null, foreignKeyMap);
		GXFormEntityForeignKeyColumnBuilder builder = new GXFormEntityForeignKeyColumnBuilderImpl(foreignKeyBuilder, columns);
		GXFormEntityForeignKeyBuilder parent = builder
				.srcColumn("srcColumn")
				.refColumn("refColumn")
				.constValue("constValue")
				.isNull(true)
				.bindParameter(true)
				.finish();
		GXFormEntityForeignKey foreignKey = foreignKeyMap.get(null);
		columns.replaceAll(
						column -> new GXFormEntityForeignKeyColumnImpl(column, foreignKey)
				);

		GXFormEntityForeignKeyColumn foreignKeyColumn = columns.get(0);

		Assert.assertEquals(parent, foreignKeyBuilder);
		Assert.assertEquals(foreignKeyColumn.getSrcColumn(), "srcColumn");
		Assert.assertEquals(foreignKeyColumn.getRefColumn(), "refColumn");
		Assert.assertEquals(foreignKeyColumn.getConstValue(), "constValue");
		Assert.assertEquals(foreignKeyColumn.isNull(), true);
		Assert.assertEquals(foreignKeyColumn.isBindParameter(), true);
		Assert.assertEquals(foreignKeyColumn.getForeignKey(), null);
		
	}

	@Test
	public void testToJoinColumn() {

		List<GXFormEntityForeignKeyColumn> columns = new ArrayList<>();
		GXFormEntityBuilder entityBuilder = new GXFormEntityBuilderImpl();
		GXFormEntityForeignKeyBuilder foreignKeyBuilder = entityBuilder.addForeignKey();
		GXFormEntityForeignKeyColumnBuilder builder = foreignKeyBuilder
				.name("foreignKeyName")
				.refEntity("refEntity")
				.addColumn();
		builder
				.srcColumn("srcColumn")
				.refColumn("refColumn")
				.constValue("constValue")
				.isNull(true)
				.bindParameter(true)
				.finish();
		foreignKeyBuilder.finish();
		GXFormEntityForeignKey foreignKey = entityBuilder.build().getForeignKeys().get("foreignKeyName");
		columns.replaceAll(
						column -> new GXFormEntityForeignKeyColumnImpl(column, foreignKey)
				);

		GXFormEntityForeignKeyColumn foreignKeyColumn = foreignKey.getColumns().get(0);

		Assert.assertEquals(foreignKeyColumn.getSrcColumn(), "srcColumn");
		Assert.assertEquals(foreignKeyColumn.getRefColumn(), "refColumn");
		Assert.assertEquals(foreignKeyColumn.getConstValue(), "constValue");
		Assert.assertEquals(foreignKeyColumn.isNull(), true);
		Assert.assertEquals(foreignKeyColumn.isBindParameter(), true);
		Assert.assertNotNull(foreignKeyColumn.getForeignKey());
		
		GJoinColumn joinColumn = foreignKeyColumn.toJoinColumn();
		Assert.assertEquals(joinColumn.getSourceColumn().getName(), "srcColumn");
		Assert.assertEquals(joinColumn.getReferenceColumn().getName(), "refColumn");
		Assert.assertEquals(joinColumn.getConstValue(), "constValue");
		Assert.assertEquals(joinColumn.getIsNull(), true);
		Assert.assertEquals(joinColumn.isUseBindParameter(), true);
		
	}
}
