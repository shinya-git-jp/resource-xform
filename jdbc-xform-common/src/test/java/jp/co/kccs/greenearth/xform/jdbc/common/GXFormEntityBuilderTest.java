package jp.co.kccs.greenearth.xform.jdbc.common;

import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GEntity;
import org.junit.Assert;
import org.junit.Test;

public class GXFormEntityBuilderTest {

	@Test
	public void testEmptyBuild() {
		GXFormEntityBuilder builder = new GXFormEntityBuilderImpl();
		GXFormEntity xFormEntity = builder.build();
		Assert.assertTrue(xFormEntity.getColumns().isEmpty());
		Assert.assertNull(xFormEntity.getName());
		Assert.assertNull(xFormEntity.getDatabaseName());
		Assert.assertTrue(xFormEntity.getForeignKeys().isEmpty());
		Assert.assertNull(xFormEntity.getPhyName());
		Assert.assertTrue(xFormEntity.getPrimaryKey().isEmpty());
		Assert.assertTrue(xFormEntity.getUniqueKeys().isEmpty());
	}

	@Test
	public void testFullBuild() {
		GXFormEntityBuilder builder = new GXFormEntityBuilderImpl();
		GXFormEntity xFormEntity = builder.name("xFormEntityNameTest")
				.phyName("xFormEntityPhysicalNameTest")
				.databaseName("xFormEntityDatabaseName")
				.addColumn()
					.name("xFormEntityColumnName")
					.phyName("xFormEntityColumnPhyName")
					.type(GColumnType.VARCHAR)
					.size(32)
					.scale(5)
					.exclusiveKey(true)
					.generateType(GGenerateType.RANDOM_ID)
					.finish()
				.addColumn()
					.name("xFormEntityColumnName02")
					.phyName("xFormEntityColumnPhyName02")
					.type(GColumnType.NUMERIC)
					.size(20)
					.scale(3)
					.exclusiveKey(false)
					.generateType(GGenerateType.RANDOM_ID)
					.finish()
				.addPrimaryKeyColumn()
					.name("primaryKeyColumnName")
					.phyName("primaryKeyColumnPhyName")
					.type(GColumnType.VARCHAR)
					.size(32)
					.scale(10)
					.exclusiveKey(false)
					.generateType(GGenerateType.RANDOM_ID)
					.finish()
				.addUniqueKey()
					.name("unionKeyName")
					.addColumn()
						.name("unionKeyColumnName")
						.phyName("unionKeyColumnPhyName")
						.size(32)
						.scale(10)
						.type(GColumnType.DATE)
						.generateType(GGenerateType.REGISTERED_DATE)
						.exclusiveKey(true)
						.finish()
					.addColumn()
						.name("unionKeyColumnName02")
						.phyName("unionKeyColumnPhyName02")
						.size(20)
						.scale(0)
						.type(GColumnType.LONG)
						.generateType(GGenerateType.RANDOM_ID)
						.exclusiveKey(false)
						.finish()
					.finish()
				.addForeignKey()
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
						.finish()
				.finish()
				.build();
		
		Assert.assertEquals(xFormEntity.getName(), "xFormEntityNameTest");
		Assert.assertEquals(xFormEntity.getPhyName(), "xFormEntityPhysicalNameTest");
		Assert.assertEquals(xFormEntity.getDatabaseName(), "xFormEntityDatabaseName");
		Assert.assertEquals(xFormEntity.getColumns().size(), 2);
		Assert.assertEquals(xFormEntity.getColumns().get(0).getName(), "xFormEntityColumnName");
		Assert.assertEquals(xFormEntity.getColumns().get(0).getPhyName(), "xFormEntityColumnPhyName");
		Assert.assertEquals(xFormEntity.getColumns().get(0).getType(), GColumnType.VARCHAR);
		Assert.assertEquals(xFormEntity.getColumns().get(0).getSize(), 32);
		Assert.assertEquals(xFormEntity.getColumns().get(0).getScale(), 5);
		Assert.assertEquals(xFormEntity.getColumns().get(0).getGenerateType(), GGenerateType.RANDOM_ID);
		Assert.assertEquals(xFormEntity.getColumns().get(0).isExclusiveKey(), true);
		Assert.assertEquals(xFormEntity.getColumns().get(1).getName(), "xFormEntityColumnName02");
		Assert.assertEquals(xFormEntity.getColumns().get(1).getPhyName(), "xFormEntityColumnPhyName02");
		Assert.assertEquals(xFormEntity.getColumns().get(1).getType(), GColumnType.NUMERIC);
		Assert.assertEquals(xFormEntity.getColumns().get(1).getSize(), 20);
		Assert.assertEquals(xFormEntity.getColumns().get(1).getScale(), 3);
		Assert.assertEquals(xFormEntity.getColumns().get(1).getGenerateType(), GGenerateType.RANDOM_ID);
		Assert.assertEquals(xFormEntity.getColumns().get(1).isExclusiveKey(), false);
		
		Assert.assertEquals(xFormEntity.getPrimaryKey().size(), 1);
		Assert.assertEquals(xFormEntity.getPrimaryKey().get(0).getName(), "primaryKeyColumnName");
		Assert.assertEquals(xFormEntity.getPrimaryKey().get(0).getPhyName(), "primaryKeyColumnPhyName");
		Assert.assertEquals(xFormEntity.getPrimaryKey().get(0).getType(), GColumnType.VARCHAR);
		Assert.assertEquals(xFormEntity.getPrimaryKey().get(0).getSize(), 32);
		Assert.assertEquals(xFormEntity.getPrimaryKey().get(0).getScale(), 10);
		Assert.assertEquals(xFormEntity.getPrimaryKey().get(0).getGenerateType(), GGenerateType.RANDOM_ID);
		Assert.assertEquals(xFormEntity.getPrimaryKey().get(0).isExclusiveKey(), false);
		Assert.assertEquals(xFormEntity.getPrimaryKey().get(0).getEntity(), xFormEntity);
		
		Assert.assertEquals(xFormEntity.getUniqueKeys().size(), 1);
		Assert.assertEquals(xFormEntity.getUniqueKeys().get("unionKeyName").size(), 2);
		Assert.assertEquals(xFormEntity.getUniqueKeys().get("unionKeyName").get(0).getName(), "unionKeyColumnName");
		Assert.assertEquals(xFormEntity.getUniqueKeys().get("unionKeyName").get(0).getPhyName(), "unionKeyColumnPhyName");
		Assert.assertEquals(xFormEntity.getUniqueKeys().get("unionKeyName").get(0).getSize(), 32);
		Assert.assertEquals(xFormEntity.getUniqueKeys().get("unionKeyName").get(0).getScale(), 10);
		Assert.assertEquals(xFormEntity.getUniqueKeys().get("unionKeyName").get(0).getType(), GColumnType.DATE);
		Assert.assertEquals(xFormEntity.getUniqueKeys().get("unionKeyName").get(0).getGenerateType(), GGenerateType.REGISTERED_DATE);
		Assert.assertEquals(xFormEntity.getUniqueKeys().get("unionKeyName").get(0).isExclusiveKey(), true);
		Assert.assertEquals(xFormEntity.getUniqueKeys().get("unionKeyName").get(0).getEntity(), xFormEntity);
		Assert.assertEquals(xFormEntity.getUniqueKeys().get("unionKeyName").get(1).getName(), "unionKeyColumnName02");
		Assert.assertEquals(xFormEntity.getUniqueKeys().get("unionKeyName").get(1).getPhyName(), "unionKeyColumnPhyName02");
		Assert.assertEquals(xFormEntity.getUniqueKeys().get("unionKeyName").get(1).getSize(), 20);
		Assert.assertEquals(xFormEntity.getUniqueKeys().get("unionKeyName").get(1).getScale(), 0);
		Assert.assertEquals(xFormEntity.getUniqueKeys().get("unionKeyName").get(1).getType(), GColumnType.LONG);
		Assert.assertEquals(xFormEntity.getUniqueKeys().get("unionKeyName").get(1).getGenerateType(), GGenerateType.RANDOM_ID);
		Assert.assertEquals(xFormEntity.getUniqueKeys().get("unionKeyName").get(1).isExclusiveKey(), false);
		Assert.assertEquals(xFormEntity.getUniqueKeys().get("unionKeyName").get(1).getEntity(), xFormEntity);
		
		Assert.assertEquals(xFormEntity.getForeignKeys().size(), 1);
		Assert.assertEquals(xFormEntity.getForeignKeys().get("foreignKeyName").getName(), "foreignKeyName");
		Assert.assertEquals(xFormEntity.getForeignKeys().get("foreignKeyName").getRefEntity(), "refEntity");
		Assert.assertEquals(xFormEntity.getForeignKeys().get("foreignKeyName").getEntity(), xFormEntity);
		Assert.assertEquals(xFormEntity.getForeignKeys().get("foreignKeyName").getColumns().size(), 4);
		Assert.assertEquals(xFormEntity.getForeignKeys().get("foreignKeyName").getColumns().get(0).getSrcColumn(), "srcColumn");
		Assert.assertEquals(xFormEntity.getForeignKeys().get("foreignKeyName").getColumns().get(0).getRefColumn(), "refColumn");
		Assert.assertEquals(xFormEntity.getForeignKeys().get("foreignKeyName").getColumns().get(0).getConstValue(), null);
		Assert.assertEquals(xFormEntity.getForeignKeys().get("foreignKeyName").getColumns().get(0).isNull(), false);
		Assert.assertEquals(xFormEntity.getForeignKeys().get("foreignKeyName").getColumns().get(0).isBindParameter(), false);
		Assert.assertEquals(xFormEntity.getForeignKeys().get("foreignKeyName").getColumns().get(1).getSrcColumn(), null);
		Assert.assertEquals(xFormEntity.getForeignKeys().get("foreignKeyName").getColumns().get(1).getRefColumn(), "constRefColumn");
		Assert.assertEquals(xFormEntity.getForeignKeys().get("foreignKeyName").getColumns().get(1).getConstValue(), "constValue");
		Assert.assertEquals(xFormEntity.getForeignKeys().get("foreignKeyName").getColumns().get(1).isNull(), false);
		Assert.assertEquals(xFormEntity.getForeignKeys().get("foreignKeyName").getColumns().get(1).isBindParameter(), false);
		Assert.assertEquals(xFormEntity.getForeignKeys().get("foreignKeyName").getColumns().get(2).getSrcColumn(), null);
		Assert.assertEquals(xFormEntity.getForeignKeys().get("foreignKeyName").getColumns().get(2).getRefColumn(), "nullRefColumn");
		Assert.assertEquals(xFormEntity.getForeignKeys().get("foreignKeyName").getColumns().get(2).getConstValue(), null);
		Assert.assertEquals(xFormEntity.getForeignKeys().get("foreignKeyName").getColumns().get(2).isNull(), true);
		Assert.assertEquals(xFormEntity.getForeignKeys().get("foreignKeyName").getColumns().get(2).isBindParameter(), false);
		Assert.assertEquals(xFormEntity.getForeignKeys().get("foreignKeyName").getColumns().get(3).getSrcColumn(), null);
		Assert.assertEquals(xFormEntity.getForeignKeys().get("foreignKeyName").getColumns().get(3).getRefColumn(), "bindParameterRefColumn");
		Assert.assertEquals(xFormEntity.getForeignKeys().get("foreignKeyName").getColumns().get(3).getConstValue(), null);
		Assert.assertEquals(xFormEntity.getForeignKeys().get("foreignKeyName").getColumns().get(3).isNull(), false);
		Assert.assertEquals(xFormEntity.getForeignKeys().get("foreignKeyName").getColumns().get(3).isBindParameter(), true);
		
		GEntity entity = xFormEntity.toEntity();
		Assert.assertEquals(entity.getName(), "xFormEntityNameTest");
		Assert.assertEquals(entity.getPhyName(), "xFormEntityPhysicalNameTest");
		Assert.assertEquals(entity.getDatabase().getName(), "xFormEntityDatabaseName");
		
		Assert.assertEquals(entity.getColumns().size(), 2);
		Assert.assertEquals(entity.getColumns().get(0).getName(), "xFormEntityColumnName");
		Assert.assertEquals(entity.getColumns().get(0).getPhyName(), "xFormEntityColumnPhyName");
		Assert.assertEquals(entity.getColumns().get(0).getType(), jp.co.kccs.greenearth.framework.jdbc.GColumnType.VARCHAR);
		Assert.assertEquals(entity.getColumns().get(0).getSize(), 32);
		Assert.assertEquals(entity.getColumns().get(0).getScale(), 5);
		Assert.assertEquals(entity.getColumns().get(0).getGenerateType(), GGenerateType.RANDOM_ID.getValue());
		Assert.assertEquals(entity.getColumns().get(0).isExclusiveKey(), true);
		Assert.assertEquals(entity.getColumns().get(1).getName(), "xFormEntityColumnName02");
		Assert.assertEquals(entity.getColumns().get(1).getPhyName(), "xFormEntityColumnPhyName02");
		Assert.assertEquals(entity.getColumns().get(1).getType(), jp.co.kccs.greenearth.framework.jdbc.GColumnType.NUMERIC);
		Assert.assertEquals(entity.getColumns().get(1).getSize(), 20);
		Assert.assertEquals(entity.getColumns().get(1).getScale(), 3);
		Assert.assertEquals(entity.getColumns().get(1).getGenerateType(), GGenerateType.RANDOM_ID.getValue());
		Assert.assertEquals(entity.getColumns().get(1).isExclusiveKey(), false);
		
		Assert.assertEquals(entity.getPrimaryKey().getReferenceColumns().size(), 1);
		Assert.assertEquals(entity.getPrimaryKey().getReferenceColumns().get(0).getName(), "primaryKeyColumnName");
		Assert.assertEquals(entity.getPrimaryKey().getReferenceColumns().get(0).getPhyName(), "primaryKeyColumnPhyName");
		Assert.assertEquals(entity.getPrimaryKey().getReferenceColumns().get(0).getType(), jp.co.kccs.greenearth.framework.jdbc.GColumnType.VARCHAR);
		Assert.assertEquals(entity.getPrimaryKey().getReferenceColumns().get(0).getSize(), 32);
		Assert.assertEquals(entity.getPrimaryKey().getReferenceColumns().get(0).getScale(), 10);
		Assert.assertEquals(entity.getPrimaryKey().getReferenceColumns().get(0).getGenerateType(), GGenerateType.RANDOM_ID.getValue());
		Assert.assertEquals(entity.getPrimaryKey().getReferenceColumns().get(0).isExclusiveKey(), false);
		
		Assert.assertEquals(entity.getUniqueKeys().size(), 1);
		Assert.assertEquals(entity.getUniqueKeys().get("unionKeyName").getReferenceColumns().size(), 2);
		Assert.assertEquals(entity.getUniqueKeys().get("unionKeyName").getReferenceColumns().get(0).getName(), "unionKeyColumnName");
		Assert.assertEquals(entity.getUniqueKeys().get("unionKeyName").getReferenceColumns().get(0).getPhyName(), "unionKeyColumnPhyName");
		Assert.assertEquals(entity.getUniqueKeys().get("unionKeyName").getReferenceColumns().get(0).getSize(), 32);
		Assert.assertEquals(entity.getUniqueKeys().get("unionKeyName").getReferenceColumns().get(0).getScale(), 10);
		Assert.assertEquals(entity.getUniqueKeys().get("unionKeyName").getReferenceColumns().get(0).getType(), jp.co.kccs.greenearth.framework.jdbc.GColumnType.DATE);
		Assert.assertEquals(entity.getUniqueKeys().get("unionKeyName").getReferenceColumns().get(0).getGenerateType(), GGenerateType.REGISTERED_DATE.getValue());
		Assert.assertEquals(entity.getUniqueKeys().get("unionKeyName").getReferenceColumns().get(0).isExclusiveKey(), true);
		Assert.assertEquals(entity.getUniqueKeys().get("unionKeyName").getReferenceColumns().get(1).getName(), "unionKeyColumnName02");
		Assert.assertEquals(entity.getUniqueKeys().get("unionKeyName").getReferenceColumns().get(1).getPhyName(), "unionKeyColumnPhyName02");
		Assert.assertEquals(entity.getUniqueKeys().get("unionKeyName").getReferenceColumns().get(1).getSize(), 20);
		Assert.assertEquals(entity.getUniqueKeys().get("unionKeyName").getReferenceColumns().get(1).getScale(), 0);
		Assert.assertEquals(entity.getUniqueKeys().get("unionKeyName").getReferenceColumns().get(1).getType(), jp.co.kccs.greenearth.framework.jdbc.GColumnType.LONG);
		Assert.assertEquals(entity.getUniqueKeys().get("unionKeyName").getReferenceColumns().get(1).getGenerateType(), GGenerateType.RANDOM_ID.getValue());
		Assert.assertEquals(entity.getUniqueKeys().get("unionKeyName").getReferenceColumns().get(1).isExclusiveKey(), false);
		
	}

	@Test
	public void testBuildPhyName(){
		GXFormEntityBuilder builder = new GXFormEntityBuilderImpl();
		builder.phyName("xFormEntityPhysicalNameTest");
		GXFormEntity xFormEntity = builder.build();

		Assert.assertEquals("xFormEntityPhysicalNameTest", xFormEntity.getPhyName());
	}
}
