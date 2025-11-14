package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler;

import jp.co.kccs.greenearth.framework.jdbc.GQuery;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GSqlStatement;

public interface GSqlStatement2GQueryHandler<Q extends GQuery<?>, S> {
	boolean canHandle(GSqlStatement<S> statement);
	Q handle(GSqlStatement<S> statement);
}
