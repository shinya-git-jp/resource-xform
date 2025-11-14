package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler;


import jp.co.kccs.greenearth.commons.GFrameworkUtils;
import jp.co.kccs.greenearth.framework.jdbc.GQuery;
import jp.co.kccs.greenearth.framework.jdbc.GRecord;
import jp.co.kccs.greenearth.framework.jdbc.GRecordImpl;
import jp.co.kccs.greenearth.framework.jdbc.entity.GEntityUpdate;
import jp.co.kccs.greenearth.framework.jdbc.entity.GEntityUpdateImpl;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GEntityImpl;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GCompoundApiImpl;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GTerminatorApi;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GWhereApi;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GJSqlParserStatement;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GSqlStatement;
import net.sf.jsqlparser.JSQLParserException;
import net.sf.jsqlparser.parser.CCJSqlParserUtil;
import org.junit.Assert;
import org.junit.Test;

import static jp.co.kccs.greenearth.framework.jdbc.GQueryAssistants.$;
import static jp.co.kccs.greenearth.framework.jdbc.GQueryAssistants.exp;

/**
 * {@link jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.GUpdate2CodeHandler}のテストケース.<br>
 *
 * @create GEF_NEXT_DATE
 * @author KCSS yangfeng
 * @since GEF_NEXT_VERSION
 */
public class GUpdate2CodeHandlerTest {
    /**
     * {@link GUpdate2CodeHandler#canHandle(GQuery, GSqlStatement)} のテスト.<br>
     * <br>
     * エンティティ―を利用するcanHandleの結果Trueが返却されること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testCanHandle()  throws JSQLParserException {

        GEntityUpdate entityUpdate = new GEntityUpdateImpl();
        entityUpdate.init(new GEntityImpl("updateEntity"), "");

        String sql = "UPDATE geframe.TestTable TestTable SET TestTable.name = ?,TestTable.updatedDT = ?";
        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));

        GUpdate2CodeHandler gUpdate2CodeHandler = GFrameworkUtils.getComponent(GUpdate2CodeHandler.class.getName());

        Assert.assertEquals(true, gUpdate2CodeHandler.canHandle(entityUpdate, statement));

    }

    /**
     * {@link GUpdate2CodeHandler#canHandle(GQuery, GSqlStatement)} のテスト.<br>
     * <br>
     * エンティティ―を利用するupdateのハンドルが返却されること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandle()  throws JSQLParserException {

        GEntityUpdate entityUpdate = new GEntityUpdateImpl();
        entityUpdate.init(new GEntityImpl("updateEntity"), "");

        GRecord record = new GRecordImpl();
        record.setObject("TestTable.name", new Object());
        entityUpdate.set(record);

        entityUpdate.where(exp($("#TestTable.ID = [?]"), new Object[]{"id1234"}));

        String sql = "UPDATE geframe.TestTable TestTable SET TestTable.name = ?,TestTable.updatedDT = ?";
        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));
        statement.setApiType(new GCompoundApiImpl(GTerminatorApi.EXECUTE_BATCH, GWhereApi.WHERE));

        GUpdate2CodeHandler gUpdate2CodeHandler = GFrameworkUtils.getComponent(GUpdate2CodeHandler.class.getName());

        Assert.assertEquals("Object[] whereParams = new Object[]{};" + System.lineSeparator() +
                "GRecord record = createRecord();" + System.lineSeparator() +
                "record.setObject(\"TestTable.name\",);" + System.lineSeparator() +
                "" + System.lineSeparator() +
                "int count = update(\"updateEntity\")" + System.lineSeparator() +
                ".set(record)" + System.lineSeparator() +
                ".where(exp($(\"#TestTable.ID = [?]\"), whereParams))" + System.lineSeparator() +
                ".executeBatch();", gUpdate2CodeHandler.handle(entityUpdate, statement).getApiCode());

    }

}