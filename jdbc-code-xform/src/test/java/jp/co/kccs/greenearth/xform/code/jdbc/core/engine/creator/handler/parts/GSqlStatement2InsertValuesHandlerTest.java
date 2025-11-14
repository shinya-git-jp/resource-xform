package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts;

import jp.co.kccs.greenearth.commons.collection.GListMap;
import jp.co.kccs.greenearth.commons.collection.GListMapImpl;
import jp.co.kccs.greenearth.framework.jdbc.GAssembledFactorExpression;
import jp.co.kccs.greenearth.framework.jdbc.GRecord;
import jp.co.kccs.greenearth.framework.jdbc.entity.GEntityInsert;
import jp.co.kccs.greenearth.framework.jdbc.GStringExpression;
import jp.co.kccs.greenearth.framework.jdbc.entity.*;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GColumn;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GEntity;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GCompoundApiImpl;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GTerminatorApi;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GWhereApi;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GJSqlParserStatement;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GSqlStatement;
import jp.co.kccs.greenearth.xform.code.jdbc.core.metadata.GXFormScriptMetadata;
import jp.co.kccs.greenearth.xform.code.jdbc.core.metadata.GXFormScriptMetadataImpl;
import net.sf.jsqlparser.JSQLParserException;
import net.sf.jsqlparser.parser.CCJSqlParserUtil;
import org.junit.Assert;
import org.junit.Test;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static jp.co.kccs.greenearth.framework.jdbc.GQueryAssistants.*;
import static jp.co.kccs.greenearth.xform.code.jdbc.core.util.GJdbcToolsUtil.convertExpressionFactorToString;

/**
 * {@link jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts.GSqlStatement2InsertValuesHandler}のテストケース.<br>
 *
 * @create GEF_NEXT_DATE
 * @author KCSS yangfeng
 * @since GEF_NEXT_VERSION
 */
