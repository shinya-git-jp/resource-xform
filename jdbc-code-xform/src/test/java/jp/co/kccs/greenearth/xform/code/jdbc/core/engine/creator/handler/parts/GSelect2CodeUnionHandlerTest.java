package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts;


import jp.co.kccs.greenearth.framework.jdbc.entity.GEntitySelect;
import jp.co.kccs.greenearth.framework.jdbc.entity.GXFormEntitySelect;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GSqlStatement;
import org.junit.Assert;
import org.junit.Test;

import static jp.co.kccs.greenearth.framework.jdbc.GQueryAssistants.*;
import static jp.co.kccs.greenearth.framework.jdbc.GQueryAssistants.col;

/**
 * {@link jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts.GSelect2CodeUnionHandler}のテストケース.<br>
 *
 * @create GEF_NEXT_DATE
 * @author KCSS yangfeng
 * @since GEF_NEXT_VERSION
 */
public class GSelect2CodeUnionHandlerTest {

    /**
     * {@link GSelect2CodeUnionHandler#handle(GEntitySelect, GSqlStatement)} のテスト.<br>
     * <br>
     * unionのハンドル結果を確認する。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandle() {
        GEntitySelect union010 = select("TestJoinTable", "union010")
                .fields(
                        col("union010.ID"),
                        col("union010.name")
                )
                .where(exp("#union010.name = ?", "A06name"));

        GEntitySelect union020 = select("TestJoinTable", "union020")
                .fields(
                        col("union020.ID"),
                        col("union020.name")
                )
                .where(exp("#union020.name = ?", "A03name"));

        GXFormEntitySelect xFormEntitySelect010 = new GXFormEntitySelect(union010, "union010");
        GXFormEntitySelect xFormEntitySelect020 = new GXFormEntitySelect(union020, "union020");
        GEntitySelect entitySelect = select("TestJoinTable")
                .fields(
                        col("ID", "ID"),
                        col("name", "name")
                )
                .where(exp("#name = ?", "A01name"))
                .groupBy(col("name"))
                .union(xFormEntitySelect010)
                .unionAll(xFormEntitySelect020);

        GSelect2CodeUnionHandler handle = new GSelect2CodeUnionHandler();
        Assert.assertEquals(".union(union010).unionAll(union020)",
                handle.handle(entitySelect, null).getApiCode());

    }

    /**
     * {@link GSelect2CodeUnionHandler#handle(GEntitySelect, GSqlStatement)} のテスト.<br>
     * <br>
     * unionではない場合、ハンドル結果を確認する。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleNoUnion() {

        GEntitySelect entitySelect = select("TestJoinTable")
                .fields(
                        col("ID", "ID"),
                        col("name", "name")
                )
                .where(exp("#name = ?", "A01name"))
                .groupBy(col("name"));

        GSelect2CodeUnionHandler handle = new GSelect2CodeUnionHandler();
        Assert.assertEquals("", handle.handle(entitySelect, null).getApiCode());

    }
}