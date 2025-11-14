package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler;


import jp.co.kccs.greenearth.commons.GFrameworkUtils;
import jp.co.kccs.greenearth.commons.collection.GListMap;
import jp.co.kccs.greenearth.commons.collection.GListMapImpl;
import jp.co.kccs.greenearth.framework.jdbc.GAssembledFactorExpression;
import jp.co.kccs.greenearth.framework.jdbc.GExpression;
import jp.co.kccs.greenearth.framework.jdbc.GExpressionFactor;
import jp.co.kccs.greenearth.framework.jdbc.GRecord;
import jp.co.kccs.greenearth.framework.jdbc.entity.GEntityDelete;
import jp.co.kccs.greenearth.framework.jdbc.entity.GPKWhereExpression;
import jp.co.kccs.greenearth.framework.jdbc.entity.GUKWhereExpression;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GColumn;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GEntity;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GEntityFactory;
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
import org.junit.Before;
import org.junit.Test;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static jp.co.kccs.greenearth.framework.jdbc.GQueryAssistants.*;
import static jp.co.kccs.greenearth.xform.code.jdbc.core.util.GJdbcToolsUtil.convertExpressionFactorToString;

/**
 * {@link jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.GSqlStatement2DeleteHandler}のテストケース.<br>
 *
 * @create GEF_NEXT_DATE
 * @author KCSS yangfeng
 * @since GEF_NEXT_VERSION
 */
public class GSqlStatement2DeleteHandlerTest {

    @Before
    public void setup() {
        GEntityFactory entityFactory = GFrameworkUtils.getComponent(GEntityFactory.class.getName());
        entityFactory.clearCache();
    }

