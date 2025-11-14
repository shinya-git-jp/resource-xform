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

import static jp.co.kccs.greenearth.framework.jdbc.GQueryAssistants.select;

/**
 * {@link jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts.GSelect2CodeSelectHandler}のテストケース.<br>
 *
 * @create GEF_NEXT_DATE
 * @author KCSS yangfeng
 * @since GEF_NEXT_VERSION
 */

public class GSelect2CodeSelectHandlerTest {

    /**
     * {@link GSelect2CodeSelectHandler#handle(GEntitySelect, GSqlStatement)} のテスト.<br>
     * <br>
     * 別名を設定して、GApiTypeを「FIND_LIST」を設定した場合、返却されるハンドルのテスト。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleIsAllColsSelected_FIND_LIST() throws JSQLParserException {

        GEntitySelect entitySelect = select("TestTable", "aliasNm");

        String sql = "SELECT * FROM TestTable";
        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));
        statement.setApiType(new GCompoundApiImpl(GTerminatorApi.FIND_LIST, GWhereApi.WHERE));

        GSelect2CodeSelectHandler handle = new GSelect2CodeSelectHandler();
        Assert.assertEquals("List<GRecord> result = select(\"TestTable\", \"aliasNm\")",
                handle.handle(entitySelect, statement).getApiCode());
    }

    /**
     * {@link GSelect2CodeSelectHandler#handle(GEntitySelect, GSqlStatement)} のテスト.<br>
     * <br>
     * 別名を設定して、GApiTypeを「FIND_RECORD」を設定した場合、返却されるハンドルのテスト。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleIsAllColsSelected_FIND_RECORD() throws JSQLParserException {

        GEntitySelect entitySelect = select("TestTable", "aliasNm");

        String sql = "SELECT * FROM TestTable";
        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));
        statement.setApiType(new GCompoundApiImpl(GTerminatorApi.FIND_RECORD, GWhereApi.WHERE));

        GSelect2CodeSelectHandler handle = new GSelect2CodeSelectHandler();
        Assert.assertEquals("GRecord result = select(\"TestTable\", \"aliasNm\")",
                handle.handle(entitySelect, statement).getApiCode());
    }

    /**
     * {@link GSelect2CodeSelectHandler#handle(GEntitySelect, GSqlStatement)} のテスト.<br>
     * <br>
     * 別名を設定しなくて、GApiTypeを「EXECUTE_BATCH」を設定した場合、返却されるハンドルのテスト。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleIsAllColsSelected_Other() throws JSQLParserException {

        GEntitySelect entitySelect = select("TestTable");

        String sql = "SELECT * FROM TestTable";
        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));
        statement.setApiType(new GCompoundApiImpl(GTerminatorApi.EXECUTE_BATCH, GWhereApi.WHERE));

        GSelect2CodeSelectHandler handle = new GSelect2CodeSelectHandler();
        Assert.assertEquals("GRecordSet result = select(\"TestTable\")",
                handle.handle(entitySelect, statement).getApiCode());
    }
}