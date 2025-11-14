package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler;

import jp.co.kccs.greenearth.xform.code.jdbc.core.GLikeType;
import net.sf.jsqlparser.JSQLParserException;
import net.sf.jsqlparser.expression.operators.relational.LikeExpression;
import net.sf.jsqlparser.parser.CCJSqlParserUtil;
import net.sf.jsqlparser.statement.select.PlainSelect;
import org.junit.Assert;
import org.junit.Test;


/**
 * {@link jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.GLikeExpression}のテストケース.<br>
 *
 * @create GEF_NEXT_DATE
 * @author KCSS yangfeng
 * @since GEF_NEXT_VERSION
 */
public class GLikeExpressionTest {
    /**
     * {@link GLikeExpression#toString()} のテスト.<br>
     * <br>
     * SQL文（"Escape"ではない場合）により、GLikeExpressionの返却される結果を確認する。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testToString_LikeNoEscape()  throws JSQLParserException {

        String sql = "SELECT geframe.TestTable.ID FROM geframe.TestTable " +
                "WHERE geframe.TestTable.name LIKE ?";

        PlainSelect parse = (PlainSelect)CCJSqlParserUtil.parse(sql);
        LikeExpression expression = (LikeExpression)parse.getWhere();

        GLikeExpression gLikeExpression = new GLikeExpression(GLikeType.LIKE_PART, expression);

        Assert.assertEquals("geframe.TestTable.name LIKE $CONCAT('%', $CONCAT(?, '%'))", gLikeExpression.toString());

    }
    /**
     * {@link GLikeExpression#toString()} のテスト.<br>
     * <br>
     * SQL文（"Escape"の場合）により、GLikeExpressionの返却される結果を確認する。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testToString_LikeEscape()  throws JSQLParserException {

        String sql = "SELECT geframe.TestTable.ID FROM geframe.TestTable " +
                "WHERE geframe.TestTable.name LIKE ? ESCAPE'/' ";

        PlainSelect parse = (PlainSelect) CCJSqlParserUtil.parse(sql);
        LikeExpression expression = (LikeExpression) parse.getWhere();

        GLikeExpression gLikeExpression = new GLikeExpression(GLikeType.LIKE_PART, expression);

        Assert.assertEquals("geframe.TestTable.name LIKE $CONCAT('%', $CONCAT(?, '%')) ESCAPE '/'", gLikeExpression.toString());
    }

    /**
     * {@link GLikeExpression#toString()} のテスト.<br>
     * <br>
     * SQL文（"NOT"&"SIMILAR TO"&"BINARY"の場合）により、GLikeExpressionの返却される結果を確認する。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testToString_Other()  throws JSQLParserException {

        String sql = "SELECT geframe.TestTable.ID FROM geframe.TestTable " +
                "WHERE geframe.TestTable.name NOT SIMILAR TO ? ";

        PlainSelect parse = (PlainSelect) CCJSqlParserUtil.parse(sql);
        LikeExpression expression = (LikeExpression) parse.getWhere();

        GLikeExpression gLikeExpression = new GLikeExpression(GLikeType.LIKE_SUFFIX, expression);
        expression.setUseBinary(true);

        Assert.assertEquals("geframe.TestTable.name NOT SIMILAR TO BINARY $CONCAT('%', ?)", gLikeExpression.toString());
    }

}