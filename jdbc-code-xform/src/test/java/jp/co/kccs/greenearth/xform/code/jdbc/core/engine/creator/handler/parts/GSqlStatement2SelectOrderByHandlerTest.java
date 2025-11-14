package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts;

import jp.co.kccs.greenearth.framework.jdbc.entity.GEntitySelect;
import jp.co.kccs.greenearth.framework.jdbc.entity.GSelectColumn;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GJSqlParserStatement;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GSqlStatement;
import net.sf.jsqlparser.JSQLParserException;
import net.sf.jsqlparser.parser.CCJSqlParserUtil;
import org.junit.Assert;
import org.junit.Test;

import java.util.List;

import static jp.co.kccs.greenearth.framework.jdbc.GQueryAssistants.select;

/**
 * {@link jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts.GSqlStatement2SelectOrderByHandler}のテストケース.<br>
 *
 * @create GEF_NEXT_DATE
 * @author KCSS yangfeng
 * @since GEF_NEXT_VERSION
 */
public class GSqlStatement2SelectOrderByHandlerTest {

    /**
     * {@link GSqlStatement2SelectOrderByHandler#handle(GEntitySelect, GSqlStatement)} のテスト.<br>
     * <br>
     * ORDER BYを設定した場合、GEntitySelectにORDER BY内容を確認すること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleOrderby() throws JSQLParserException {

        GEntitySelect entitySelect = select("TestJoinTable");
        Assert.assertEquals(0, entitySelect.getOrderColumns().size());

        String sql = "SELECT TestJoinTable.testFloat FROM geframe.TestJoinTable TestJoinTable ORDER BY TestJoinTable.ID, YEAR(TestJoinTable.updatedDT).updatedDT DESC";

        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));

        GSqlStatement2SelectOrderByHandler handle = new GSqlStatement2SelectOrderByHandler();
        handle.handle(entitySelect, statement);

        List<GSelectColumn> orderColumns = entitySelect.getOrderColumns();
        Assert.assertEquals(2, orderColumns.size());
        Assert.assertEquals("ID", orderColumns.get(0).getColumn().getName());
        Assert.assertEquals(GSelectColumn.OrderType.ASC, orderColumns.get(0).getOrderType());

        Assert.assertEquals("updatedDT", orderColumns.get(1).getColumn().getName());
        Assert.assertEquals(GSelectColumn.OrderType.DESC, orderColumns.get(1).getOrderType());

    }

    /**
     * {@link GSqlStatement2SelectOrderByHandler#handle(GEntitySelect, GSqlStatement)} のテスト.<br>
     * <br>
     * ORDER BYを設定していない場合、GEntitySelectにORDER BY内容（空白）を確認すること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleNoOrderby() throws JSQLParserException {

        GEntitySelect entitySelect = select("TestJoinTable");
        Assert.assertEquals(0, entitySelect.getOrderColumns().size());

        String sql = "SELECT TestJoinTable.testFloat FROM geframe.TestJoinTable TestJoinTable";

        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));

        GSqlStatement2SelectOrderByHandler handle = new GSqlStatement2SelectOrderByHandler();
        handle.handle(entitySelect, statement);

        List<GSelectColumn> orderColumns = entitySelect.getOrderColumns();
        Assert.assertEquals(0, orderColumns.size());

    }

}