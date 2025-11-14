package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator;


import jp.co.kccs.greenearth.xform.code.jdbc.core.GApiCode;

public interface GXFormScriptCodeCreator<S> {
	GApiCode process(GSqlStatement<S> statement);
}
