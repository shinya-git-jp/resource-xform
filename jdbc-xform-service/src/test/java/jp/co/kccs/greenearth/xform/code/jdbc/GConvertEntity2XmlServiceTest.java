package jp.co.kccs.greenearth.xform.code.jdbc;

import jp.co.kccs.greenearth.xform.code.jdbc.service.GConvertEntity2XmlService;
import jp.co.kccs.greenearth.xform.jdbc.common.GColumnType;
import jp.co.kccs.greenearth.xform.jdbc.common.GGenerateType;
import org.junit.Test;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;

public class GConvertEntity2XmlServiceTest {

	/**
	 * [1] 引数がnullの場合、変換された結果がnullになること。<br>
	 * [2] 引数が空の場合、変換された結果がnullになること。<br>
	 * [3] 引数があるの場合、変換された結果が正しいであること。<br>
	 */
	@Test
	public void testHandle() {
		GConvertEntity2XmlService function = new GConvertEntity2XmlService();
		{
			String result = function.handle(null);
			assertNull(result);
		}
		{
			String result = function.handle(new HashMap<>());
			assertNull(result);
		}
		{
			String result = function.handle(getEntity());
			assertNotNull(result);
		}
	}


	private Map<String, Object> getEntity() {

		Map<String, Object> column1 = new HashMap<>();
		column1.put("name", "colTest");
		column1.put("dataType", GColumnType.INTEGER.getName());
		column1.put("phyName", "phyTest");
		column1.put("exclusiveKey", true);
		column1.put("generateType", GGenerateType.RANDOM_ID.name());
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

		Map<String, Object> valueMap = new HashMap<>();
		valueMap.put("entity", entity);
		return valueMap;
	}
}
