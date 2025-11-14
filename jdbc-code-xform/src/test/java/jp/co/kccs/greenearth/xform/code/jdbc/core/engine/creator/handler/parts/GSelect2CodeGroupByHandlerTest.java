package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts;

import jp.co.kccs.greenearth.framework.jdbc.entity.GEntitySelect;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GSqlStatement;
import org.junit.Assert;
import org.junit.Test;

import static jp.co.kccs.greenearth.framework.jdbc.GQueryAssistants.*;
import static jp.co.kccs.greenearth.framework.jdbc.GQueryAssistants.$;

/**
 * {@link jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts.GSelect2CodeGroupByHandlerTest}のテストケース.<br>
 *
 * @create GEF_NEXT_DATE
 * @author KCSS yangfeng
 * @since GEF_NEXT_VERSION
 */
public class GSelect2CodeGroupByHandlerTest {
    /**
     * {@link GSelect2CodeGroupByHandler#handle(GEntitySelect, GSqlStatement)} のテスト.<br>
     * <br>
     * Expressionを設定していない場合、.groupBy(col())のハンドルが返却されること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleGroupByNoExp() {

        GEntitySelect entitySelect = select("TestTable").groupBy("ID","name");

        GSelect2CodeGroupByHandler handle = new GSelect2CodeGroupByHandler();
        Assert.assertEquals(".groupBy(col(\"TestTable.ID\"),col(\"TestTable.name\"))",
                handle.handle(entitySelect, null).getApiCode());
    }

    /**
     * {@link GSelect2CodeGroupByHandler#handle(GEntitySelect, GSqlStatement)} のテスト.<br>
     * <br>
     * Expressionを設定した場合、.groupBy(col(exp())のハンドルが返却されること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleGroupByExp() {

        GEntitySelect entitySelect = select("TestTable")
                .groupBy(col(exp($("#ID"))), col(exp($("#name"))));

        GSelect2CodeGroupByHandler handle = new GSelect2CodeGroupByHandler();
        Assert.assertEquals(".groupBy(col(exp($(\"#ID\"))),col(exp($(\"#name\"))))",
                handle.handle(entitySelect, null).getApiCode());
    }

    /**
     * {@link GSelect2CodeGroupByHandler#handle(GEntitySelect, GSqlStatement)} のテスト.<br>
     * <br>
     * groupColumnを設定していない場合、空白のハンドルが返却されること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleNoGroupBy() {
        GEntitySelect entitySelect = select("TestTable");

        GSelect2CodeGroupByHandler handle = new GSelect2CodeGroupByHandler();
        Assert.assertEquals("", handle.handle(entitySelect, null).getApiCode());
    }
}