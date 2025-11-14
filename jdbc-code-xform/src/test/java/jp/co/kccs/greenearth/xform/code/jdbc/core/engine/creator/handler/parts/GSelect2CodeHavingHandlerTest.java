package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts;


import jp.co.kccs.greenearth.framework.jdbc.entity.GEntitySelect;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GSqlStatement;
import org.junit.Assert;
import org.junit.Test;

import static jp.co.kccs.greenearth.framework.jdbc.GQueryAssistants.*;

/**
 * {@link jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts.GSelect2CodeHavingHandlerTest}のテストケース.<br>
 *
 * @create GEF_NEXT_DATE
 * @author KCSS yangfeng
 * @since GEF_NEXT_VERSION
 */
public class GSelect2CodeHavingHandlerTest {
    /**
     * {@link GSelect2CodeHavingHandler#handle(GEntitySelect, GSqlStatement)} のテスト.<br>
     * <br>
     * Expressionを設定した場合、.having(exp())のハンドルが返却されること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandle() {

        GEntitySelect entitySelect = select("TestTable")
                .having(exp($("#name in (?, ?)"), "A02", "A04"));

        GSelect2CodeHavingHandler handle = new GSelect2CodeHavingHandler();
        Assert.assertEquals(".having(exp($(\"#name in (?, ?)\"), havingParams))",
                handle.handle(entitySelect, null).getApiCode());
    }

    /**
     * {@link GSelect2CodeHavingHandler#handle(GEntitySelect, GSqlStatement)} のテスト.<br>
     * <br>
     * Expressionを設定していない場合、ハンドル結果の空白が返却されること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleEmpty() {

        GEntitySelect entitySelect = select("TestTable");

        GSelect2CodeHavingHandler handle = new GSelect2CodeHavingHandler();
        Assert.assertEquals("",
                handle.handle(entitySelect, null).getApiCode());
    }
}