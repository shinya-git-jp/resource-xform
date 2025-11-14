package jp.co.kccs.greenearth.xform.code.jdbc;

import jp.co.kccs.greenearth.xform.jdbc.common.*;
import org.junit.Test;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.Assert.*;

public class GXFormEntityMapperTest {


	/**
	 * [1] 引数が空の場合、変換された{@link GXFormEntity}のフィールドが空になること。<br>
	 * [2] 引数のフィールドが存在するの場合、変換された{@link GXFormEntity}のフィールドが正しいであること。<br>
	 */
	@Test
	public void testMap() {
		GXFormEntityMapper mapper = new GXFormEntityMapper();
		{
			Map<String, Object> parameter = new HashMap<>();
			GXFormEntity entity = mapper.convertFromDBEntity(parameter);
			assertNull(entity);
		}
		{
			GXFormEntity entity = mapper.convertFromDBEntity(getEntity());
			GXFormEntityColumn column1 = entity.getColumns().get(0);
			GXFormEntityColumn column2 = entity.getColumns().get(1);
			List<GXFormEntityColumn> uk1Cols = entity.getUniqueKeys().get("ukTest");
			List<GXFormEntityColumn> uk2Cols = entity.getUniqueKeys().get("ukTest2");
			GXFormEntityForeignKey fk1 = entity.getForeignKeys().get("fkTest1");
			GXFormEntityForeignKey fk2 = entity.getForeignKeys().get("fkTest2");
			List<GXFormEntityForeignKeyColumn> fk1Col = fk1.getColumns();

			assertEquals("entityTest", entity.getName());
			assertEquals("dbTest", entity.getDatabaseName());
			assertEquals("phyTest", entity.getPhyName());

			assertEquals("colTest", column1.getName());
			assertEquals(GColumnType.INTEGER, column1.getType());
			assertEquals("phyTest", column1.getPhyName());
			assertTrue(column1.isExclusiveKey());
			assertEquals(GGenerateType.RANDOM_ID, column1.getGenerateType());
			assertEquals(0, column1.getScale());
			assertEquals(100, column1.getSize());

			assertEquals("colTest2", column2.getName());
			assertEquals(GColumnType.VARCHAR, column2.getType());
			assertEquals("phyTest2", column2.getPhyName());
			assertTrue(column2.isExclusiveKey());
			assertNull(column2.getGenerateType());
			assertEquals(0, column2.getScale());
			assertEquals(255, column2.getSize());

			assertEquals(2, uk1Cols.size());
			assertEquals("colTest", uk1Cols.get(0).getName());
			assertEquals("colTest2", uk1Cols.get(1).getName());
			assertTrue(uk2Cols.isEmpty());
			assertEquals("fkTest1", fk1.getName());
			assertEquals("refEntity", fk1.getRefEntity());
			assertEquals(2, fk1.getColumns().size());
			assertEquals("srcCol", fk1Col.get(0).getSrcColumn());
			assertEquals("refCol", fk1Col.get(0).getRefColumn());
			assertNull(fk1Col.get(0).getConstValue());
			assertEquals("srcCol", fk1Col.get(1).getSrcColumn());
			assertNull(fk1Col.get(1).getRefColumn());
			assertEquals("test", fk1Col.get(1).getConstValue());
			assertEquals("fkTest2", fk2.getName());
			assertEquals("refEntity2", fk2.getRefEntity());
			assertTrue(fk2.getColumns().isEmpty());
		}
	}

	private Map<String, Object> getEntity() {

		Map<String, Object> column1 = new HashMap<>();
		column1.put("name", "colTest");
		column1.put("dataType", GColumnType.INTEGER.getName());
		column1.put("phyName", "phyTest");
		column1.put("exclusiveKey", true);
		column1.put("generateType", GGenerateType.RANDOM_ID.getValue());
		column1.put("scale", "0");
		column1.put("size", "100");
		Map<String, Object> column2 = new HashMap<>();
		column2.put("name", "colTest2");
		column2.put("dataType", GColumnType.VARCHAR.getName());
		column2.put("phyName", "phyTest2");
		column2.put("exclusiveKey", true);
		column2.put("generateType", null);
		column2.put("scale", "0");
		column2.put("size", "255");

		Map<String, Object> uniqueKey1 = new HashMap<>();
		uniqueKey1.put("name", "ukTest");
		uniqueKey1.put("columns", List.of(column1, column2));

		Map<String, Object> uniqueKey2 = new HashMap<>();
		uniqueKey2.put("name", "ukTest2");
		uniqueKey2.put("columns", null);

		Map<String, Object> foreignKey1Column = new HashMap<>();
		foreignKey1Column.put("srcColumn", "srcCol");
		foreignKey1Column.put("refColumn", "refCol");
		foreignKey1Column.put("fixedValue", null);

		Map<String, Object> foreignKey2Column = new HashMap<>();
		foreignKey2Column.put("srcColumn", "srcCol");
		foreignKey2Column.put("refColumn", null);
		foreignKey2Column.put("fixedValue", "test");

		Map<String, Object> foreignKey1 = new HashMap<>();
		foreignKey1.put("name", "fkTest1");
		foreignKey1.put("entity", "refEntity");
		foreignKey1.put("columns", List.of(foreignKey1Column, foreignKey2Column));

		Map<String, Object> foreignKey2 = new HashMap<>();
		foreignKey2.put("name", "fkTest2");
		foreignKey2.put("entity", "refEntity2");
		foreignKey2.put("columns", null);

		Map<String, Object> entity = new HashMap<>();
		entity.put("name", "entityTest");
		entity.put("databaseName", "dbTest");
		entity.put("phyName", "phyTest");
		entity.put("columns", List.of(column1, column2));
		entity.put("primaryKey", List.of(column1, column2));
		entity.put("uniqueKeys", List.of(uniqueKey1, uniqueKey2));
		entity.put("foreignKeys", List.of(foreignKey1, foreignKey2));

		return Map.of("entity", entity);
	}
}
