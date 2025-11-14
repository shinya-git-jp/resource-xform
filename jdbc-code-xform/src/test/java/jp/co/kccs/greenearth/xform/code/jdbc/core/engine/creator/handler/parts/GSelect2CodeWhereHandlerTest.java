package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts;

import jp.co.kccs.greenearth.framework.jdbc.entity.GEntitySelect;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GEntity;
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
 * {@link jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts.GSelect2CodeWhereHandler}のテストケース.<br>
 *
 * @create GEF_NEXT_DATE
 * @author KCSS yangfeng
 * @since GEF_NEXT_VERSION
 */

public class GSelect2CodeWhereHandlerTest {
    /**
     * {@link GSelect2CodeWhereHandler#handle(GEntitySelect, GSqlStatement)} のテスト.<br>
     * <br>
     * エンティティに検索条件が未指定の場合、ハンドル結果を確認する。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleNoWhere() {

        GEntitySelect entitySelect = select("TestTable");

        GSelect2CodeWhereHandler handle = new GSelect2CodeWhereHandler();
        Assert.assertEquals("", handle.handle(entitySelect, null).getApiCode());
    }

    /**
     * {@link GSelect2CodeWhereHandler#handle(GEntitySelect, GSqlStatement)} のテスト.<br>
     * <br>
     * エンティティに任意の検索条件を指定した場合、ハンドル結果を確認する。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleWhereExp() {
        GEntitySelect entitySelect = select("TestTable")
                .where(exp($("#name = ?"), "name"));

        GSelect2CodeWhereHandler handle = new GSelect2CodeWhereHandler();
        Assert.assertEquals(".where(exp($(\"#name = ?\"), whereParams))",
                handle.handle(entitySelect, null).getApiCode());
    }

    /**
     * {@link GSelect2CodeWhereHandler#handle(GEntitySelect, GSqlStatement)} のテスト.<br>
     * <br>
     * エンティティに主キーを検索条件として指定した場合、ハンドル結果を確認する。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleWherePK() {
        GEntitySelect entitySelect = select("TestTable").wherePK("objectID", "ID");

        GSelect2CodeWhereHandler handle = new GSelect2CodeWhereHandler();
        Assert.assertEquals(".wherePK(whereParams)", handle.handle(entitySelect, null).getApiCode());
    }

    /**
     * {@link GSelect2CodeWhereHandler#handle(GEntitySelect, GSqlStatement)} のテスト.<br>
     * <br>
     * エンティティにユニークキーを検索条件として指定した場合、ハンドル結果を確認する。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleWhereUK() throws JSQLParserException {
        GEntitySelect entitySelect = select("TestTable").whereUK("objectID");

        String sql = "SELECT geframe.TestTable.name FROM geframe.TestTable TestTable " ;
        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));

        Map<String, GEntity> entitys = new HashMap<>();
        entitys.put("TestTable", entitySelect.getEntity());

        GXFormScriptMetadata jdbcMetadata = new GXFormScriptMetadataImpl();
        jdbcMetadata.setEntities(entitys);
        statement.setMetadata(jdbcMetadata);

        GSelect2CodeWhereHandler handle = new GSelect2CodeWhereHandler();
        Assert.assertEquals(".whereUK(\"itemNAKey\", whereParams)" + System.lineSeparator() +
                        "//.whereUK(\"itemNAKey2\", whereParams)",
                handle.handle(entitySelect, statement).getApiCode());
    }
}