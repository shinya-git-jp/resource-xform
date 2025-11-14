package jp.co.kccs.greenearth.xform.code.jdbc.converter;

import jp.co.kccs.greenearth.xform.code.jdbc.configuration.GCodeTransformSetting;
import jp.co.kccs.greenearth.xform.configuration.GTransformSetting;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CodeSetting {
	private GTransformSetting transformSetting;
	private GCodeTransformSetting codeTransformSetting;
}
