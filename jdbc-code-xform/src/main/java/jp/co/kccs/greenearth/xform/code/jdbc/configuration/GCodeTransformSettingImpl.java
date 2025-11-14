package jp.co.kccs.greenearth.xform.code.jdbc.configuration;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class GCodeTransformSettingImpl implements GCodeTransformSetting {
	private boolean useForeignKey;
	private boolean forceAliasColumn;
	private boolean entityQuery = true;
	private boolean useExpMap;
}
