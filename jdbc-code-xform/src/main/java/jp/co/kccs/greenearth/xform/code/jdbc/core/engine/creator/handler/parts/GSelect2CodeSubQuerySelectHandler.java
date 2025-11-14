package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts;

import jp.co.kccs.greenearth.xform.code.jdbc.core.GApiType;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GCompoundApi;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
public class GSelect2CodeSubQuerySelectHandler extends GSelect2CodeSelectHandler {
	private String paramName = "subQuery";
	@Override
	protected String createSelectReturnType(GCompoundApi apiType) {
		return  String.format("GEntitySelect %s = ", paramName);
	}
}
