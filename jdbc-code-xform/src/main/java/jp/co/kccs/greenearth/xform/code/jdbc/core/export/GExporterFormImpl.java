package jp.co.kccs.greenearth.xform.code.jdbc.core.export;

import jp.co.kccs.greenearth.commons.GFrameworkException;
import jp.co.kccs.greenearth.xform.code.jdbc.core.service.GXFormCodeResult;
import lombok.Getter;
import lombok.Setter;

import java.lang.reflect.Type;
import java.util.List;

@Getter
@Setter
public class GExporterFormImpl implements GExporterForm<List<GXFormCodeResult>> {
	private String mediaType;
	private List<GXFormCodeResult> data;
	@Override
	public Type getDataType() {
		try {
			return GExporterFormImpl.class.getDeclaredField("data").getGenericType();
		} catch (NoSuchFieldException e) {
			throw new GFrameworkException(e);
		}
	}
}
