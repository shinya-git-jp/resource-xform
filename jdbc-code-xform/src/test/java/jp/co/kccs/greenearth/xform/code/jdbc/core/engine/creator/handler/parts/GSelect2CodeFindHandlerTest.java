package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts;

import jp.co.kccs.greenearth.framework.jdbc.entity.GEntitySelect;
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
 * {@link jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts.GSelect2CodeFindHandler}のテストケース.<br>
 *
 * @create GEF_NEXT_DATE
 * @author KCSS yangfeng
 * @since GEF_NEXT_VERSION
 */
public class GSelect2CodeFindHandlerTest{

    /**
     * {@link GSelect2CodeFindHandler#handle(GEntitySelect, GSqlStatement)} のテスト.<br>
     * <br>
     * GApiTypeがFIND_LISTの場合、findList()のハンドルが返却されること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleFindList() throws JSQLParserException {

        String sql = "select * from table where col1 = col2";
        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));
        statement.setApiType(new GCompoundApiImpl(GTerminatorApi.FIND_LIST, GWhereApi.WHERE));

        GSelect2CodeFindHandler handle = new GSelect2CodeFindHandler();
        Assert.assertEquals(".findList()", handle.handle(null, statement).getApiCode());
    }

    /**
     * {@link GSelect2CodeFindHandlerTest#(GEntitySelect, GSqlStatement)} のテスト.<br>
     * <br>
     * GApiTypeがFIND_RECORDの場合、findRecord()のハンドルが返却されること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleFindRecord() throws JSQLParserException {

        String sql = "select * from table where col1 = col2";
        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));
        statement.setApiType(new GCompoundApiImpl(GTerminatorApi.FIND_RECORD, GWhereApi.WHERE));

        GSelect2CodeFindHandler handle = new GSelect2CodeFindHandler();
        Assert.assertEquals(".findRecord()", handle.handle(null, statement).getApiCode());
    }

    /**
     * {@link GSelect2CodeFindHandler#handle(GEntitySelect, GSqlStatement)} のテスト.<br>
     * <br>
     * 上記以外の場合、findRecordSet()のハンドルが返却されること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleOther() throws JSQLParserException {

        String sql = "select * from table where col1 = col2";
        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));
        statement.setApiType(new GCompoundApiImpl(GTerminatorApi.EXECUTE_BATCH, GWhereApi.WHERE));

        GSelect2CodeFindHandler handle = new GSelect2CodeFindHandler();
        Assert.assertEquals(".findRecordSet()", handle.handle(null, statement).getApiCode());
    }

}