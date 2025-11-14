package jp.co.kccs.greenearth.xform.code.jdbc;

import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jp.co.kccs.greenearth.framework.data.GValidateException;
import jp.co.kccs.greenearth.xform.code.jdbc.configuration.GCodeTransformSetting;
import jp.co.kccs.greenearth.xform.code.jdbc.converter.CodeSetting;
import jp.co.kccs.greenearth.xform.code.jdbc.converter.CodeSettingRequestConverter;
import jp.co.kccs.greenearth.xform.code.jdbc.core.service.GXFormCodeResult;
import jp.co.kccs.greenearth.xform.code.jdbc.service.GConvertEntity2XmlService;
import jp.co.kccs.greenearth.xform.code.jdbc.service.GConvertSql2CodeService;
import jp.co.kccs.greenearth.xform.configuration.GTransformSetting;
import jp.co.kccs.greenearth.xform.configuration.GXFormSettingHolder;

import java.util.Objects;

@Path("/")
public class GFunctionEndpoint {
	private GConvertSql2CodeService convertSql2CodeFunction;
	private GConvertEntity2XmlService convertEntity2XmlFunction;
	public GFunctionEndpoint() {
		convertSql2CodeFunction = new GConvertSql2CodeService();
		convertEntity2XmlFunction = new GConvertEntity2XmlService();
	}
	@Path("codes/transformations/sql2code")
	@POST
	@Produces(MediaType.APPLICATION_JSON)
	public Response transformCode(GFunctionRequest request) throws GValidateException {
		validateRequest(request);
		CodeSetting codeSetting = (new CodeSettingRequestConverter()).convert(request.getSetting());
		GXFormSettingHolder.setCommonSetting(GTransformSetting.class, codeSetting.getTransformSetting());
		GXFormSettingHolder.setCommonSetting(GCodeTransformSetting.class, codeSetting.getCodeTransformSetting());
		GXFormCodeResult result = convertSql2CodeFunction.handle(request.getValue());
		return Response.ok(GUtils.convertObjectToString(new ApiResponse<>(result))).build();
	}

	@Path("entities/transformations/entity2xml")
	@POST
	public Response transformEntity(GFunctionRequest request) throws GValidateException {
		validateRequest(request);
		CodeSetting codeSetting = (new CodeSettingRequestConverter()).convert(request.getSetting());
		GXFormSettingHolder.setCommonSetting(GTransformSetting.class, codeSetting.getTransformSetting());
		String result = convertEntity2XmlFunction.handle(request.getValue());
		return Response.ok(new ApiResponse<>(result)).build();
	}

	private void validateRequest(GFunctionRequest request) throws GValidateException {
		if (Objects.isNull(request.getSetting())) {
			throw new GValidateException("Setting is required.");
		}
		if (Objects.isNull(request.getValue())) {
			throw new GValidateException("Value is required.");
		}
	}
}
