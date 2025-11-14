package jp.co.kccs.greenearth.xform.code.jdbc;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.ws.rs.core.Response;
import jp.co.kccs.greenearth.framework.data.GValidateException;
import jp.co.kccs.greenearth.xform.configuration.GTransformSetting;
import jp.co.kccs.greenearth.xform.configuration.GTransformSettingImpl;
import jp.co.kccs.greenearth.xform.configuration.GXFormSettingHolder;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.Assert.*;

public class GFunctionEndpointTest {

	@Before
	public void setUp() {
		GTransformSetting transformSetting = new GTransformSettingImpl();
		GXFormSettingHolder.setCommonSetting(GTransformSetting.class, transformSetting);
	}
	@After
	public void clear() {
		GXFormSettingHolder.clearCommonSetting();
	}
	/**
	 * [1] 変換が正常の場合、ステータスコードが200になること。<br>
	 * [2] 変換が失敗の場合、ステータスコードが500になること。<br>
	 */
	@Test
	public void test() throws Exception {
		ObjectMapper objectMapper = new ObjectMapper();
		{
			String test = "{\n" +
					"    \"value\": {\n" +
					"        \"script\": \"select * from test;\",\n" +
					"        \"crudType\": \"SELECT\",\n" +
					"        \"description\": \"test\",\n" +
					"        \"entities\": [],\n" +
					"        \"whereColumns\": [],\n" +
					"        \"selectColumns\": []\n" +
					"    },\n" +
					"    \"setting\": {\n" +
					"         \"generalTransform\": {\n" +
					"          \"encoding\": \"UTF-8\"\n" +
					"         },\n" +
					"         \"jdbcTransform\": {\n" +
					"         \"forceAliasColumn\": false,\n" +
					"         \"useForeignKey\": false,\n" +
					"         \"useExpMap\": false,\n" +
					"         \"entityQuery\": true\n" +
					"         }\n" +
					"    }\n" +
					"}";
			GFunctionRequest request = objectMapper.readValue(test, GFunctionRequest.class);

			GFunctionEndpoint functionEndpoint = new GFunctionEndpoint();
			Response response = functionEndpoint.transformCode(request);
			assertEquals(200, response.getStatus());
			assertEquals("{\"success\":true,\"error\":null,\"data\":{\"description\":\"test\",\"sqlScript\":\"select\\r\\n    *\\r\\nfrom\\r\\n    test;\",\"apiCodes\":{\"FIND_LIST\":\"List<GRecord> result = select(\\\"test\\\", \\\"test\\\")\\r\\n.fields(colsAll())\\r\\n.findList();\",\"FIND_RECORD\":\"GRecord result = select(\\\"test\\\", \\\"test\\\")\\r\\n.fields(colsAll())\\r\\n.findRecord();\",\"FIND_RECORD_SET\":\"GRecordSet result = select(\\\"test\\\", \\\"test\\\")\\r\\n.fields(colsAll())\\r\\n.findRecordSet();\"},\"type\":\"SELECT\"}}",
					response.getEntity());
		}
		{
			try {
				GFunctionEndpoint functionEndpoint = new GFunctionEndpoint();
				GFunctionRequest codeRequest = new GFunctionRequest();
				codeRequest.setValue(Map.of());
				functionEndpoint.transformCode(codeRequest);
				fail();
			} catch (Exception exception) {
				assertTrue(exception instanceof GValidateException);
				assertEquals("Setting is required.", exception.getMessage());
			}
		}
		{
			try {
				GFunctionEndpoint functionEndpoint = new GFunctionEndpoint();
				GFunctionRequest codeRequest = new GFunctionRequest();
				codeRequest.setSetting(new HashMap<>());
				functionEndpoint.transformCode(codeRequest);
			} catch (Exception exception) {
				assertTrue(exception instanceof GValidateException);
				assertEquals("Value is required.", exception.getMessage());
			}
		}

		{
			String test = "{\n" +
					"  \"value\": {\n" +
					"    \"entity\": {\n" +
					"      \"id\": \"1f335f66-e186-443d-83a6-d1ea0f6430dd\",\n" +
					"      \"savedName\": \"entity3\",\n" +
					"      \"name\": \"entity3\",\n" +
					"      \"phyName\": \"entity3\",\n" +
					"      \"databaseName\": \"DB\",\n" +
					"      \"columns\": [\n" +
					"        {\n" +
					"          \"id\": 0,\n" +
					"          \"columnName\": \"id\",\n" +
					"          \"phyName\": \"id\",\n" +
					"          \"dataType\": \"VARCHAR\",\n" +
					"          \"size\": \"32\",\n" +
					"          \"scale\": \"0\",\n" +
					"          \"exclusiveKey\": true,\n" +
					"          \"generateType\": \"RANDOM_ID\",\n" +
					"          \"isPrimaryKey\": true\n" +
					"        }\n" +
					"      ],\n" +
					"      \"uniqueKeys\": [],\n" +
					"      \"foreignKeys\": [],\n" +
					"      \"savedTime\": \"2025/4/8 10:34:11\"\n" +
					"    }\n" +
					"  },\n" +
					"    \"setting\": {\n" +
					"         \"generalTransform\": {\n" +
					"          \"encoding\": \"UTF-8\"\n" +
					"         }\n" +
					"    }\n" +
					"}";
			GFunctionRequest request = objectMapper.readValue(test, GFunctionRequest.class);
			GFunctionEndpoint functionEndpoint = new GFunctionEndpoint();
			Response response = functionEndpoint.transformEntity(request);
			assertEquals(200, response.getStatus());
			ApiResponse<String> apiResponse = (ApiResponse<String>) response.getEntity();
			assertEquals("PD94bWwgdmVyc2lvbj0iMS4wIiBlbmNvZGluZz0iVVRGLTgiIHN0YW5kYWxvbmU9InllcyI/Pg0KPEVudGl0eSBkYXRhYmFzZT0iREIiIHBoeU5hbWU9ImVudGl0eTMiPg0KICA8Q29sdW1ucz4NCiAgICA8Q29sdW1uIG5hbWU9ImlkIiBwaHlOYW1lPSJpZCIgdHlwZT0iVmFyY2hhciIgc2l6ZT0iMzIiIGdlbmVyYXRlPSJSYW5kb21JRCIgZXhjbHVzaXZlS2V5PSJ0cnVlIi8+DQogIDwvQ29sdW1ucz4NCjwvRW50aXR5Pg0K",
					apiResponse.getData());
		}
		{
			try {
				GFunctionEndpoint functionEndpoint = new GFunctionEndpoint();
				GFunctionRequest codeRequest = new GFunctionRequest();
				codeRequest.setValue(Map.of());
				functionEndpoint.transformEntity(codeRequest);
				fail();
			} catch (Exception exception) {
				assertTrue(exception instanceof GValidateException);
				assertEquals("Setting is required.", exception.getMessage());
			}
		}
		{
			try {
				GFunctionEndpoint functionEndpoint = new GFunctionEndpoint();
				GFunctionRequest codeRequest = new GFunctionRequest();
				codeRequest.setSetting(new HashMap<>());
				functionEndpoint.transformEntity(codeRequest);
			} catch (Exception exception) {
				assertTrue(exception instanceof GValidateException);
				assertEquals("Value is required.", exception.getMessage());
			}
		}
	}
}
