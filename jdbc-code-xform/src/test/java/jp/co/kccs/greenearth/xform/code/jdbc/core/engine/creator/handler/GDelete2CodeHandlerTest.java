package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler;

import jp.co.kccs.greenearth.commons.GFrameworkUtils;
import jp.co.kccs.greenearth.framework.jdbc.entity.GEntityDelete;
import jp.co.kccs.greenearth.framework.jdbc.GQuery;
import jp.co.kccs.greenearth.xform.code.jdbc.core.*;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GJSqlParserStatement;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GSqlStatement;
import net.sf.jsqlparser.JSQLParserException;
import net.sf.jsqlparser.parser.CCJSqlParserUtil;
import org.junit.Assert;
import org.junit.Test;

import static jp.co.kccs.greenearth.framework.jdbc.GQueryAssistants.*;

/**
 * {@link jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.GDelete2CodeHandler}のテストケース.<br>
 *
 * @create GEF_NEXT_DATE
 * @author KCSS yangfeng
 * @since GEF_NEXT_VERSION
 */
public class GDelete2CodeHandlerTest {
    /**
     * {@link GDelete2CodeHandler#canHandle(GQuery, GSqlStatement)} のテスト.<br>
     * <br>
     * エンティティ―を利用するcanHandleの結果Trueが返却されること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testCanHandle()  throws JSQLParserException {

        GEntityDelete entityDelete = delete("testTable");

        String sql = "DELETE FROM geframe.TestTable";
        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));
        GDelete2CodeHandler gDelete2CodeHandler = GFrameworkUtils.getComponent(GDelete2CodeHandler.class.getName());

        Assert.assertEquals(true, gDelete2CodeHandler.canHandle(entityDelete, statement));

    }

    /**
     * {@link GDelete2CodeHandler#canHandle(GQuery, GSqlStatement)} のテスト.<br>
     * <br>
     * エンティティ―を利用するdeleteのハンドルが返却されること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandle()  throws JSQLParserException {

        GEntityDelete entityDelete = delete("testTable").where(exp($("#objectID = [?]"),
                new Object[]{"objectID"}));

        String sql = "DELETE FROM geframe.TestTable WHERE geframe.TestTable.objectID = ? AND geframe.TestTable.ID = ?";
        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));

        statement.setApiType(new GCompoundApiImpl(GTerminatorApi.EXECUTE, GWhereApi.WHERE));
        GDelete2CodeHandler gDelete2CodeHandler = GFrameworkUtils.getComponent(GDelete2CodeHandler.class.getName());
        GApiCode gApiCode = gDelete2CodeHandler.handle(entityDelete, statement);

        Assert.assertEquals("Object[] whereParams = new Object[]{};" + System.lineSeparator() +
                System.lineSeparator() +
                "int count = delete(\"testTable\")" + System.lineSeparator() +
                ".where(exp($(\"#objectID = [?]\"), whereParams))" + System.lineSeparator() +
                ".execute();", gApiCode.getApiCode());
        Assert.assertEquals(GTerminatorApi.EXECUTE, gApiCode.getApiType().getTerminatorType());
        Assert.assertEquals(GWhereApi.WHERE, gApiCode.getApiType().getWhereType());
    }
}