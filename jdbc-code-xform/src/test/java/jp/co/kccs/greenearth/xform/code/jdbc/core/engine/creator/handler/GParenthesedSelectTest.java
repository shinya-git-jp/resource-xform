package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler;


import jp.co.kccs.greenearth.framework.jdbc.GAssembledFactorExpression;
import jp.co.kccs.greenearth.framework.jdbc.GStringExpression;
import jp.co.kccs.greenearth.framework.jdbc.entity.*;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GJSqlParserStatement;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GSqlStatement;
import net.sf.jsqlparser.JSQLParserException;
import net.sf.jsqlparser.expression.operators.relational.EqualsTo;
import net.sf.jsqlparser.parser.CCJSqlParserUtil;
import net.sf.jsqlparser.statement.select.ParenthesedSelect;
import net.sf.jsqlparser.statement.select.PlainSelect;
import org.junit.Assert;
import org.junit.Test;


import static jp.co.kccs.greenearth.framework.jdbc.GQueryAssistants.select;
import static jp.co.kccs.greenearth.xform.code.jdbc.core.util.GJdbcToolsUtil.convertExpressionFactorToString;

/**
 * {@link jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.GParenthesedSelect}のテストケース.<br>
 *
 * @create GEF_NEXT_DATE
 * @author KCSS yangfeng
 * @since GEF_NEXT_VERSION
 */
public class GParenthesedSelectTest {
    /**
     * {@link GParenthesedSelect#getEntitySelect()} のテスト.<br>
     * <br>
     * ハンドルの結果を確認する。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testGetEntitySelect() throws JSQLParserException {

        GEntitySelect entitySelect = select("TestJoinTable");
        Assert.assertEquals(0, entitySelect.getJoinList().size());

        String sql = "SELECT TestJoinTable.testFloat FROM geframe.TestJoinTable TestJoinTable " +
                "WHERE TestJoinTable.ID = ( SELECT TestTable.ID FROM geframe.TestJoinTable TestTable WHERE TestTable.ID = ? )";

        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));

        PlainSelect plainSelect = (PlainSelect)statement.getStatement();
        EqualsTo where = (EqualsTo) plainSelect.getWhere();

        GParenthesedSelect gParenthesedSelect = new GParenthesedSelect((ParenthesedSelect) where.getRightExpression());
        GEntitySelect entitySelectReturn = gParenthesedSelect.getEntitySelect();

        Assert.assertEquals(GAssembledFactorExpression.class, entitySelectReturn.getWhereExpression().getClass());

        GAssembledFactorExpression expression = (GAssembledFactorExpression) entitySelectReturn.getWhereExpression();
        Assert.assertEquals("$(\"TestTable.ID = ?\")", convertExpressionFactorToString((expression).getRootFactor(), 0, null));

        Assert.assertEquals(0, entitySelectReturn.getOrderColumns().size());
        Assert.assertEquals(0, entitySelectReturn.getJoinList().size());
        Assert.assertEquals(0, entitySelectReturn.getGroupColumns().size());

        GSelectColumnList selectColumns = entitySelectReturn.getSelectColumns();
        Assert.assertEquals(1, selectColumns.size());
        Assert.assertTrue(selectColumns.containsKey("TestTable.ID"));

    }
}