public class GSqlStatement2InsertValuesHandlerTest {
    /**
     * {@link GSqlStatement2InsertValuesHandler#handle(GEntityInsert, GSqlStatement)} のテスト.<br>
     * <br>
     * ApiTypeが「EXECUTE_BATCH」で指定した場合、返却されるGEntityInsertに
     * targetRecordListを確認すること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandle_executeBatch() throws JSQLParserException {

        GEntityInsert entityInsert = insert("TestInsertTable");
        GSqlStatement2InsertValuesHandler handle = new GSqlStatement2InsertValuesHandler();

        String sql = "INSERT INTO geframe.TestInsertTable(objectID,ID,name,testText) " +
                "VALUES(?, ?, ?, ?)";
        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));
        statement.setApiType(new GCompoundApiImpl(GTerminatorApi.EXECUTE_BATCH, GWhereApi.WHERE));

        handle.handle(entityInsert, statement);

        List<GRecord> records = entityInsert.getTargetRecordList();
        Assert.assertEquals(1, records.size());
        Assert.assertEquals(4, records.get(0).getVariants().size());
        Assert.assertTrue(records.get(0).getVariants().containsKey("objectID"));
        Assert.assertTrue(records.get(0).getVariants().containsKey("ID"));
        Assert.assertTrue(records.get(0).getVariants().containsKey("name"));
        Assert.assertTrue(records.get(0).getVariants().containsKey("testText"));
    }

    /**
     * {@link GSqlStatement2InsertValuesHandler#handle(GEntityInsert, GSqlStatement)} のテスト.<br>
     * <br>
     * ApiTypeが「EXECUTE_LIST」で指定した場合、返却されるGEntityInsertに
     * targetRecordListを確認すること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandle_executeList() throws JSQLParserException {

        GEntityInsert entityInsert = insert("TestInsertTable");
        GSqlStatement2InsertValuesHandler handle = new GSqlStatement2InsertValuesHandler();

        String sql = "INSERT INTO geframe.TestInsertTable(objectID,ID,name,testText) " +
                "VALUES(?, ?, ?, ?)";
        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));
        statement.setApiType(new GCompoundApiImpl(GTerminatorApi.EXECUTE_LIST, GWhereApi.WHERE));

        handle.handle(entityInsert, statement);

        List<GRecord> records = entityInsert.getTargetRecordList();
        Assert.assertEquals(1, records.size());
        Assert.assertEquals(4, records.get(0).getVariants().size());
        Assert.assertTrue(records.get(0).getVariants().containsKey("objectID"));
        Assert.assertTrue(records.get(0).getVariants().containsKey("ID"));
        Assert.assertTrue(records.get(0).getVariants().containsKey("name"));
        Assert.assertTrue(records.get(0).getVariants().containsKey("testText"));
    }

    /**
     * {@link GSqlStatement2InsertValuesHandler#handle(GEntityInsert, GSqlStatement)} のテスト.<br>
     * <br>
     * ApiTypeが「EXECUTE」で指定した場合、返却されるGEntityInsertに
     * targetRecordを確認すること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandle_execute() throws JSQLParserException {

        GEntityInsert entityInsert = insert("TestInsertTable");
        GSqlStatement2InsertValuesHandler handle = new GSqlStatement2InsertValuesHandler();

        String sql = "INSERT INTO geframe.TestInsertTable(objectID,ID,name,testText) " +
                "VALUES(?, ?, ?, ?)";
        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));
        statement.setApiType(new GCompoundApiImpl(GTerminatorApi.EXECUTE, GWhereApi.WHERE));

        handle.handle(entityInsert, statement);

        GRecord record = entityInsert.getTargetRecord();
        Assert.assertEquals(4, record.getVariants().size());
        Assert.assertTrue(record.getVariants().containsKey("objectID"));
        Assert.assertTrue(record.getVariants().containsKey("ID"));
        Assert.assertTrue(record.getVariants().containsKey("name"));
        Assert.assertTrue(record.getVariants().containsKey("testText"));
    }

    /**
     * {@link GSqlStatement2InsertValuesHandler#handle(GEntityInsert, GSqlStatement)} のテスト.<br>
     * <br>
     * ApiTypeが「EXECUTE」で指定した場合、返却されるGEntityInsertに
     * targetRecordを確認すること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandle_ParenthesedSelect() throws JSQLParserException {

        GEntityInsert entityInsert = insert("TestInsertTable");
        GSqlStatement2InsertValuesHandler handle = new GSqlStatement2InsertValuesHandler();

        // TODO: [課題整理No.7]insert into test values(select test,test2 from table)SQLに文法問題がある
        String sql = "INSERT INTO geframe.TestInsertTable VALUES (" +
                "SELECT TestJoinTable.objectID,TestJoinTable.ID,TestJoinTable.name,TestJoinTable.testText " +
                "FROM geframe.TestJoinTable TestJoinTable " +
                "INNER JOIN geframe.TestTable TestTable ON TestJoinTable.name=TestTable.name " +
                "WHERE TestJoinTable.updatedDT = ? GROUP BY TestJoinTable.name ORDER BY TestJoinTable.ID)";

        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));
        GXFormScriptMetadata.WhereColumnAttribute whereColumnAttribute = new GXFormScriptMetadataImpl.WhereColumnAttributeImpl();
        whereColumnAttribute.setOptional(true);

        GListMap<GColumn, GXFormScriptMetadata.WhereColumnAttribute> columns = new GListMapImpl<>();

        GXFormScriptMetadata jdbcMetadata = new GXFormScriptMetadataImpl();
        jdbcMetadata.setWhereColumns(columns);

        Map<String, GEntity> entitys = new HashMap<>();
        GEntitySelect entitySelect = select("TestJoinTable");
        entitys.put("TestJoinTable", entitySelect.getEntity());
        jdbcMetadata.setEntities(entitys);
        statement.setMetadata(jdbcMetadata);

        handle.handle(entityInsert, statement);

        GEntitySelect select = ((GXFormEntitySelect) ((GXFormEntityInsert)entityInsert).getSelect()).getEntitySelect();

        Assert.assertEquals(GAssembledFactorExpression.class, select.getWhereExpression().getClass());

        GAssembledFactorExpression expression = (GAssembledFactorExpression) select.getWhereExpression();
        Assert.assertEquals("$(\"TestJoinTable.updatedDT = ?\")", convertExpressionFactorToString((expression).getRootFactor(), 0, null));

        Assert.assertEquals(1, select.getJoinList().size());
        GExpressionJoinData joinData = (GExpressionJoinData) select.getJoinList().get(0);
        Assert.assertEquals(GJoinData.JoinType.INNER_JOIN, joinData.getJoinType());
        Assert.assertEquals("TestTable", joinData.getJoinEntity().getName());
        Assert.assertEquals("TestJoinTable.name = TestTable.name",
                ((GAssembledFactorExpression)joinData.getExpression()).getRootFactor().getCondition());

        GSelectColumnList selectColumns = select.getSelectColumns();
        Assert.assertEquals(4, selectColumns.size());
        Assert.assertTrue(selectColumns.containsKey("TestJoinTable.objectID"));
        Assert.assertTrue(selectColumns.containsKey("TestJoinTable.ID"));
        Assert.assertTrue(selectColumns.containsKey("TestJoinTable.name"));
        Assert.assertTrue(selectColumns.containsKey("TestJoinTable.testText"));

        List<GSelectColumn> groupColumns = select.getGroupColumns();
        Assert.assertEquals(1, groupColumns.size());
        Assert.assertEquals("name",groupColumns.get(0).getColumn().getName());

        List<GSelectColumn> orderColumns = select.getOrderColumns();
        Assert.assertEquals(1, orderColumns.size());
        Assert.assertEquals("ID", orderColumns.get(0).getColumn().getName());
        Assert.assertEquals(GSelectColumn.OrderType.ASC, orderColumns.get(0).getOrderType());

    }
}