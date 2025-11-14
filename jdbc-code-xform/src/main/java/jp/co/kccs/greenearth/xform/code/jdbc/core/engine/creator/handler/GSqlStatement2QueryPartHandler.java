package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler;

import jp.co.kccs.greenearth.framework.jdbc.GQuery;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GSqlStatement;

public interface GSqlStatement2QueryPartHandler<Q extends GQuery<?>, S> {
	Q handle(Q query, GSqlStatement<S> statement);
}
