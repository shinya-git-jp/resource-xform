package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler;

import net.sf.jsqlparser.JSQLParserException;
import net.sf.jsqlparser.expression.Function;
import org.junit.Assert;
import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

/**
 * {@link jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.GFunction}のテストケース.<br>
 *
 * @create GEF_NEXT_DATE
 * @author KCSS yangfeng
 * @since GEF_NEXT_VERSION
 */
public class GFunctionTest  {
    /**
     * {@link GFunction#toString()} のテスト.<br>
     * <br>
     * エンティティ―を利用するdeleteのハンドルが返却されること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testToString()  throws JSQLParserException {

        Function function = new Function();

        function.setName("SUBSTRING");

        GFunction gFunction = new GFunction(function);

        Assert.assertEquals("$SUBSTRING()", gFunction.toString());

    }

    /**
     * {@link GFunction#toString()} のテスト.<br>
     * <br>
     * エンティティ―を利用するdeleteのハンドルが返却されること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testToString_List()  throws JSQLParserException {

        Function function = new Function();
        List<String> string = new ArrayList<>();

        string.add(0,"SUBSTRING");
        string.add(1,"LENGTH");
        string.add(2,"UPPER");

        function.setName(string);

        GFunction gFunction = new GFunction(function);

        Assert.assertEquals("SUBSTRING.LENGTH.UPPER()", gFunction.toString());

    }
}