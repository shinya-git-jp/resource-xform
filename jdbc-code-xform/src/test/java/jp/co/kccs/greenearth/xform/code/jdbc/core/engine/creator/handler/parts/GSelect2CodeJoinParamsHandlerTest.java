package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts;

import jp.co.kccs.greenearth.framework.jdbc.entity.GEntitySelect;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GSqlStatement;
import org.junit.Assert;
import org.junit.Test;

import static jp.co.kccs.greenearth.framework.jdbc.GQueryAssistants.exp;
import static jp.co.kccs.greenearth.framework.jdbc.GQueryAssistants.select;

/**
 * {@link jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts.GSelect2CodeJoinParamsHandler}のテストケース.<br>
 *
 * @create GEF_NEXT_DATE
 * @author KCSS yangfeng
 * @since GEF_NEXT_VERSION
 */
public class GSelect2CodeJoinParamsHandlerTest {
    
    /**
     * {@link GSelect2CodeJoinParamsHandler#handle(GEntitySelect, GSqlStatement)} のテスト.<br>
     * <br>
     * JoinParamをGExpressionJoinDataで設定した場合、joinParamsのハンドルが返却されること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleJoinParamExp() {

        GEntitySelect entitySelect = select("TestJoinTable","jTable")
                .innerJoin("TestTable", "table" ,
                        exp("#table.ID = #jTable.ID AND #table.name = ? ", new Object[]{"ITEM101"}));

        GSelect2CodeJoinParamsHandler handle = new GSelect2CodeJoinParamsHandler();
        Assert.assertEquals("Object[] joinParamstable = new Object[]{};",
                handle.handle(entitySelect, null).getApiCode());
    }

    /**
     * {@link GSelect2CodeJoinParamsHandler#handle(GEntitySelect, GSqlStatement)} のテスト.<br>
     * <br>
     * JoinParamをGForeignKeyJoinDataで設定した場合、joinParamsのハンドルが返却されること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleJoinParamFK() {
        GEntitySelect entitySelect = select("TestJoinTable","jTable")
                .innerJoinFK("testJoinForeignKey", "table", new Object[] {"15", "name"});

        GSelect2CodeJoinParamsHandler handle = new GSelect2CodeJoinParamsHandler();
        Assert.assertEquals("Object[] joinParamstable = new Object[]{,};",
                handle.handle(entitySelect, null).getApiCode());
    }

    /**
     * {@link GSelect2CodeJoinParamsHandler#handle(GEntitySelect, GSqlStatement)} のテスト.<br>
     * <br>
     * JOINが未設定の場合、空白のハンドルが返却されること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleNoJoin() {
        GEntitySelect entitySelect = select("TestJoinTable","jTable");

        GSelect2CodeJoinParamsHandler handle = new GSelect2CodeJoinParamsHandler();
        Assert.assertEquals("",
                handle.handle(entitySelect, null).getApiCode());
    }

    /**
     * {@link GSelect2CodeJoinParamsHandler#handle(GEntitySelect, GSqlStatement)} のテスト.<br>
     * <br>
     * JOINを指定して、JoinParamを指定していない場合、空白のハンドルが返却されること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleNoJoinParam() {
        GEntitySelect entitySelect = select("TestJoinTable","jTable")
                .innerJoinFK("testJoinForeignKey", "table");

        GSelect2CodeJoinParamsHandler handle = new GSelect2CodeJoinParamsHandler();
        Assert.assertEquals("",
                handle.handle(entitySelect, null).getApiCode());
    }
}