package jp.co.kccs.greenearth.xform.code.jdbc.service;

import jp.co.kccs.greenearth.xform.code.jdbc.GFunction;
import jp.co.kccs.greenearth.xform.code.jdbc.GXFormEntityMapper;
import jp.co.kccs.greenearth.xform.entity.jdbc.core.service.GEntityFileDescriptor;
import jp.co.kccs.greenearth.xform.entity.jdbc.core.service.GEntityFileTransformService;
import jp.co.kccs.greenearth.xform.jdbc.common.GXFormEntity;

import java.util.Base64;
import java.util.Map;
import java.util.Objects;

public class GConvertEntity2XmlService implements GFunction<Map<String, Object>> {
	@Override
	public String handle(Map<String, Object> input) {
		if (Objects.isNull(input) || input.isEmpty()) {
			return null;
		}
		GXFormEntity gxFormEntity = (new GXFormEntityMapper()).convertFromDBEntity(input);
		GEntityFileDescriptor descriptor = GEntityFileTransformService.getInstance().transform(gxFormEntity);
		return encodeResult(descriptor);
	}
	private String encodeResult(GEntityFileDescriptor descriptor) {
		if (Objects.isNull(descriptor)) {
			return null;
		}
		return Base64.getEncoder().encodeToString(descriptor.getResult());
	}
}
