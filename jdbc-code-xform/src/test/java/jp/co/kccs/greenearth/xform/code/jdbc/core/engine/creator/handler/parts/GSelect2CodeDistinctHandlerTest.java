package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts;

import jp.co.kccs.greenearth.framework.jdbc.entity.GEntitySelect;
import jp.co.kccs.greenearth.framework.jdbc.entity.GEntitySelectImpl;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GEntityImpl;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GSqlStatement;
import org.junit.Assert;
import org.junit.Test;

/**
 * {@link jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts.GSelect2CodeDistinctHandler}のテストケース.<br>
 *
 * @create GEF_NEXT_DATE
 * @author KCSS yangfeng
 * @since GEF_NEXT_VERSION
 */
public class GSelect2CodeDistinctHandlerTest {
    /**
     * {@link GSelect2CodeDistinctHandler#handle(GEntitySelect, GSqlStatement)} のテスト.<br>
     * <br>
     * エンティティに「distinct()」に設定した場合、.distinct()のハンドルが返却されること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleDistinct() {
        GEntitySelect entitySelect = new GEntitySelectImpl();
        entitySelect.init(new GEntityImpl("selectEntity"), "");
        GSelect2CodeDistinctHandler handle = new GSelect2CodeDistinctHandler();
        entitySelect.distinct();

        Assert.assertEquals(".distinct()", handle.handle(entitySelect, null).getApiCode());
    }

    /**
     * {@link GSelect2CodeDistinctHandler#handle(GEntitySelect, GSqlStatement)} のテスト.<br>
     * <br>
     * エンティティが空白の場合、空白のハンドルが返却されること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleNoDistinct() {
        GEntitySelect entitySelect = new GEntitySelectImpl();
        entitySelect.init(new GEntityImpl("selectEntity"), "");
        GSelect2CodeDistinctHandler handle = new GSelect2CodeDistinctHandler();

        Assert.assertEquals("", handle.handle(entitySelect, null).getApiCode());
    }
}