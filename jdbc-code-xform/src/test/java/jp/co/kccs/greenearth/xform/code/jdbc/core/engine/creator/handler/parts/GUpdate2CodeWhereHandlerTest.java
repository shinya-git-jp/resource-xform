package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts;


import jp.co.kccs.greenearth.framework.jdbc.entity.GEntityUpdate;
import jp.co.kccs.greenearth.framework.jdbc.entity.GEntityUpdateImpl;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GEntity;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GEntityImpl;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GJSqlParserStatement;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GSqlStatement;
import jp.co.kccs.greenearth.xform.code.jdbc.core.metadata.GXFormScriptMetadata;
import jp.co.kccs.greenearth.xform.code.jdbc.core.metadata.GXFormScriptMetadataImpl;
import net.sf.jsqlparser.JSQLParserException;
import net.sf.jsqlparser.parser.CCJSqlParserUtil;
import org.junit.Assert;
import org.junit.Test;

import java.util.HashMap;
import java.util.Map;

import static jp.co.kccs.greenearth.framework.jdbc.GQueryAssistants.*;

/**
 * {@link jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts.GUpdate2CodeWhereHandler}のテストケース.<br>
 *
 * @create GEF_NEXT_DATE
 * @author KCSS yangfeng
 * @since GEF_NEXT_VERSION
 */
public class GUpdate2CodeWhereHandlerTest{
    /**
     * {@link GUpdate2CodeWhereHandler#handle(GEntityUpdate, GSqlStatement)} のテスト.<br>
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

        GUpdate2CodeWhereHandler handle = new GUpdate2CodeWhereHandler();
        Assert.assertEquals("", handle.handle(entityUpdate, null).getApiCode());
    }

    /**
     * {@link GUpdate2CodeWhereHandler#handle(GEntityUpdate, GSqlStatement)} のテスト.<br>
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

        entityUpdate.where(exp($("#CompanyCode = [?]"), new Object[]{"companyCode"}));

        GUpdate2CodeWhereHandler handle = new GUpdate2CodeWhereHandler();
        Assert.assertEquals(".where(exp($(\"#CompanyCode = [?]\"), whereParams))",
                handle.handle(entityUpdate, null).getApiCode());
    }

    /**
     * {@link GUpdate2CodeWhereHandler#handle(GEntityUpdate, GSqlStatement)} のテスト.<br>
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

        GUpdate2CodeWhereHandler handle = new GUpdate2CodeWhereHandler();
        Assert.assertEquals(".wherePK()", handle.handle(entityUpdate, null).getApiCode());
    }

    /**
     * {@link GUpdate2CodeWhereHandler#handle(GEntityUpdate, GSqlStatement)} のテスト.<br>
     * <br>
     * エンティティにユニークキーを検索条件として指定した場合、ハンドル結果を確認する。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleWhereUK() throws JSQLParserException {

        GEntityUpdate entityUpdate = update("TestUtilTable").whereUK("itemNAKey2");

        String sql = "UPDATE geframe.TestUtilTable TestUtilTable " +
                "SET TestUtilTable.testChar = ? WHERE ( TestUtilTable.objectID = ? AND TestUtilTable.name = ? )";

        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));

        GXFormScriptMetadata jdbcMetadata = new GXFormScriptMetadataImpl();
        Map<String, GEntity> entitys = new HashMap<>();
        entitys.put("TestUtilTable", entityUpdate.getEntity());
        jdbcMetadata.setEntities(entitys);
        statement.setMetadata(jdbcMetadata);

        GUpdate2CodeWhereHandler handle = new GUpdate2CodeWhereHandler();
        Assert.assertEquals(".whereUK(\"itemNAKey\")" + System.lineSeparator() +
                        "//.whereUK(\"itemNAKey2\")",
                handle.handle(entityUpdate, statement).getApiCode());
    }

}