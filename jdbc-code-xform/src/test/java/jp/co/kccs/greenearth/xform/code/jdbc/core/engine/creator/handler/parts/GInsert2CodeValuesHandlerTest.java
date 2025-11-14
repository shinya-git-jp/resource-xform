package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts;

import jp.co.kccs.greenearth.framework.jdbc.GRecord;
import jp.co.kccs.greenearth.framework.jdbc.GRecordImpl;
import jp.co.kccs.greenearth.framework.jdbc.entity.GEntityInsert;
import jp.co.kccs.greenearth.framework.jdbc.entity.GEntityInsertImpl;
import jp.co.kccs.greenearth.framework.jdbc.entity.GEntitySelect;
import jp.co.kccs.greenearth.framework.jdbc.entity.GXFormEntitySelect;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GEntityImpl;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GSqlStatement;
import org.junit.Assert;
import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

import static jp.co.kccs.greenearth.framework.jdbc.GQueryAssistants.insert;
import static jp.co.kccs.greenearth.framework.jdbc.GQueryAssistants.select;

/**
 * {@link jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts.GInsert2CodeValuesHandler}のテストケース.<br>
 *
 * @create GEF_NEXT_DATE
 * @author KCSS yangfeng
 * @since GEF_NEXT_VERSION
 */
public class GInsert2CodeValuesHandlerTest {
    /**
     * {@link GInsert2CodeValuesHandler#handle(GEntityInsert, GSqlStatement)} のテスト.<br>
     * <br>
     * .values(record)のハンドルの返却することをテスト。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandle_record() {

        GEntityInsert entityInsert = new GEntityInsertImpl();
        entityInsert.init(new GEntityImpl("insertEntity"), "");
        GInsert2CodeValuesHandler handle = new GInsert2CodeValuesHandler();

        GRecord record = new GRecordImpl();
        record.setObject("testColumn", new Object());
        entityInsert.values(record);

        Assert.assertEquals(".values(record)", handle.handle(entityInsert, null).getApiCode());
    }


    /**
     * {@link GInsert2CodeValuesHandler#handle(GEntityInsert, GSqlStatement)} のテスト.<br>
     * <br>
     * .values(recordList)のハンドルの返却することをテスト。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandle_recordList() {

        GEntityInsert entityInsert = new GEntityInsertImpl();
        entityInsert.init(new GEntityImpl("insertEntity"), "");
        GInsert2CodeValuesHandler handle = new GInsert2CodeValuesHandler();

        GRecord record = new GRecordImpl();
        record.setObject("CompanyCode", "15");
        record.setObject("ItemCD", "101");
        List<GRecord> recordList =  new ArrayList<>();
        recordList.add(record);

        entityInsert.values(recordList);

        Assert.assertEquals(".values(recordList)", handle.handle(entityInsert, null).getApiCode());
    }

    /**
     * {@link GInsert2CodeValuesHandler#handle(GEntityInsert, GSqlStatement)} のテスト.<br>
     * <br>
     * .values(select)のハンドルの返却することをテスト。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandle_selectValue() {

        GEntitySelect entitySelect = select("TestTable");
        GXFormEntitySelect xFormEntitySelect = new GXFormEntitySelect(entitySelect, "selectValue");
        GEntityInsert entityInsert = insert("TestTable").values(xFormEntitySelect);

        GInsert2CodeValuesHandler handle = new GInsert2CodeValuesHandler();

        Assert.assertEquals(".values(selectValue)", handle.handle(entityInsert, null).getApiCode());
    }
}