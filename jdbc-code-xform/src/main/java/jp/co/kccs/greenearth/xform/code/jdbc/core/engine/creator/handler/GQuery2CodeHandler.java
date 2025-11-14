package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler;

import jp.co.kccs.greenearth.framework.jdbc.GQuery;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GApiCode;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GSqlStatement;

public interface GQuery2CodeHandler<Q extends GQuery<?>, S> {
	boolean canHandle(GQuery<?> query, GSqlStatement<S> statement);
	GApiCode handle(Q query, GSqlStatement<S> statement);
}
