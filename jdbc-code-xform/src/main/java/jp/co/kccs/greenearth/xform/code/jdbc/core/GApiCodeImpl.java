package jp.co.kccs.greenearth.xform.code.jdbc.core;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class GApiCodeImpl implements GApiCode {
	private String apiCode;
	private GCompoundApi apiType;
}
