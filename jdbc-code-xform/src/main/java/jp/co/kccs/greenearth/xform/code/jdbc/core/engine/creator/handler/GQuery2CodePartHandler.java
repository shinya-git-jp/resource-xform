package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler;

import jp.co.kccs.greenearth.framework.jdbc.GQuery;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GApiCode;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GSqlStatement;

public interface GQuery2CodePartHandler <Q extends GQuery<?>, S> {
	GApiCode handle(Q query, GSqlStatement<S> statement);
}
