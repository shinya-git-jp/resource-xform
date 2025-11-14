package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts;


import jp.co.kccs.greenearth.framework.jdbc.entity.GEntitySelect;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GSqlStatement;
import org.junit.Assert;
import org.junit.Test;

import static jp.co.kccs.greenearth.framework.jdbc.GQueryAssistants.exp;
import static jp.co.kccs.greenearth.framework.jdbc.GQueryAssistants.select;

/**
 * {@link jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts.GSelect2CodeHavingParamHandlerTest}のテストケース.<br>
 *
 * @create GEF_NEXT_DATE
 * @author KCSS yangfeng
 * @since GEF_NEXT_VERSION
 */
public class GSelect2CodeHavingParamHandlerTest {
    /**
     * {@link GSelect2CodeHavingParamHandler#handle(GEntitySelect, GSqlStatement)} のテスト.<br>
     * <br>
     * havingにパラメータを設定した場合、ハンドルの結果を確認すること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandle() {

        GEntitySelect entitySelect = select("TestTable")
                .having(exp("#name in (?, ?)", "A02", "A04"));

        GSelect2CodeHavingParamHandler handle = new GSelect2CodeHavingParamHandler();
        Assert.assertEquals("Object[] havingParam = new Object[]{,};",
                handle.handle(entitySelect, null).getApiCode());
    }

    /**
     * {@link GSelect2CodeHavingParamHandler#handle(GEntitySelect, GSqlStatement)} のテスト.<br>
     * <br>
     * havingにパラメータを設定してしていない場合、ハンドルの結果（空白）を確認すること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleEmpty() {

        GEntitySelect entitySelect = select("TestTable")
                .having(exp("$MAX(#name) >= 'A05'"));

        GSelect2CodeHavingParamHandler handle = new GSelect2CodeHavingParamHandler();
        Assert.assertEquals("",
                handle.handle(entitySelect, null).getApiCode());
    }
}