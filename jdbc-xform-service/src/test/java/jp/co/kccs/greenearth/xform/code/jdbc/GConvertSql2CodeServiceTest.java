package jp.co.kccs.greenearth.xform.code.jdbc;

import jp.co.kccs.greenearth.xform.code.jdbc.configuration.GCodeTransformSetting;
import jp.co.kccs.greenearth.xform.code.jdbc.configuration.GCodeTransformSettingImpl;
import jp.co.kccs.greenearth.xform.code.jdbc.core.service.GXFormCodeResult;
import jp.co.kccs.greenearth.xform.code.jdbc.service.GConvertSql2CodeService;
import jp.co.kccs.greenearth.xform.jdbc.common.GCrudType;
import jp.co.kccs.greenearth.xform.configuration.GTransformSetting;
import jp.co.kccs.greenearth.xform.configuration.GTransformSettingImpl;
import jp.co.kccs.greenearth.xform.configuration.GXFormSettingHolder;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.Assert.*;

public class GConvertSql2CodeServiceTest {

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
	 * [1] 引数がnullの場合、変換された結果がnullになること。<br>
	 * [2] 引数が空の場合、変換された結果がnullになること。<br>
	 * [3] 引数があるの場合、変換された結果が正しいであること。<br>
	 */
	@Test
	public void test() {
		{
			GConvertSql2CodeService function = new GConvertSql2CodeService();
			GXFormCodeResult result = function.handle(null);
			assertNull(result);
		}
		{
			GConvertSql2CodeService function = new GConvertSql2CodeService();
			GXFormCodeResult result = function.handle(new HashMap<>());
			assertNull(result);
		}
		{
			GConvertSql2CodeService function = new GConvertSql2CodeService();
			GXFormCodeResult result = function.handle(getScript());
			assertNotNull(result);
		}
	}


	private Map<String, Object> getScript() {
		Map<String, Object> script = new HashMap<>();
		script.put("script", "select * from test;");
		script.put("crudType", GCrudType.SELECT.name());
		script.put("description", "test");
		return script;
	}
}
