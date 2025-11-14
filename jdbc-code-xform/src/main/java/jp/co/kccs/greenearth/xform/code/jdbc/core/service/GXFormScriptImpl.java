package jp.co.kccs.greenearth.xform.code.jdbc.core.service;

import jp.co.kccs.greenearth.xform.code.jdbc.core.GCompoundApi;
import jp.co.kccs.greenearth.xform.jdbc.common.GCrudType;
import jp.co.kccs.greenearth.xform.jdbc.common.GXFormEntity;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;
import java.util.Set;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class GXFormScriptImpl implements GXFormScript {
	private String script;
	private GCrudType crudType;
	private String description;
	private List<GXFormScriptColumn> whereColumns;
	private List<GXFormScriptColumn> selectColumns;
	private GXFormScriptColumn exclusiveColumn;
	private Set<GCompoundApi> apiTypes;
	private Map<String, GXFormEntity> entities;
}
