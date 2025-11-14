package jp.co.kccs.greenearth.xform.code.jdbc;

import jp.co.kccs.greenearth.xform.code.jdbc.configuration.GCodeTransformSetting;
import jp.co.kccs.greenearth.xform.code.jdbc.configuration.GCodeTransformSettingImpl;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GLikeType;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GTrimType;
import jp.co.kccs.greenearth.xform.code.jdbc.core.service.GXFormScript;
import jp.co.kccs.greenearth.xform.code.jdbc.core.service.GXFormScriptColumn;
import jp.co.kccs.greenearth.xform.jdbc.common.*;
import jp.co.kccs.greenearth.xform.configuration.GTransformSetting;
import jp.co.kccs.greenearth.xform.configuration.GTransformSettingImpl;
import jp.co.kccs.greenearth.xform.configuration.GXFormSettingHolder;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.Assert.*;

public class GXFormScriptMapperTest {

	@Before
	public void setUp() {
		GXFormSettingHolder.setCommonSetting(GTransformSetting.class, new GTransformSettingImpl());
		GXFormSettingHolder.setCommonSetting(GCodeTransformSetting.class, new GCodeTransformSettingImpl());
	}
	@After
	public void clear() {
		GXFormSettingHolder.clearCommonSetting();
	}
	/**
	 * [1] 引数が空の場合、変換された{@link GXFormScript}のフィールドが空になること。<br>
	 * [2] 引数のフィールドが存在するの場合、変換された{@link GXFormScript}のフィールドが正しいであること。<br>
	 */
	@Test
	public void testConvert() {
		GXFormScriptMapper mapper = new GXFormScriptMapper();
		{
			Map<String, Object> script = new HashMap<>();
			GXFormScript result = mapper.map(script);
			assertNull(result.getScript());
			assertNull(result.getCrudType());
			assertNull(result.getDescription());
			assertTrue(result.getEntities().isEmpty());
			assertTrue(result.getWhereColumns().isEmpty());
			assertTrue(result.getSelectColumns().isEmpty());
		}
		{
			GXFormSettingHolder.getSetting(GCodeTransformSetting.class).setForceAliasColumn(true);
			Map<String, Object> script = getScript();
			GXFormScript result = mapper.map(script);
			GXFormEntity entity1 = result.getEntities().get("entityTest");

			List<GXFormEntityColumn> columns = entity1.getColumns();
			GXFormEntityColumn column1 = columns.get(0);
			GXFormEntityColumn column2 = columns.get(1);

			Map<String, List<GXFormEntityColumn>> uniqueKeys = entity1.getUniqueKeys();
			List<GXFormEntityColumn> uk1Cols = uniqueKeys.get("ukTest");
			List<GXFormEntityColumn> uk2Cols = uniqueKeys.get("ukTest2");

			Map<String, GXFormEntityForeignKey> foreignKeys = entity1.getForeignKeys();
			GXFormEntityForeignKey fk1 = foreignKeys.get("fkTest1");
			List<GXFormEntityForeignKeyColumn> fk1Col = fk1.getColumns();
			GXFormEntityForeignKey fk2 = foreignKeys.get("fkTest2");

			List<GXFormScriptColumn> selectColumns = result.getSelectColumns();
			List<GXFormScriptColumn> whereColumns = result.getWhereColumns();

			assertEquals("scriptTest", result.getScript());
			assertEquals(GCrudType.SELECT, result.getCrudType());
			assertEquals("test", result.getDescription());
			assertEquals(1, result.getEntities().size());
			assertEquals("entityTest", entity1.getName());
			assertEquals("dbTest", entity1.getDatabaseName());
			assertEquals("phyTest", entity1.getPhyName());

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

			assertEquals(1, result.getSelectColumns().size());
			assertEquals("colTest", selectColumns.get(0).getName());
			assertEquals("selectColumn1", selectColumns.get(0).getAlias());
			assertEquals(1, result.getWhereColumns().size());
			assertEquals("colTest", whereColumns.get(0).getName());
			assertEquals(GTrimType.RIGHT, whereColumns.get(0).getTrimColumn());
			assertEquals(GTrimType.LEFT, whereColumns.get(0).getTrimValue());
			assertEquals(GLikeType.LIKE_PART, whereColumns.get(0).getLikeType());
			assertTrue(whereColumns.get(0).isOptional());
			assertEquals("selectColumn1", whereColumns.get(0).getAlias());
		}
	}

	private Map<String, Object> getScript() {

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

		Map<String, Object> col = new HashMap<>();
		col.put("columnName", "colTest");
		col.put("dataType", GColumnType.VARCHAR.getName());
		col.put("phyName", "phyTest");
		col.put("exclusiveKey", false);
		col.put("generateType", null);
		col.put("scale", "0");
		col.put("size", "100");
		col.put("entity", entity);

		Map<String, Object> selectColumn1 = new HashMap<>();
		selectColumn1.put("column", col);
		selectColumn1.put("trimColumn", null);
		selectColumn1.put("trimValue", GTrimType.BOTH.name());
		selectColumn1.put("like", GLikeType.LIKE_PART.name());
		selectColumn1.put("optional", false);
		selectColumn1.put("alias", "selectColumn1");

		Map<String, Object> whereColumn1 = new HashMap<>();
		whereColumn1.put("column", col);
		whereColumn1.put("trimColumn", GTrimType.RIGHT.name());
		whereColumn1.put("trimValue", GTrimType.LEFT.name());
		whereColumn1.put("like", GLikeType.LIKE_PART.name());
		whereColumn1.put("optional", true);
		whereColumn1.put("alias", "selectColumn1");

		Map<String, Object> script = new HashMap<>();
		script.put("script", "scriptTest");
		script.put("crudType", GCrudType.SELECT.name());
		script.put("description", "test");
		script.put("entities", List.of(entity));
		script.put("selectColumns", List.of(selectColumn1));
		script.put("whereColumns", List.of(whereColumn1));

		return script;
	}
}
