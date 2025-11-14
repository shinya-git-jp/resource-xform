package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler;

import jp.co.kccs.greenearth.xform.code.jdbc.core.GTrimType;
import net.sf.jsqlparser.JSQLParserException;
import net.sf.jsqlparser.expression.Expression;
import net.sf.jsqlparser.parser.CCJSqlParserUtil;
import net.sf.jsqlparser.statement.select.PlainSelect;
import org.junit.Assert;
import org.junit.Test;

/**
 * {@link jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.GTrimFunction}のテストケース.<br>
 *
 * @create GEF_NEXT_DATE
 * @author KCSS yangfeng
 * @since GEF_NEXT_VERSION
 */
public class GTrimFunctionTest  {
    /**
     * {@link GTrimFunction#toString()} のテスト.<br>
     * <br>
     * trimTypeがNULLの場合、toString()内容を確認すること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testToString_trimTypeIsNull()  throws JSQLParserException {

        String sql = "SELECT geframe.TestTable.ID FROM geframe.TestTable " +
                "WHERE geframe.TestTable.name LIKE ?";

        PlainSelect parse = (PlainSelect) CCJSqlParserUtil.parse(sql);
        Expression expression = parse.getWhere();

        GTrimFunction gTimFunction = new GTrimFunction(expression);

        Assert.assertEquals("$geframe.TestTable.name LIKE ?", gTimFunction.toString());

    }

    /**
     * {@link GTrimFunction#toString()} のテスト.<br>
     * <br>
     * trimTypeがNULLではない場合、toString()内容を確認すること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testToString__trimTypeIsNotNull()  throws JSQLParserException {

        String sql = "SELECT geframe.TestTable.ID FROM geframe.TestTable " +
                "WHERE geframe.TestTable.name LIKE ?";

        PlainSelect parse = (PlainSelect) CCJSqlParserUtil.parse(sql);
        Expression expression = parse.getWhere();

        GTrimFunction gTimFunction = new GTrimFunction(expression, GTrimType.LEFT);

        Assert.assertEquals("$LTRIM(geframe.TestTable.name LIKE ?)", gTimFunction.toString());

    }
}