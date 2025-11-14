package jp.co.kccs.greenearth.xform.jdbc.common;

import jp.co.kccs.greenearth.framework.jdbc.GColumnType;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GEntity;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GEntityImpl;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GForeignKey;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GForeignKeyImpl;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GJoinColumn;
import org.junit.Assert;
import org.junit.Test;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GXFormEntityForeignKeyBuilderTest {

	@Test
	public void testEmptyBuild() {
		Map<String, GXFormEntityForeignKey> foreignKeyMap = new HashMap<>();
		GXFormEntityBuilder entityBuilder = new GXFormEntityBuilderImpl();
		GXFormEntityForeignKeyBuilder builder = new GXFormEntityForeignKeyBuilderImpl(entityBuilder, foreignKeyMap);
		GXFormEntityBuilder finishEntityBuilder = builder.finish();
		
		GXFormEntityForeignKey foreignKey = foreignKeyMap.get(null);
		
		Assert.assertEquals(finishEntityBuilder, entityBuilder);
		Assert.assertEquals(foreignKey.getName(), null);
		Assert.assertEquals(foreignKey.getEntity(), null);
		Assert.assertEquals(foreignKey.getRefEntity(), null);
		Assert.assertEquals(foreignKey.getColumns().size(), 0);
		
	}

	@Test
	public void testFullBuild() {
		
		Map<String, GXFormEntityForeignKey> foreignKeyMap = new HashMap<>();
		GXFormEntityBuilder entityBuilder = new GXFormEntityBuilderImpl();
		GXFormEntityForeignKeyBuilder builder = new GXFormEntityForeignKeyBuilderImpl(entityBuilder, foreignKeyMap);
		GXFormEntityBuilder finishEntityBuilder = builder.refEntity("refEntity")
				.name("foreignKeyName")
				.refEntity("refEntity")
				.addColumn()
					.srcColumn("srcColumn")
					.refColumn("refColumn")
					.finish()
				.addColumn()
					.refColumn("constRefColumn")
					.constValue("constValue")
					.finish()
				.addColumn()
					.refColumn("nullRefColumn")
					.isNull(true)
					.finish()
				.addColumn()
					.refColumn("bindParameterRefColumn")
					.bindParameter(true)
				.finish().finish();
		
		GXFormEntityForeignKey foreignKey = foreignKeyMap.get("foreignKeyName");
		
		Assert.assertEquals(finishEntityBuilder, entityBuilder);
		Assert.assertEquals(foreignKey.getName(), "foreignKeyName");
		Assert.assertEquals(foreignKey.getEntity(), null);
		Assert.assertEquals(foreignKey.getRefEntity(), "refEntity");
		Assert.assertEquals(foreignKey.getColumns().size(), 4);
		
		Assert.assertEquals(foreignKey.getColumns().get(0).getSrcColumn(), "srcColumn");
		Assert.assertEquals(foreignKey.getColumns().get(0).getRefColumn(), "refColumn");
		Assert.assertEquals(foreignKey.getColumns().get(0).getConstValue(), null);
		Assert.assertEquals(foreignKey.getColumns().get(0).isNull(), false);
		Assert.assertEquals(foreignKey.getColumns().get(0).isBindParameter(), false);
		Assert.assertEquals(foreignKey.getColumns().get(1).getSrcColumn(), null);
		Assert.assertEquals(foreignKey.getColumns().get(1).getRefColumn(), "constRefColumn");
		Assert.assertEquals(foreignKey.getColumns().get(1).getConstValue(), "constValue");
		Assert.assertEquals(foreignKey.getColumns().get(1).isNull(), false);
		Assert.assertEquals(foreignKey.getColumns().get(1).isBindParameter(), false);
		Assert.assertEquals(foreignKey.getColumns().get(2).getSrcColumn(), null);
		Assert.assertEquals(foreignKey.getColumns().get(2).getRefColumn(), "nullRefColumn");
		Assert.assertEquals(foreignKey.getColumns().get(2).getConstValue(), null);
		Assert.assertEquals(foreignKey.getColumns().get(2).isNull(), true);
		Assert.assertEquals(foreignKey.getColumns().get(2).isBindParameter(), false);
		Assert.assertEquals(foreignKey.getColumns().get(3).getSrcColumn(), null);
		Assert.assertEquals(foreignKey.getColumns().get(3).getRefColumn(), "bindParameterRefColumn");
		Assert.assertEquals(foreignKey.getColumns().get(3).getConstValue(), null);
		Assert.assertEquals(foreignKey.getColumns().get(3).isNull(), false);
		Assert.assertEquals(foreignKey.getColumns().get(3).isBindParameter(), true);
	}
}
