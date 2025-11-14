package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts;

import jp.co.kccs.greenearth.framework.jdbc.GRecord;
import jp.co.kccs.greenearth.framework.jdbc.entity.GEntityUpdate;
import jp.co.kccs.greenearth.framework.jdbc.entity.GEntityUpdateImpl;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GEntityImpl;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GCompoundApiImpl;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GTerminatorApi;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GWhereApi;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GJSqlParserStatement;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GSqlStatement;
import net.sf.jsqlparser.JSQLParserException;
import net.sf.jsqlparser.parser.CCJSqlParserUtil;
import org.junit.Assert;
import org.junit.Test;

import java.util.List;

/**
 * {@link jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts.GSqlStatement2UpdateSetHandler}のテストケース.<br>
 *
 * @create GEF_NEXT_DATE
 * @author KCSS yangfeng
 * @since GEF_NEXT_VERSION
 */
public class GSqlStatement2UpdateSetHandlerTest {

    /**
     * {@link GSqlStatement2UpdateSetHandler#handle(GEntityUpdate, GSqlStatement)} のテスト.<br>
     * <br>
     * ApiTypeが「EXECUTE_LIST」の場合、返却されるGEntityUpdateのtargetRecordListに、
     * sqlにセットされた更新項目を確認する。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleUpdate_executeList() throws JSQLParserException {

        GEntityUpdate entityUpdate = new GEntityUpdateImpl();
        entityUpdate.init(new GEntityImpl("updateEntity"), "");

        String sql = "UPDATE geframe.TestTable TestTable " +
                "SET TestTable.name = ?,TestTable.updatedDT = ? WHERE ( TestTable.ID=? )";

        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));
        statement.setApiType(new GCompoundApiImpl(GTerminatorApi.EXECUTE_LIST, GWhereApi.WHERE));

        GSqlStatement2UpdateSetHandler handle = new GSqlStatement2UpdateSetHandler();
        handle.handle(entityUpdate, statement);

        List<GRecord> records = entityUpdate.getTargetRecordList();
        Assert.assertEquals(1, records.size());
        Assert.assertEquals(2, records.get(0).getVariants().size());
        Assert.assertTrue(records.get(0).getVariants().containsKey("name"));
        Assert.assertTrue(records.get(0).getVariants().containsKey("updatedDT"));

    }

    /**
     * {@link GSqlStatement2UpdateSetHandler#handle(GEntityUpdate, GSqlStatement)} のテスト.<br>
     * <br>
     * ApiTypeが「EXECUTE_BATCH」の場合、返却されるGEntityUpdateのtargetRecordListに、
     * sqlにセットされた更新項目を確認する。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleUpdate_executeBatch() throws JSQLParserException {

        GEntityUpdate entityUpdate = new GEntityUpdateImpl();
        entityUpdate.init(new GEntityImpl("updateEntity"), "");

        String sql = "UPDATE geframe.TestTable TestTable " +
                "SET TestTable.name = ?,TestTable.updatedDT = ? WHERE ( TestTable.ID=? )";

        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));
        statement.setApiType(new GCompoundApiImpl(GTerminatorApi.EXECUTE_BATCH, GWhereApi.WHERE));

        GSqlStatement2UpdateSetHandler handle = new GSqlStatement2UpdateSetHandler();
        handle.handle(entityUpdate, statement);

        List<GRecord> records = entityUpdate.getTargetRecordList();
        Assert.assertEquals(1, records.size());
        Assert.assertEquals(2, records.get(0).getVariants().size());
        Assert.assertTrue(records.get(0).getVariants().containsKey("name"));
        Assert.assertTrue(records.get(0).getVariants().containsKey("updatedDT"));

    }

    /**
     * {@link GSqlStatement2UpdateSetHandler#handle(GEntityUpdate, GSqlStatement)} のテスト.<br>
     * <br>
     * ApiTypeが「EXECUTE_BATCH」の場合、返却されるGEntityUpdateのtargetRecordListに、
     * sqlにセットされた更新項目を確認する。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleUpdate_execute() throws JSQLParserException {

        GEntityUpdate entityUpdate = new GEntityUpdateImpl();
        entityUpdate.init(new GEntityImpl("updateEntity"), "");

        String sql = "UPDATE geframe.TestTable TestTable " +
                "SET TestTable.name = ?,TestTable.updatedDT = ? WHERE ( TestTable.ID=? )";

        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));
        statement.setApiType(new GCompoundApiImpl(GTerminatorApi.EXECUTE, GWhereApi.WHERE));

        GSqlStatement2UpdateSetHandler handle = new GSqlStatement2UpdateSetHandler();
        handle.handle(entityUpdate, statement);

        GRecord record = entityUpdate.getTargetRecord();
        Assert.assertEquals(2, record.getVariants().size());
        Assert.assertTrue(record.getVariants().containsKey("name"));
        Assert.assertTrue(record.getVariants().containsKey("updatedDT"));

    }
}