package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts;

import jp.co.kccs.greenearth.framework.jdbc.entity.GEntityInsert;
import jp.co.kccs.greenearth.framework.jdbc.entity.GEntityInsertImpl;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GEntityImpl;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GSqlStatement;
import org.junit.Assert;
import org.junit.Test;

/**
 * {@link jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts.GInsert2CodeInsertHandler}のテストケース.<br>
 *
 * @create GEF_NEXT_DATE
 * @author KCSS yangfeng
 * @since GEF_NEXT_VERSION
 */
public class GInsert2CodeInsertHandlerTest {
    /**
     * {@link GInsert2CodeInsertHandler#handle(GEntityInsert, GSqlStatement)} のテスト.<br>
     * <br>
     * エンティティ―を利用するinsertのハンドルが返却されること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testInsertHandle() {
        GEntityInsert entityInsert = new GEntityInsertImpl();
        entityInsert.init(new GEntityImpl("insertEntity"), "");
        GInsert2CodeInsertHandler handle = new GInsert2CodeInsertHandler();

        Assert.assertEquals("int count = insert(\"insertEntity\")", handle.handle(entityInsert, null).getApiCode());
    }
}