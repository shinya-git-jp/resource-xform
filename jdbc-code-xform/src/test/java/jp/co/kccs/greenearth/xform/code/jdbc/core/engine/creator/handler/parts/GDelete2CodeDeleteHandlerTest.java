package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts;

import jp.co.kccs.greenearth.framework.jdbc.entity.GEntityDelete;
import jp.co.kccs.greenearth.framework.jdbc.entity.GEntityDeleteImpl;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GEntityImpl;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GSqlStatement;
import org.junit.Assert;
import org.junit.Test;

/**
 * {@link jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts.GDelete2CodeDeleteHandler}のテストケース.<br>
 *
 * @create GEF_NEXT_DATE
 * @author KCSS yangfeng
 * @since GEF_NEXT_VERSION
 */
public class GDelete2CodeDeleteHandlerTest {

    /**
     * {@link GDelete2CodeDeleteHandler#handle(GEntityDelete,GSqlStatement)} のテスト.<br>
     * <br>
     * エンティティ―を利用するdeleteのハンドルが返却されること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testDeleteHandler() {
        GEntityDelete entityDelete = new GEntityDeleteImpl();
        entityDelete.init(new GEntityImpl("deleteEntity"), "");
        GDelete2CodeDeleteHandler handle = new GDelete2CodeDeleteHandler();

        Assert.assertEquals("int count = delete(\"deleteEntity\")",
                handle.handle(entityDelete, null).getApiCode());
    }
}