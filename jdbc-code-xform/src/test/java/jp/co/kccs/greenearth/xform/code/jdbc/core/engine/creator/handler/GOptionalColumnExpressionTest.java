package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler;


import net.sf.jsqlparser.JSQLParserException;
import net.sf.jsqlparser.expression.Expression;
import net.sf.jsqlparser.parser.CCJSqlParserUtil;
import net.sf.jsqlparser.statement.select.PlainSelect;
import org.junit.Assert;
import org.junit.Test;

/**
 * {@link jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.GOptionalColumnExpression}のテストケース.<br>
 *
 * @create GEF_NEXT_DATE
 * @author KCSS yangfeng
 * @since GEF_NEXT_VERSION
 */
public class GOptionalColumnExpressionTest  {
    /**
     * {@link GOptionalColumnExpression#toString()} のテスト.<br>
     * <br>
     * toString()内容を確認すること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testToString()  throws JSQLParserException {

        String sql = "SELECT geframe.TestTable.ID FROM geframe.TestTable " +
                "WHERE geframe.TestTable.name LIKE ?";
        PlainSelect parse = (PlainSelect) CCJSqlParserUtil.parse(sql);
        Expression expression = parse.getWhere();

        GOptionalColumnExpression gOptionalColumnExpression = new GOptionalColumnExpression(expression);

        Assert.assertEquals("[geframe.TestTable.name LIKE ?]", gOptionalColumnExpression.toString());

    }
}