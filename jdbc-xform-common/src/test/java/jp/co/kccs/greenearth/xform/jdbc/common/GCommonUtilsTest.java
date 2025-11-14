//package jp.co.kccs.greenearth.xform.jdbc.common;
//
//import jp.co.kccs.greenearth.commons.GFrameworkProperties;
//import jp.co.kccs.greenearth.commons.GFrameworkUtils;
//import jp.co.kccs.greenearth.commons.di.GDIContainer;
//import jp.co.kccs.greenearth.framework.jdbc.GDatabaseImpl;
//import jp.co.kccs.greenearth.xform.jdbc.configuration.*;
//import org.apache.commons.dbcp2.BasicDataSource;
//import org.junit.After;
//import org.junit.Before;
//import org.junit.Test;
//
//import java.nio.charset.StandardCharsets;
//
//import static org.junit.Assert.assertEquals;
//import static org.junit.Assert.assertFalse;
//import static org.junit.Assert.assertTrue;
//
//public class GCommonUtilsTest {
//
//	@Before
//	public void setup() {
//		GFrameworkUtils.setProperty("geframe.dao.ExclusiveKey", "testExclusiveKey");
//		GFrameworkUtils.setProperty("geframe.dao.InsertedDateKey", "testInsertedDateKey");
//		GFrameworkUtils.setProperty("geframe.dao.UpdatedDateKey", "testUpdatedDateKey");
//	}
//
//	@After
//	public void teardown() {
//		GFrameworkProperties.refleshProperty();
//	}
//
//	@Test
//	public void testSetDbSettings() {
//
//		GDbCommonSetting commonSetting = new GDbCommonSettingImpl();
//		commonSetting.setUrl("jdbc:dbtype://IP:PORT/dbscheme?useUnicode=true");
//		commonSetting.setDbType(GJdbcDbType.mysql);
//		commonSetting.setSchema("dbscheme");
//		commonSetting.setUsername("dbusername");
//		commonSetting.setPassword("dbpassword");
//
//		GCommonUtils.setDbSettings(commonSetting);
//
//		GDIContainer diContainer = GFrameworkUtils.getDIContainer();
//		GDatabaseImpl database = (GDatabaseImpl) diContainer.getComponent("MainDataSource");
//		BasicDataSource basicDataSource = (BasicDataSource) diContainer.getComponent("org.apache.commons.dbcp2.BasicDataSource");
//		assertEquals("dbscheme", database.getSchema());
//		assertEquals("mysql8_0", database.getDbType());
//
//		assertEquals("jdbc:dbtype://IP:PORT/dbscheme?useUnicode=true", basicDataSource.getUrl());
//		assertEquals("dbusername", basicDataSource.getUsername());
//		assertEquals("dbpassword", basicDataSource.getPassword());
//		assertEquals("com.mysql.cj.jdbc.Driver", basicDataSource.getDriverClassName());
//	}
//
//	@Test
//	public void testIsExclusion() {
//		assertFalse(GCommonUtils.isExclusion(""));
//		assertFalse(GCommonUtils.isExclusion("notExclusiveKey"));
//		assertTrue(GCommonUtils.isExclusion("testExclusiveKey"));
//	}
//
//	@Test
//	public void testGetGenerateType() {
//		assertEquals(null, GCommonUtils.getGenerateType(""));
//		assertEquals(null, GCommonUtils.getGenerateType("testGenerateTypeKey"));
//		assertEquals(GGenerateType.REGISTERED_DATE, GCommonUtils.getGenerateType("testInsertedDateKey"));
//		assertEquals(GGenerateType.UPDATED_DATE, GCommonUtils.getGenerateType("testUpdatedDateKey"));
//	}
//	@Test
//	public void testSetEncoding() {
//		{
//			assertEquals("UTF-8", GFrameworkProperties.getProperty(GCommonProperties.CONDITION_ENCODING.getPropertyKey()));
//			assertEquals("UTF-8", GFrameworkProperties.getProperty(GCommonProperties.TRANSFORM_ENCODING.getPropertyKey()));
//		}
//		{
//			GTransformSettingImpl transformSetting = new GTransformSettingImpl();
//			transformSetting.setEncoding("outputEncoding");
//			GCommonSetting commonSetting = new GCommonSettingImpl();
//			commonSetting.setInputEncoding("inputCoding");
//			commonSetting.setTransform(transformSetting);
//			GXFormSettingHolder.setSetting(commonSetting);
//			assertEquals("inputCoding", GFrameworkProperties.getProperty(GCommonProperties.CONDITION_ENCODING.getPropertyKey()));
//			assertEquals("outputEncoding", GFrameworkProperties.getProperty(GCommonProperties.TRANSFORM_ENCODING.getPropertyKey()));
//		}
//	}
//
//	@Test
//	public void testGetLocale() {
//
//		assertEquals("en", GCommonUtils.getLocale().toString());
//		GFrameworkProperties.setProperty("gef.xform.locale", "locale");
//		assertEquals("locale", GCommonUtils.getLocale().toString());
//	}
//
//	@Test
//	public void testGetInputEncoding() {
//		assertEquals("UTF-8", GCommonUtils.getInputEncoding());
//		GFrameworkProperties.setProperty("gef.xform.input.encoding", "inputEncoding");
//		assertEquals("inputEncoding", GCommonUtils.getInputEncoding());
//	}
//
//	@Test
//	public void testGetOutputEncoding() {
//		assertEquals("UTF-8", GCommonUtils.getOutputEncoding());
//		GFrameworkProperties.setProperty("gef.xform.output.encoding", "outputEncoding");
//		assertEquals("outputEncoding", GCommonUtils.getOutputEncoding());
//	}
//
//	@Test
//	public void testGetStringByteWithEncoding() {
//		String target = "junitTestGetStringByteWithEncoding";
//		byte[] bytes = target.getBytes(StandardCharsets.UTF_8);
//		byte[] actualBytes = GCommonUtils.getStringByteWithEncoding(target, StandardCharsets.UTF_8.toString());
//		assertEquals(bytes.length, actualBytes.length);
//		for (int i=0; i< bytes.length; i++) {
//			assertEquals(bytes[i], actualBytes[i]);
//		}
//	}
//
//	@Test
//	public void testGetStringByteWithEncodingWithoutEncoding() {
//		String target = "testGetStringByteWithEncodingNoEncoding";
//		byte[] bytes = target.getBytes();
//		byte[] actualBytes = GCommonUtils.getStringByteWithEncoding(target, null);
//		assertEquals(bytes.length, actualBytes.length);
//		for (int i=0; i< bytes.length; i++) {
//			assertEquals(bytes[i], actualBytes[i]);
//		}
//	}
//
//	@Test(expected = RuntimeException.class)
//	public void testGetStringByteWithEncodingWithException() {
//		String target = "testGetStringByteWithEncodingNoEncoding";
//		GCommonUtils.getStringByteWithEncoding(target, "UnsupportedEncoding");
//	}
//}
