package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts;

import jp.co.kccs.greenearth.framework.jdbc.GRecord;
import jp.co.kccs.greenearth.framework.jdbc.GRecordImpl;
import jp.co.kccs.greenearth.framework.jdbc.entity.GEntityUpdate;
import jp.co.kccs.greenearth.framework.jdbc.entity.GEntityUpdateImpl;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GEntityImpl;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GSqlStatement;
import org.junit.Assert;
import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

/**
 * {@link jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts.GUpdate2CodeSetHandler}のテストケース.<br>
 *
 * @create GEF_NEXT_DATE
 * @author KCSS yangfeng
 * @since GEF_NEXT_VERSION
 */
public class GUpdate2CodeSetHandlerTest {
    /**
     * {@link GUpdate2CodeSetHandler#handle(GEntityUpdate, GSqlStatement)} のテスト.<br>
     * <br>
     * .set(record)のハンドルの返却することをテスト。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleSetRecord() {

        GEntityUpdate entityUpdate = new GEntityUpdateImpl();
        entityUpdate.init(new GEntityImpl("updateEntity"), "");

        GUpdate2CodeSetHandler handle = new GUpdate2CodeSetHandler();

        GRecord record = new GRecordImpl();
        record.setObject("testColumn", new Object());
        entityUpdate.set(record);

        Assert.assertEquals(".set(record)", handle.handle(entityUpdate, null).getApiCode());
    }

    /**
     * {@link GUpdate2CodeSetHandler#handle(GEntityUpdate, GSqlStatement)} のテスト.<br>
     * <br>
     * .set(recordList)のハンドルの返却することをテスト。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleSetRecordList() {

        GEntityUpdate entityUpdate = new GEntityUpdateImpl();
        entityUpdate.init(new GEntityImpl("updateEntity"), "");

        GUpdate2CodeSetHandler handle = new GUpdate2CodeSetHandler();

        GRecord record = new GRecordImpl();
        record.setObject("CompanyCode", "15");
        record.setObject("ItemCD", "101");
        List<GRecord> recordList =  new ArrayList<>();
        recordList.add(record);

        entityUpdate.set(recordList);

        Assert.assertEquals(".set(recordList)", handle.handle(entityUpdate, null).getApiCode());
    }

    /**
     * {@link GUpdate2CodeSetHandler#handle(GEntityUpdate, GSqlStatement)} のテスト.<br>
     * <br>
     * 空白のハンドルの返却することをテスト。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleSetEmptyRecord() {

        GEntityUpdate entityUpdate = new GEntityUpdateImpl();
        entityUpdate.init(new GEntityImpl("updateEntity"), "");

        GUpdate2CodeSetHandler handle = new GUpdate2CodeSetHandler();

        Assert.assertEquals("", handle.handle(entityUpdate, null).getApiCode());
    }

}