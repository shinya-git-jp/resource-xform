package jp.co.kccs.greenearth.xform.code.jdbc;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Map;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class GFunctionRequest {
	private Map<String, Object> setting;
	private Map<String, Object> value;
}
