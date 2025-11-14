package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts;

import jp.co.kccs.greenearth.framework.jdbc.entity.GEntitySelect;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GSqlStatement;
import org.junit.Assert;
import org.junit.Test;

import static jp.co.kccs.greenearth.framework.jdbc.GQueryAssistants.*;

/**
 * {@link jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts.GSelect2CodeFieldsHandler}のテストケース.<br>
 *
 * @create GEF_NEXT_DATE
 * @author KCSS yangfeng
 * @since GEF_NEXT_VERSION
 */

public class GSelect2CodeFieldsHandlerTest {
    /**
     * {@link GSelect2CodeFieldsHandler#handle(GEntitySelect, GSqlStatement)} のテスト.<br>
     * <br>
     * エンティティのselectColumnに全項目で設定した場合、.fields(colsAll())のハンドルを返却すること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleIsAllColsSelected() {

        GEntitySelect entitySelect = select("TestTable");

        GSelect2CodeFieldsHandler handle = new GSelect2CodeFieldsHandler();
        Assert.assertEquals(".fields(colsAll())", handle.handle(entitySelect, null).getApiCode());
    }

    /**
     * {@link GSelect2CodeFieldsHandler#handle(GEntitySelect, GSqlStatement)} のテスト.<br>
     * <br>
     * エンティティのselectColumnに幾つ項目だけ設定した場合、.fields(col(),col())のハンドルを返却すること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleNotAllColsSelected() {
        GEntitySelect entitySelect = select("TestTable").fields(col("ID"),col("name"));

        GSelect2CodeFieldsHandler handle = new GSelect2CodeFieldsHandler();
        Assert.assertEquals(".fields(col(\"TestTable.ID\"),col(\"TestTable.name\"))",
                handle.handle(entitySelect, null).getApiCode());
    }

    /**
     * {@link GSelect2CodeFieldsHandler#handle(GEntitySelect, GSqlStatement)} のテスト.<br>
     * <br>
     * エンティティのselectColumnに空白の場合、空白のハンドルを返却すること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleNoColsSelected() {

        GEntitySelect entitySelect = select("TestTable");
        entitySelect.getSelectColumns().clear();

        GSelect2CodeFieldsHandler handle = new GSelect2CodeFieldsHandler();
        Assert.assertEquals("", handle.handle(entitySelect, null).getApiCode());
    }
}