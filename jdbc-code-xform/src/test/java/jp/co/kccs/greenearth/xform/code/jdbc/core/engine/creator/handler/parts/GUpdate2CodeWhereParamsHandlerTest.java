package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts;


import jp.co.kccs.greenearth.framework.jdbc.entity.GEntityUpdate;
import jp.co.kccs.greenearth.framework.jdbc.entity.GEntityUpdateImpl;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GEntityImpl;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GSqlStatement;
import org.junit.Assert;
import org.junit.Test;

import static jp.co.kccs.greenearth.framework.jdbc.GQueryAssistants.$;
import static jp.co.kccs.greenearth.framework.jdbc.GQueryAssistants.exp;

/**
 * {@link jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts.GUpdate2CodeWhereParamsHandler}のテストケース.<br>
 *
 * @create GEF_NEXT_DATE
 * @author KCSS yangfeng
 * @since GEF_NEXT_VERSION
 */
public class GUpdate2CodeWhereParamsHandlerTest {
    /**
     * {@link GUpdate2CodeWhereParamsHandler#handle(GEntityUpdate, GSqlStatement)} のテスト.<br>
     * <br>
     * エンティティに検索条件が未指定の場合、ハンドル結果を確認する。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleNoWhere() {

        GEntityUpdate entityUpdate = new GEntityUpdateImpl();
        entityUpdate.init(new GEntityImpl("updateEntity"), "");

        GUpdate2CodeWhereParamsHandler handle = new GUpdate2CodeWhereParamsHandler();
        Assert.assertEquals("", handle.handle(entityUpdate, null).getApiCode());
    }

    /**
     * {@link GUpdate2CodeWhereParamsHandler#handle(GEntityUpdate, GSqlStatement)} のテスト.<br>
     * <br>
     * エンティティに任意の検索条件を指定した場合、ハンドル結果を確認する。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleWhereExp() {

        GEntityUpdate entityUpdate = new GEntityUpdateImpl();
        entityUpdate.init(new GEntityImpl("updateEntity"), "");

        entityUpdate.where(exp($("#CompanyCode = [?]").AND("#Name = [?]"), new Object[]{"companyCode","name"}));

        GUpdate2CodeWhereParamsHandler handle = new GUpdate2CodeWhereParamsHandler();
        Assert.assertEquals("Object[] whereParams = new Object[]{,};",
                handle.handle(entityUpdate, null).getApiCode());
    }

    /**
     * {@link GUpdate2CodeWhereParamsHandler#handle(GEntityUpdate, GSqlStatement)} のテスト.<br>
     * <br>
     * エンティティに主キーを検索条件として指定した場合、ハンドル結果を確認する。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleWherePK() {

        GEntityUpdate entityUpdate = new GEntityUpdateImpl();
        entityUpdate.init(new GEntityImpl("updateEntity"), "");

        entityUpdate.wherePK();

        GUpdate2CodeWhereParamsHandler handle = new GUpdate2CodeWhereParamsHandler();
        Assert.assertEquals("", handle.handle(entityUpdate, null).getApiCode());
    }

    /**
     * {@link GUpdate2CodeWhereParamsHandler#handle(GEntityUpdate, GSqlStatement)} のテスト.<br>
     * <br>
     * エンティティにユニークキーを検索条件として指定した場合、ハンドル結果を確認する。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleWhereUK() {

        GEntityUpdate entityUpdate = new GEntityUpdateImpl();
        entityUpdate.init(new GEntityImpl("updateEntity"), "");

        entityUpdate.whereUK("itemNAKey2");

        GUpdate2CodeWhereParamsHandler handle = new GUpdate2CodeWhereParamsHandler();
        Assert.assertEquals("", handle.handle(entityUpdate, null).getApiCode());
    }
}