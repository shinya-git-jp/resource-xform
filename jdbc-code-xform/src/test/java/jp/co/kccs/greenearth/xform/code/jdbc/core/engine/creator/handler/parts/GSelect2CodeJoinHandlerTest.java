package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts;


import jp.co.kccs.greenearth.framework.jdbc.entity.GEntitySelect;
import jp.co.kccs.greenearth.xform.code.jdbc.configuration.GCodeTransformSetting;
import jp.co.kccs.greenearth.xform.code.jdbc.configuration.GCodeTransformSettingImpl;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GSqlStatement;
import jp.co.kccs.greenearth.xform.configuration.GXFormSettingHolder;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import static jp.co.kccs.greenearth.framework.jdbc.GQueryAssistants.*;

/**
 * {@link jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts.GSelect2CodeJoinHandler}のテストケース.<br>
 *
 * @create GEF_NEXT_DATE
 * @author KCSS yangfeng
 * @since GEF_NEXT_VERSION
 */
public class GSelect2CodeJoinHandlerTest {

    @Before
    public void before() {
        GXFormSettingHolder.clearCommonSetting();
        GXFormSettingHolder.setCommonSetting(GCodeTransformSetting.class, new GCodeTransformSettingImpl());
    }
    /**
     * {@link GSelect2CodeJoinHandler#handle(GEntitySelect, GSqlStatement)} のテスト.<br>
     * <br>
     * GExpressionJoinDataを設定した場合、.InnerJoin()のハンドルが返却されること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleInnerJoinExp() {
        GEntitySelect entitySelect = select("TestJoinTable","jTable")
                .innerJoin("TestTable", "table" , exp($("#table.ID = #jTable.ID")));

        GSelect2CodeJoinHandler handle = new GSelect2CodeJoinHandler();
        Assert.assertEquals(".innerJoin(\"TestTable\", \"table\", exp($(\"#table.ID = #jTable.ID\")))",
                handle.handle(entitySelect, null).getApiCode());
    }

    /**
     * {@link GSelect2CodeJoinHandler#handle(GEntitySelect, GSqlStatement)} のテスト.<br>
     * <br>
     * GExpressionJoinDataを設定した場合、.rightOuterJoin()のハンドルが返却されること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleRightOuterJoinExp() {
        GEntitySelect entitySelect = select("TestJoinTable","jTable")
                .rightOuterJoin("TestTable", "table" , exp($("#table.ID = #jTable.ID")));

        GSelect2CodeJoinHandler handle = new GSelect2CodeJoinHandler();
        Assert.assertEquals(".rightOuterJoin(\"TestTable\", \"table\", exp($(\"#table.ID = #jTable.ID\")))",
                handle.handle(entitySelect, null).getApiCode());
    }

    /**
     * {@link GSelect2CodeJoinHandler#handle(GEntitySelect, GSqlStatement)} のテスト.<br>
     * <br>
     * GExpressionJoinDataを設定した場合、.leftOuterJoin()のハンドルが返却されること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleLeftOuterJoinExp() {
        GEntitySelect entitySelect = select("TestJoinTable","jTable")
                .leftOuterJoin("TestTable", "table" , exp($("#table.ID = #jTable.ID")));

        GSelect2CodeJoinHandler handle = new GSelect2CodeJoinHandler();
        Assert.assertEquals(".leftOuterJoin(\"TestTable\", \"table\", exp($(\"#table.ID = #jTable.ID\")))",
                handle.handle(entitySelect, null).getApiCode());
    }

    /**
     * {@link GSelect2CodeJoinHandler#handle(GEntitySelect, GSqlStatement)} のテスト.<br>
     * <br>
     * JOINが未指定の場合、空白のハンドルが返却されること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleNoJoin() {
        GEntitySelect entitySelect = select("TestJoinTable","jTable");

        GSelect2CodeJoinHandler handle = new GSelect2CodeJoinHandler();
        Assert.assertEquals("",
                handle.handle(entitySelect, null).getApiCode());
    }

    /**
     * {@link GSelect2CodeJoinHandler#handle(GEntitySelect, GSqlStatement)} のテスト.<br>
     * <br>
     * GForeignKeyJoinDataを設定した場合、.InnerJoin()のハンドルが返却されること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleInnerJoinFK() {
        GEntitySelect entitySelect = select("TestJoinTable","jTable")
                .innerJoinFK("testJoinForeignKey", "table");

        GSelect2CodeJoinHandler handle = new GSelect2CodeJoinHandler();
        Assert.assertEquals(".innerJoinFK(\"testJoinForeignKey\", \"table\")",
                handle.handle(entitySelect, null).getApiCode());
    }

    /**
     * {@link GSelect2CodeJoinHandler#handle(GEntitySelect, GSqlStatement)} のテスト.<br>
     * <br>
     * GForeignKeyJoinDataを設定した場合、.rightOuterJoinFK()のハンドルが返却されること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleRightOuterJoinFK() {
        GEntitySelect entitySelect = select("TestJoinTable","jTable")
                .rightOuterJoinFK("testJoinForeignKey", "table");

        GSelect2CodeJoinHandler handle = new GSelect2CodeJoinHandler();
        Assert.assertEquals(".rightOuterJoinFK(\"testJoinForeignKey\", \"table\")",
                handle.handle(entitySelect, null).getApiCode());
    }
    /**
     * {@link GSelect2CodeJoinHandler#handle(GEntitySelect, GSqlStatement)} のテスト.<br>
     * <br>
     * GForeignKeyJoinDataを設定した場合、.leftOuterJoinFK()のハンドルが返却されること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleLeftOuterJoinFK() {
        GEntitySelect entitySelect = select("TestJoinTable","jTable")
                .leftOuterJoinFK("testJoinForeignKey", "table");

        GSelect2CodeJoinHandler handle = new GSelect2CodeJoinHandler();
        Assert.assertEquals(".leftOuterJoinFK(\"testJoinForeignKey\", \"table\")",
                handle.handle(entitySelect, null).getApiCode());
    }

    /**
     * {@link GSelect2CodeJoinHandler#handle(GEntitySelect, GSqlStatement)} のテスト.<br>
     * <br>
     * GForeignKeyJoinDataを設定した場合、.innerJoinFK()のハンドルが返却されること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleInnerJoinFKBindPrams() {

        GEntitySelect entitySelect = select("TestJoinTable","jTable")
                .innerJoinFK("testJoinForeignKey", "table", new Object[] {"15", "name"});

        GSelect2CodeJoinHandler handle = new GSelect2CodeJoinHandler();
        Assert.assertEquals(".innerJoinFK(\"testJoinForeignKey\", \"table\",joinParamstable)",
                handle.handle(entitySelect, null).getApiCode());
    }
}