    /**
     * {@link GSqlStatement2DeleteHandler#canHandle(GSqlStatement)} のテスト.<br>
     * <br>
     * DELETEのsql文で、canHandleの結果Trueが返却されること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testCanHandle()  throws JSQLParserException {

        String sql = "DELETE FROM geframe.TestTable WHERE geframe.TestTable.objectID = ? AND geframe.TestTable.ID = ?";
        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));

        GSqlStatement2DeleteHandler gDelete2CodeHandler = GFrameworkUtils.getComponent(GSqlStatement2DeleteHandler.class.getName());

        Assert.assertEquals(true, gDelete2CodeHandler.canHandle(statement));

    }

    /**
     * {@link GSqlStatement2DeleteHandler#canHandle(GSqlStatement)} のテスト.<br>
     * <br>
     * PKのWhere条件を設定して、ApiTypeが「EXECUTE_BATCH」で指定した場合、返却されるGEntityDeleteに
     * GPKWhereExpressionとtargetRecordListを確認すること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleWherePK()  throws JSQLParserException {

        GEntityDelete entityDelete = delete("TestTable");

        String sql = "DELETE FROM geframe.TestTable WHERE geframe.TestTable.objectID = ? AND geframe.TestTable.ID = ?";
        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));
        statement.setApiType(new GCompoundApiImpl(GTerminatorApi.EXECUTE_LIST, GWhereApi.WHERE_PK));

        GXFormScriptMetadata jdbcMetadata = new GXFormScriptMetadataImpl();
        Map<String, GEntity> entitys = new HashMap<>();
        entitys.put("TestTable", entityDelete.getEntity());
        jdbcMetadata.setEntities(entitys);
        statement.setMetadata(jdbcMetadata);

        GSqlStatement2DeleteHandler gDelete2CodeHandler = GFrameworkUtils.getComponent(GSqlStatement2DeleteHandler.class.getName());
        GEntityDelete entityDeleteReturn = gDelete2CodeHandler.handle(statement);

        Assert.assertEquals(GPKWhereExpression.class, entityDeleteReturn.getWhereExpression().getClass());

        GPKWhereExpression gpkWhereExpression = (GPKWhereExpression) entityDeleteReturn.getWhereExpression();
        Assert.assertEquals(true, gpkWhereExpression.isUseRecord());

        List<GRecord> records = entityDeleteReturn.getTargetRecordList();
        Assert.assertEquals(1, records.size());
        Assert.assertEquals(2, records.get(0).getVariants().size());
        Assert.assertTrue(records.get(0).getVariants().containsKey("objectID"));
        Assert.assertTrue(records.get(0).getVariants().containsKey("ID"));

    }

    /**
     * {@link GSqlStatement2DeleteHandler#canHandle(GSqlStatement)} のテスト.<br>
     * <br>
     * UKのWhere条件を設定して、ApiTypeが「EXECUTE」で指定した場合、返却されるGEntityDeleteに
     * GUKWhereExpressionとtargetRecordListを確認すること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleWhereUK()  throws JSQLParserException {

        GEntityDelete entityDelete = delete("TestTable");
        entityDelete.getEntity().getPrimaryKey().setReferenceColumns(new ArrayList<>());

        String sql = "DELETE FROM geframe.TestTable WHERE geframe.TestTable.objectID = ? AND geframe.TestTable.name = ?";
        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));
        statement.setApiType(new GCompoundApiImpl(GTerminatorApi.EXECUTE, GWhereApi.WHERE_UK));

        GXFormScriptMetadata jdbcMetadata = new GXFormScriptMetadataImpl();
        Map<String, GEntity> entitys = new HashMap<>();
        entitys.put("TestTable", entityDelete.getEntity());
        jdbcMetadata.setEntities(entitys);
        statement.setMetadata(jdbcMetadata);

        GSqlStatement2DeleteHandler gDelete2CodeHandler = GFrameworkUtils.getComponent(GSqlStatement2DeleteHandler.class.getName());
        GEntityDelete entityDeleteReturn = gDelete2CodeHandler.handle(statement);

        Assert.assertEquals(GUKWhereExpression.class, entityDeleteReturn.getWhereExpression().getClass());

        GUKWhereExpression gukWhereExpression = (GUKWhereExpression) entityDeleteReturn.getWhereExpression();
        Assert.assertEquals("itemNAKey", gukWhereExpression.getUniqueKeyName());
        Assert.assertEquals(true, gukWhereExpression.isUseRecord());

        GRecord record = entityDeleteReturn.getTargetRecord();
        Assert.assertEquals(1, record.getVariants().size());
        Assert.assertTrue(record.getVariants().containsKey("objectID"));
    }

    /**
     * {@link GSqlStatement2DeleteHandler#canHandle(GSqlStatement)} のテスト.<br>
     * <br>
     * 任意のWhere条件を設定して、ApiTypeが「EXECUTE_BATCH」で指定した場合、NULLが返却されること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleWhere_executeBatch()  throws JSQLParserException {

        GEntityDelete entityDelete = delete("TestTable");
        entityDelete.getEntity().getPrimaryKey().setReferenceColumns(new ArrayList<>());

        String sql = "DELETE FROM geframe.TestTable WHERE geframe.TestTable.updatedDT = ? AND geframe.TestTable.name = ?";
        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));
        statement.setApiType(new GCompoundApiImpl(GTerminatorApi.EXECUTE_BATCH, GWhereApi.WHERE));

        GXFormScriptMetadata.WhereColumnAttribute whereColumnAttribute = new GXFormScriptMetadataImpl.WhereColumnAttributeImpl();
        whereColumnAttribute.setOptional(true);

        GListMap<GColumn, GXFormScriptMetadata.WhereColumnAttribute> columns = new GListMapImpl<>();
        columns.put(entityDelete.getEntity().getColumns().get("updatedDT"), whereColumnAttribute);
        columns.put(entityDelete.getEntity().getColumns().get("name"), whereColumnAttribute);

        GXFormScriptMetadata jdbcMetadata = new GXFormScriptMetadataImpl();
        jdbcMetadata.setWhereColumns(columns);

        Map<String, GEntity> entitys = new HashMap<>();
        entitys.put("TestTable", entityDelete.getEntity());
        jdbcMetadata.setEntities(entitys);
        statement.setMetadata(jdbcMetadata);

        GSqlStatement2DeleteHandler gDelete2CodeHandler = GFrameworkUtils.getComponent(GSqlStatement2DeleteHandler.class.getName());

        Assert.assertEquals(null, gDelete2CodeHandler.handle(statement));

    }

    /**
     * {@link GSqlStatement2DeleteHandler#canHandle(GSqlStatement)} のテスト.<br>
     * <br>
     * 任意のWhere条件を設定して、ApiTypeが「EXECUTE_LIST」で指定した場合、NULLが返却されること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleWhere_executeList()  throws JSQLParserException {

        GEntityDelete entityDelete = delete("TestTable");
        entityDelete.getEntity().getPrimaryKey().setReferenceColumns(new ArrayList<>());

        String sql = "DELETE FROM geframe.TestTable WHERE geframe.TestTable.updatedDT = ? AND geframe.TestTable.name = ?";
        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));
        statement.setApiType(new GCompoundApiImpl(GTerminatorApi.EXECUTE_LIST, GWhereApi.WHERE));

        GXFormScriptMetadata.WhereColumnAttribute whereColumnAttribute = new GXFormScriptMetadataImpl.WhereColumnAttributeImpl();
        whereColumnAttribute.setOptional(true);

        GListMap<GColumn, GXFormScriptMetadata.WhereColumnAttribute> columns = new GListMapImpl<>();
        columns.put(entityDelete.getEntity().getColumns().get("updatedDT"), whereColumnAttribute);
        columns.put(entityDelete.getEntity().getColumns().get("name"), whereColumnAttribute);

        GXFormScriptMetadata jdbcMetadata = new GXFormScriptMetadataImpl();
        jdbcMetadata.setWhereColumns(columns);

        Map<String, GEntity> entitys = new HashMap<>();
        entitys.put("TestTable", entityDelete.getEntity());
        jdbcMetadata.setEntities(entitys);
        statement.setMetadata(jdbcMetadata);

        GSqlStatement2DeleteHandler gDelete2CodeHandler = GFrameworkUtils.getComponent(GSqlStatement2DeleteHandler.class.getName());

        Assert.assertEquals(null, gDelete2CodeHandler.handle(statement));

    }

    /**
     * {@link GSqlStatement2DeleteHandler#canHandle(GSqlStatement)} のテスト.<br>
     * <br>
     * 任意のWhere条件を設定して、ApiTypeが「EXECUTE」で指定した場合、返却されるGEntityDeleteに
     * GWhereExpressionを確認すること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleWhere_execute()  throws JSQLParserException {

        GEntityDelete entityDelete = delete("TestTable");
        entityDelete.getEntity().getPrimaryKey().setReferenceColumns(new ArrayList<>());

        String sql = "DELETE FROM geframe.TestTable WHERE geframe.TestTable.updatedDT = ? AND geframe.TestTable.name = ?";
        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));
        statement.setApiType(new GCompoundApiImpl(GTerminatorApi.EXECUTE, GWhereApi.WHERE));

        GXFormScriptMetadata.WhereColumnAttribute whereColumnAttribute = new GXFormScriptMetadataImpl.WhereColumnAttributeImpl();
        whereColumnAttribute.setOptional(true);

        GListMap<GColumn, GXFormScriptMetadata.WhereColumnAttribute> columns = new GListMapImpl<>();
        columns.put(entityDelete.getEntity().getColumns().get("updatedDT"), whereColumnAttribute);
        columns.put(entityDelete.getEntity().getColumns().get("name"), whereColumnAttribute);

        GXFormScriptMetadata jdbcMetadata = new GXFormScriptMetadataImpl();
        jdbcMetadata.setWhereColumns(columns);

        Map<String, GEntity> entitys = new HashMap<>();
        entitys.put("TestTable", entityDelete.getEntity());
        jdbcMetadata.setEntities(entitys);
        statement.setMetadata(jdbcMetadata);

        GSqlStatement2DeleteHandler gDelete2CodeHandler = GFrameworkUtils.getComponent(GSqlStatement2DeleteHandler.class.getName());
        GEntityDelete entityDeleteReturn = gDelete2CodeHandler.handle(statement);

        Assert.assertEquals(GAssembledFactorExpression.class, entityDeleteReturn.getWhereExpression().getClass());

        GExpression gWhereExpression = entityDeleteReturn.getWhereExpression();
        GExpressionFactor rootFactor = ((GAssembledFactorExpression) gWhereExpression).getRootFactor();

        Assert.assertEquals("$(\"TestTable.updatedDT = [?]\").AND(\"TestTable.name = [?]\")", convertExpressionFactorToString(rootFactor, 0, null));
        Assert.assertEquals(1, ((GAssembledFactorExpression) gWhereExpression).getArrayParamsList().size());
        Assert.assertEquals(2, ((GAssembledFactorExpression) gWhereExpression).getArrayParamsList().get(0).length);

    }

}