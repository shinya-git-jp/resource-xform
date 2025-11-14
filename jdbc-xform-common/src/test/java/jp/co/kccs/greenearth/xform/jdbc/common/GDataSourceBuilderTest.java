package jp.co.kccs.greenearth.xform.jdbc.common;

import jp.co.kccs.greenearth.commons.GFrameworkUtils;
import jp.co.kccs.greenearth.framework.jdbc.GDatabaseImpl;
import jp.co.kccs.greenearth.xform.common.GDataSourceBuilder;
import jp.co.kccs.greenearth.xform.common.GJdbcDbType;
import jp.co.kccs.greenearth.xform.configuration.GDbCommonSettingImpl;
import org.apache.commons.dbcp2.BasicDataSource;
import org.junit.Assert;
import org.junit.Test;

import javax.naming.InitialContext;
import java.util.HashMap;

import static org.junit.Assert.assertEquals;

public class GDataSourceBuilderTest {
	
	@Test
	public void jndiTest() throws Exception {
		HashMap<String, Object> map = new HashMap<String, Object>();
		map.put("java:value", "valueA");
		GDataSourceBuilder builder = new GDataSourceBuilder(map);
		builder.afterPropertiesSet();

		// [1]java:valueでvalueAの取得ができることを確認
		InitialContext initialContext = new InitialContext();
		String actual = (String) initialContext.lookup("java:value");
		assertEquals("valueA", actual);

		map.put("java:value", "valueB");
		builder = new GDataSourceBuilder(map);
		builder.afterPropertiesSet();

		// [2-1]java:valueでvalueBの取得ができることを確認
		actual = (String) initialContext.lookup("java:value");
		assertEquals("valueB", actual);

		// [2-2]java:valueでvalueBの取得ができることを確認
		actual = (String) new InitialContext().lookup("java:value");
		assertEquals("valueB", actual);
	}

	@Test
	public void testBuild() {
		GDbCommonSettingImpl dbCommonSetting = new GDbCommonSettingImpl();
		dbCommonSetting.setDbType(GJdbcDbType.mysql);
		dbCommonSetting.setUrl("urlValue");
		dbCommonSetting.setSchema("schemaValue");
		dbCommonSetting.setUsername("userNameValue");
		dbCommonSetting.setPassword("passwordValue");

		GDataSourceBuilder.generateDB(dbCommonSetting);

		BasicDataSource basicDataSource = GFrameworkUtils.getComponent("org.apache.commons.dbcp2.BasicDataSource");
		Assert.assertEquals("urlValue", basicDataSource.getUrl());
		Assert.assertEquals("userNameValue", basicDataSource.getUsername());
		Assert.assertEquals("passwordValue", basicDataSource.getPassword());

		GDatabaseImpl database = GFrameworkUtils.getComponent("MainDataSource");
		Assert.assertEquals("schemaValue", database.getSchema());
		Assert.assertEquals(GJdbcDbType.mysql.getValue(), database.getDbType());

	}
}
