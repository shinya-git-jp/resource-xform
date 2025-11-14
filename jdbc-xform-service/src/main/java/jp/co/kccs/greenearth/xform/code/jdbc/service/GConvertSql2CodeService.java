package jp.co.kccs.greenearth.xform.code.jdbc.service;

import jp.co.kccs.greenearth.xform.code.jdbc.GFunction;
import jp.co.kccs.greenearth.xform.code.jdbc.GXFormScriptMapper;
import jp.co.kccs.greenearth.xform.code.jdbc.core.service.GXFormCodeResult;
import jp.co.kccs.greenearth.xform.code.jdbc.core.service.GXFormCodeTransformService;
import jp.co.kccs.greenearth.xform.code.jdbc.core.service.GXFormScript;
import java.util.Map;
import java.util.Objects;

import static jp.co.kccs.greenearth.xform.code.jdbc.GUtils.convertObjectToString;

public class GConvertSql2CodeService {
	public GXFormCodeResult handle(Map<String, Object> parameter) {
		if (Objects.isNull(parameter) || parameter.isEmpty()) {
			return null;
		}
		GXFormCodeTransformService transformService = GXFormCodeTransformService.getInstance();
		GXFormScript script = mappingScript(parameter);
		GXFormCodeResult result = transformService.transform(script);
		return result;
	}
	private GXFormScript mappingScript(Map<String, Object> param) {
		GXFormScriptMapper mapper = new GXFormScriptMapper();
		return mapper.map(param);
	}
}
