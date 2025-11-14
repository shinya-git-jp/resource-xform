package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.sql;

import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GSqlStatement;
import net.sf.jsqlparser.statement.select.PlainSelect;
import org.junit.Assert;
import org.junit.Test;

/**
 * {@link jp.co.kccs.greenearth.xform.code.jdbc.core.engine.sql.GJSqlParser}のテストケース.<br>
 *
 * @create GEF_NEXT_DATE
 * @author KCSS yangfeng
 * @since GEF_NEXT_VERSION
 */
public class GJSqlParserTest {

    /**
     * {@link GJSqlParser#execute(String)}のテスト.<br>
     * <br>
     * 文法に問題ないSQL文をGSqlStatementに解析できることを確認する。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testExecute() {
        GJSqlParser gjSqlParser = new GJSqlParser();
        String sqlScript = "SELECT * FROM geframe.TestJoinTable";

        GSqlStatement gSqlStatement = gjSqlParser.execute(sqlScript);
        Assert.assertEquals(PlainSelect.class, gSqlStatement.getStatement().getClass());
        Assert.assertEquals("SELECT * FROM geframe.TestJoinTable", gSqlStatement.getStatement().toString());
    }

    /**
     * {@link GJSqlParser#execute(String)}のテスト.<br>
     * <br>
     * 文法に問題あるSQL文である場合、GSqlStatementにNULLのことを確認する。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testExecuteException() {
        GJSqlParser gjSqlParser = new GJSqlParser();
        String sqlScript = "SELECT ";

        GSqlStatement gSqlStatement = gjSqlParser.execute(sqlScript);
        Assert.assertEquals(null, gSqlStatement.getStatement());

    }
}