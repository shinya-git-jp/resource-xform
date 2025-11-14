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
 * {@link jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts.GUpdate2CodeSetParamsHandler}のテストケース.<br>
 *
 * @create GEF_NEXT_DATE
 * @author KCSS yangfeng
 * @since GEF_NEXT_VERSION
 */
public class GUpdate2CodeSetParamsHandlerTest {
    /**
     * {@link GUpdate2CodeSetParamsHandler#handle(GEntityUpdate, GSqlStatement)} のテスト.<br>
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

        GUpdate2CodeSetParamsHandler handle = new GUpdate2CodeSetParamsHandler();

        GRecord record = new GRecordImpl();
        record.setObject("testColumn", new Object());
        entityUpdate.set(record);

        Assert.assertEquals("GRecord record = createRecord();" + System.lineSeparator() +
                "record.setObject(\"testColumn\",);" + System.lineSeparator(), handle.handle(entityUpdate, null).getApiCode());
    }

    /**
     * {@link GUpdate2CodeSetParamsHandler#handle(GEntityUpdate, GSqlStatement)} のテスト.<br>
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

        GUpdate2CodeSetParamsHandler handle = new GUpdate2CodeSetParamsHandler();

        GRecord record = new GRecordImpl();
        record.setObject("CompanyCode", "15");
        record.setObject("ItemCD", "101");
        List<GRecord> recordList =  new ArrayList<>();
        recordList.add(record);

        entityUpdate.set(recordList);

        Assert.assertEquals("List<GRecord> recordList = new ArrayList<>();" + System.lineSeparator() +
                "GRecord record = createRecord();" + System.lineSeparator() +
                "record.setObject(\"CompanyCode\",);" + System.lineSeparator() +
                "record.setObject(\"ItemCD\",);" + System.lineSeparator() +
                "recordList.add(record);" + System.lineSeparator(), handle.handle(entityUpdate, null).getApiCode());
    }

    /**
     * {@link GUpdate2CodeSetParamsHandler#handle(GEntityUpdate, GSqlStatement)} のテスト.<br>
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

        GUpdate2CodeSetParamsHandler handle = new GUpdate2CodeSetParamsHandler();

        Assert.assertEquals("", handle.handle(entityUpdate, null).getApiCode());
    }
}