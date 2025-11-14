package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts;

import jp.co.kccs.greenearth.framework.jdbc.entity.GEntitySelect;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GSqlStatement;
import org.junit.Assert;
import org.junit.Test;

import static jp.co.kccs.greenearth.framework.jdbc.GQueryAssistants.*;
import static jp.co.kccs.greenearth.framework.jdbc.GQueryAssistants.asc;

/**
 * {@link jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts.GSelect2CodeOrderByHandler}のテストケース.<br>
 *
 * @create GEF_NEXT_DATE
 * @author KCSS yangfeng
 * @since GEF_NEXT_VERSION
 */
public class GSelect2CodeOrderByHandlerTest {

    /**
     * {@link GSelect2CodeOrderByHandler#handle(GEntitySelect, GSqlStatement)} のテスト.<br>
     * <br>
     * orderByを設定した場合、orderByのハンドルが返却されること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleOrderBy() {

        GEntitySelect entitySelect = select("TestTable","jTable")
                .orderBy(asc("jTable.ID"), desc("jTable.name"));

        GSelect2CodeOrderByHandler handle = new GSelect2CodeOrderByHandler();
        Assert.assertEquals(".orderBy(asc(\"TestTable.ID\"),desc(\"TestTable.name\"))",
                handle.handle(entitySelect, null).getApiCode());
    }

    /**
     * {@link GSelect2CodeOrderByHandler#handle(GEntitySelect, GSqlStatement)} のテスト.<br>
     * <br>
     * orderByを設定していない場合、空白のハンドルが返却されること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleNoOrderBy() {

        GEntitySelect entitySelect = select("TestTable","jTable");

        GSelect2CodeOrderByHandler handle = new GSelect2CodeOrderByHandler();
        Assert.assertEquals("",
                handle.handle(entitySelect, null).getApiCode());
    }
}