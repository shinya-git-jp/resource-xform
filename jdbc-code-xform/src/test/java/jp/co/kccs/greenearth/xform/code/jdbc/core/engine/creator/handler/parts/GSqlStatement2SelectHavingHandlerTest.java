package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts;

import jp.co.kccs.greenearth.framework.jdbc.GAssembledFactorExpression;
import jp.co.kccs.greenearth.framework.jdbc.GStringExpression;
import jp.co.kccs.greenearth.framework.jdbc.entity.*;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GJSqlParserStatement;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GSqlStatement;
import net.sf.jsqlparser.JSQLParserException;
import net.sf.jsqlparser.parser.CCJSqlParserUtil;
import org.junit.Assert;
import org.junit.Test;

import static jp.co.kccs.greenearth.xform.code.jdbc.core.util.GJdbcToolsUtil.convertExpressionFactorToString;


/**
 * {@link jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts.GSqlStatement2SelectHavingHandler}のテストケース.<br>
 *
 * @create GEF_NEXT_DATE
 * @author KCSS yangfeng
 * @since GEF_NEXT_VERSION
 */
public class GSqlStatement2SelectHavingHandlerTest {
    /**
     * {@link GSqlStatement2SelectHavingHandler#handle(GEntitySelect, GSqlStatement)} のテスト.<br>
     * <br>
     * sql文にhavingを指定していない場合、GEntitySelectにhavingの項目（空白）を確認すること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleNoHaving() throws JSQLParserException {

        GEntitySelect entitySelect = new GEntitySelectImpl();

        String sql = "SELECT geframe.TestJoinTable.name, geframe.TestJoinTable.registeredDT FROM geframe.TestJoinTable " +
                "GROUP BY geframe.TestJoinTable.name;";
        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));

        GSqlStatement2SelectHavingHandler handle = new GSqlStatement2SelectHavingHandler();
        entitySelect = handle.handle(entitySelect, statement);

        Assert.assertEquals(null, entitySelect.getHavingExpression());

    }

    /**
     * {@link GSqlStatement2SelectHavingHandler#handle(GEntitySelect, GSqlStatement)} のテスト.<br>
     * <br>
     * sql文にhavingを指定した場合、GEntitySelectにhavingの項目を確認すること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleHaving() throws JSQLParserException {

        GEntitySelect entitySelect = new GEntitySelectImpl();

        String sql = "SELECT geframe.TestJoinTable.name, geframe.TestJoinTable.registeredDT FROM geframe.TestJoinTable " +
                "GROUP BY geframe.TestJoinTable.name HAVING geframe.TestJoinTable.name > 'name5';";
        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));

        GSqlStatement2SelectHavingHandler handle = new GSqlStatement2SelectHavingHandler();
        entitySelect = handle.handle(entitySelect, statement);

        Assert.assertEquals(GAssembledFactorExpression.class, entitySelect.getHavingExpression().getClass());

        GAssembledFactorExpression expression = (GAssembledFactorExpression)entitySelect.getHavingExpression();

        Assert.assertEquals("$(\"TestJoinTable.name > 'name5'\")", convertExpressionFactorToString((expression).getRootFactor(), 0, null));

    }
}