package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts;

import jp.co.kccs.greenearth.framework.jdbc.entity.GEntitySelect;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GSqlStatement;
import org.junit.Assert;
import org.junit.Test;

import static jp.co.kccs.greenearth.framework.jdbc.GQueryAssistants.exp;
import static jp.co.kccs.greenearth.framework.jdbc.GQueryAssistants.select;

/**
 * {@link jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts.GSelect2CodeWhereParamsHandler}のテストケース.<br>
 *
 * @create GEF_NEXT_DATE
 * @author KCSS yangfeng
 * @since GEF_NEXT_VERSION
 */
public class GSelect2CodeWhereParamsHandlerTest {
    /**
     * {@link GSelect2CodeWhereParamsHandler#handle(GEntitySelect, GSqlStatement)} のテスト.<br>
     * <br>
     * エンティティに検索条件が未指定の場合、ハンドル結果を確認する。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleNoWhere() {

        GEntitySelect entitySelect = select("TestTable");

        GSelect2CodeWhereParamsHandler handle = new GSelect2CodeWhereParamsHandler();
        Assert.assertEquals("", handle.handle(entitySelect, null).getApiCode());
    }

    /**
     * {@link GSelect2CodeWhereParamsHandler#handle(GEntitySelect, GSqlStatement)} のテスト.<br>
     * <br>
     * エンティティに検索条件を指定した場合、ハンドル結果を確認する。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandWhereExp() {
        GEntitySelect entitySelect = select("TestTable")
                .where(exp("#name = ?", "name"));

        GSelect2CodeWhereParamsHandler handle = new GSelect2CodeWhereParamsHandler();
        Assert.assertEquals("Object[] whereParams = new Object[]{};",
                handle.handle(entitySelect, null).getApiCode());
    }

}