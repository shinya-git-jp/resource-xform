package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts;

import jp.co.kccs.greenearth.framework.jdbc.entity.GEntitySelect;
import jp.co.kccs.greenearth.framework.jdbc.entity.GEntitySelectImpl;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GEntityImpl;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GApiType;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GJSqlParserStatement;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GSqlStatement;
import junit.framework.TestCase;
import net.sf.jsqlparser.JSQLParserException;
import net.sf.jsqlparser.parser.CCJSqlParserUtil;
import org.junit.Assert;
import org.junit.Test;

import static jp.co.kccs.greenearth.framework.jdbc.GQueryAssistants.insert;
import static jp.co.kccs.greenearth.framework.jdbc.GQueryAssistants.select;

/**
 * {@link jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts.GSqlStatement2SelectDistinctHandler}のテストケース.<br>
 *
 * @create GEF_NEXT_DATE
 * @author KCSS yangfeng
 * @since GEF_NEXT_VERSION
 */
public class GSqlStatement2SelectDistinctHandlerTest {
    /**
     * {@link GSqlStatement2SelectDistinctHandler#handle(GEntitySelect, GSqlStatement)} のテスト.<br>
     * <br>
     * ApiTypeが「EXECUTE_BATCH」で指定した場合、返却されるGEntitySelectに
     * targetRecordListを確認すること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleDistinct() throws JSQLParserException {

        GEntitySelect entitySelect = new GEntitySelectImpl();
        entitySelect.init(new GEntityImpl("TestTable"), "");

        String sql = "SELECT DISTINCT geframe.TestTable.name FROM geframe.TestTable";
        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));

        GSqlStatement2SelectDistinctHandler handle = new GSqlStatement2SelectDistinctHandler();
        handle.handle(entitySelect, statement);
        Assert.assertTrue(handle.handle(entitySelect, statement).isDistinct());
    }

    /**
     * {@link GSqlStatement2SelectDistinctHandler#handle(GEntitySelect, GSqlStatement)} のテスト.<br>
     * <br>
     * ApiTypeが「EXECUTE_BATCH」で指定した場合、返却されるGEntitySelectに
     * targetRecordListを確認すること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleNoDistinct() throws JSQLParserException {

        GEntitySelect entitySelect = new GEntitySelectImpl();
        entitySelect.init(new GEntityImpl("TestTable"), "");

        String sql = "SELECT geframe.TestTable.name FROM geframe.TestTable";
        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));

        GSqlStatement2SelectDistinctHandler handle = new GSqlStatement2SelectDistinctHandler();
        handle.handle(entitySelect, statement);
        Assert.assertFalse(handle.handle(entitySelect, statement).isDistinct());
    }
}