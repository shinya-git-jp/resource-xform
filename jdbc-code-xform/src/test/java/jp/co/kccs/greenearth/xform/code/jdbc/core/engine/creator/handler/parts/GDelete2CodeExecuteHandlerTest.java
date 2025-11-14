package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts;

import jp.co.kccs.greenearth.framework.jdbc.entity.GEntityDelete;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GCompoundApiImpl;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GTerminatorApi;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GWhereApi;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GJSqlParserStatement;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GSqlStatement;
import net.sf.jsqlparser.JSQLParserException;
import net.sf.jsqlparser.parser.CCJSqlParserUtil;
import org.junit.Assert;
import org.junit.Test;

/**
 * {@link jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts.GDelete2CodeExecuteHandler}のテストケース.<br>
 *
 * @create GEF_NEXT_DATE
 * @author KCSS yangfeng
 * @since GEF_NEXT_VERSION
 */
public class GDelete2CodeExecuteHandlerTest{
    /**
     * {@link GDelete2CodeExecuteHandler#handle(GEntityDelete, GSqlStatement)} のテスト.<br>
     * <br>
     * GApiTypeがEXECUTE_BATCHの場合、executeBatch()方法が返却されること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleExecuteBatch() throws JSQLParserException {

        String sql = "delete from table where col1 = col2";
        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));
        statement.setApiType(new GCompoundApiImpl(GTerminatorApi.EXECUTE_BATCH, GWhereApi.WHERE));

        GDelete2CodeExecuteHandler handle = new GDelete2CodeExecuteHandler();
        Assert.assertEquals(".executeBatch()", handle.handle(null, statement).getApiCode());
    }

    /**
     * {@link GDelete2CodeExecuteHandler#handle(GEntityDelete, GSqlStatement)} のテスト.<br>
     * <br>
     * GApiTypeがEXECUTE_LISTの場合、executeList()方法が返却されること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleExecuteList() throws JSQLParserException {

        String sql = "delete from table where col1 = col2";
        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));
        statement.setApiType(new GCompoundApiImpl(GTerminatorApi.EXECUTE_LIST, GWhereApi.WHERE));

        GDelete2CodeExecuteHandler handle = new GDelete2CodeExecuteHandler();
        Assert.assertEquals(".executeList()", handle.handle(null, statement).getApiCode());
    }

    /**
     * {@link GDelete2CodeExecuteHandler#handle(GEntityDelete, GSqlStatement)} のテスト.<br>
     * <br>
     * 上記以外の場合、execute()方法が返却されること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleOther() throws JSQLParserException {

        String sql = "delete from table where col1 = col2";
        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));
        statement.setApiType(new GCompoundApiImpl(GTerminatorApi.FIND_LIST, GWhereApi.WHERE));

        GDelete2CodeExecuteHandler handle = new GDelete2CodeExecuteHandler();
        Assert.assertEquals(".execute()", handle.handle(null, statement).getApiCode());
    }
}