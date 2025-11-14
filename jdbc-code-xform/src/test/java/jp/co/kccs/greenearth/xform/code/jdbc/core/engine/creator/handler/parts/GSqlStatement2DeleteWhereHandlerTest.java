package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts;


import jp.co.kccs.greenearth.commons.GFrameworkUtils;
import jp.co.kccs.greenearth.commons.collection.GListMap;
import jp.co.kccs.greenearth.commons.collection.GListMapImpl;
import jp.co.kccs.greenearth.framework.jdbc.*;
import jp.co.kccs.greenearth.framework.jdbc.entity.*;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.*;
import jp.co.kccs.greenearth.xform.code.jdbc.core.*;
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
 * {@link jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts.GSqlStatement2DeleteWhereHandler}のテストケース.<br>
 *
 * @create GEF_NEXT_DATE
 * @author KCSS yangfeng
 * @since GEF_NEXT_VERSION
 */
public class GSqlStatement2DeleteWhereHandlerTest {
    @Before
    public void setup() {
        GEntityFactory entityFactory = GFrameworkUtils.getComponent(GEntityFactory.class.getName());
        entityFactory.clearCache();
    }
    /**
     * {@link GSqlStatement2DeleteWhereHandler#handle(GEntityDelete, GSqlStatement)} のテスト.<br>
     * <br>
     * 検索条件が未指定の場合、空白のハンドルの返却されること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleNoWhere() throws JSQLParserException {

        GEntityDelete entityDelete = new GEntityDeleteImpl();
        entityDelete.init(new GEntityImpl("deleteEntity"), "");

        String sql = "DELETE FROM geframe.TestTable";
        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));
        statement.setApiType(new GCompoundApiImpl(GTerminatorApi.EXECUTE, GWhereApi.WHERE));

        GXFormScriptMetadata jdbcMetadata = new GXFormScriptMetadataImpl();
        Map<String, GEntity> entitys = new HashMap<>();
        entitys.put("TestTable", entityDelete.getEntity());
        jdbcMetadata.setEntities(entitys);
        statement.setMetadata(jdbcMetadata);

        Assert.assertEquals(null, entityDelete.getWhereExpression());
        Assert.assertEquals(null, entityDelete.getTargetRecord());

        GSqlStatement2DeleteWhereHandler handle = new GSqlStatement2DeleteWhereHandler();
        handle.handle(entityDelete, statement);

        Assert.assertEquals(null, entityDelete.getWhereExpression());
        Assert.assertEquals(null, entityDelete.getTargetRecord());
    }
    /**
     * {@link GSqlStatement2DeleteWhereHandler#handle(GEntityDelete, GSqlStatement)} のテスト.<br>
     * <br>
     * 主キーを検索条件として指定して、ApiTypeが「EXECUTE」で指定した場合、返却されるGEntityDeleteに
     * GPKWhereExpressionとtargetRecordを確認すること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleMainEntityIsNull() throws JSQLParserException {

        GEntityDelete entityDelete = delete("TestTable");
        String sql = "DELETE FROM geframe.TestTable WHERE geframe.TestTable.objectID = ? AND geframe.TestTable.ID = ?";
        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));
        statement.setApiType(new GCompoundApiImpl(GTerminatorApi.EXECUTE, GWhereApi.WHERE_PK));

        Assert.assertEquals(null, entityDelete.getWhereExpression());
        Assert.assertEquals(null, entityDelete.getTargetRecord());

        GSqlStatement2DeleteWhereHandler handle = new GSqlStatement2DeleteWhereHandler();
        handle.handle(entityDelete, statement);

        Assert.assertEquals(GAssembledFactorExpression.class, entityDelete.getWhereExpression().getClass());

        GAssembledFactorExpression gStringExpression = (GAssembledFactorExpression) entityDelete.getWhereExpression();

        Assert.assertEquals("$(\"TestTable.objectID = ?\").AND(\"TestTable.ID = ?\")", convertExpressionFactorToString((gStringExpression).getRootFactor(), 0, null));
        Assert.assertEquals(1, gStringExpression.getArrayParamsList().size());
        Assert.assertEquals(2, gStringExpression.getArrayParamsList().get(0).length);
    }
    /**
     * {@link GSqlStatement2DeleteWhereHandler#handle(GEntityDelete, GSqlStatement)} のテスト.<br>
     * <br>
     * 主キーを検索条件として指定して、ApiTypeが「EXECUTE」で指定した場合、返却されるGEntityDeleteに
     * GPKWhereExpressionとtargetRecordを確認すること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleWherePK_execute() throws JSQLParserException {

        GEntityDelete entityDelete = delete("TestTable");
        String sql = "DELETE FROM geframe.TestTable WHERE geframe.TestTable.objectID = ? AND geframe.TestTable.ID = ?";
        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));
        statement.setApiType(new GCompoundApiImpl(GTerminatorApi.EXECUTE, GWhereApi.WHERE_PK));

        GXFormScriptMetadata jdbcMetadata = new GXFormScriptMetadataImpl();
        Map<String, GEntity> entitys = new HashMap<>();
        entitys.put("TestTable", entityDelete.getEntity());
        jdbcMetadata.setEntities(entitys);
        statement.setMetadata(jdbcMetadata);

        Assert.assertEquals(null, entityDelete.getWhereExpression());
        Assert.assertEquals(null, entityDelete.getTargetRecord());

        GSqlStatement2DeleteWhereHandler handle = new GSqlStatement2DeleteWhereHandler();
        handle.handle(entityDelete, statement);

        Assert.assertEquals(GPKWhereExpression.class, entityDelete.getWhereExpression().getClass());

        GPKWhereExpression gpkWhereExpression = (GPKWhereExpression) entityDelete.getWhereExpression();
        Assert.assertEquals(true, gpkWhereExpression.isUseRecord());

        GRecord record = entityDelete.getTargetRecord();
        Assert.assertEquals(2, record.getVariants().size());
        Assert.assertTrue(record.getVariants().containsKey("objectID"));
        Assert.assertTrue(record.getVariants().containsKey("ID"));
    }
    /**
     * {@link GSqlStatement2DeleteWhereHandler#handle(GEntityDelete, GSqlStatement)} のテスト.<br>
     * <br>
     * 主キーを検索条件として指定して、ApiTypeが「EXECUTE」で指定したが、、EntityにPrimaryKeyが未指定の場合、戻り値のNULLを確認すること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleWherePK_isEmpty() throws JSQLParserException {

        GEntityDelete entityDelete = delete("TestUtilTable");
        String sql = "DELETE FROM geframe.TestUtilTable TestUtilTable WHERE TestUtilTable.objectID = ? " +
                "AND TestUtilTable.ID = ?";
        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));
        statement.setApiType(new GCompoundApiImpl(GTerminatorApi.EXECUTE, GWhereApi.WHERE_PK));

        GXFormScriptMetadata jdbcMetadata = new GXFormScriptMetadataImpl();
        Map<String, GEntity> entitys = new HashMap<>();
        entitys.put("TestUtilTable", entityDelete.getEntity());
        jdbcMetadata.setEntities(entitys);
        statement.setMetadata(jdbcMetadata);

        Assert.assertEquals(null, entityDelete.getWhereExpression());
        Assert.assertEquals(null, entityDelete.getTargetRecord());

        GSqlStatement2DeleteWhereHandler handle = new GSqlStatement2DeleteWhereHandler();
        Assert.assertNull(handle.handle(entityDelete, statement));

    }

    /**
     * {@link GSqlStatement2DeleteWhereHandler#handle(GEntityDelete, GSqlStatement)} のテスト.<br>
     * <br>
     * 主キーを検索条件として指定して、ApiTypeが「EXECUTE_BATCH」で指定した場合、返却されるGEntityDeleteに
     * GPKWhereExpressionとtargetRecordListを確認すること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleWherePK_executeBatch() throws JSQLParserException {

        GEntityDelete entityDelete = delete("TestTable");
        String sql = "DELETE FROM geframe.TestTable WHERE geframe.TestTable.objectID = ? AND geframe.TestTable.ID = ?";
        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));
        statement.setApiType(new GCompoundApiImpl(GTerminatorApi.EXECUTE_BATCH, GWhereApi.WHERE_PK));

        GXFormScriptMetadata jdbcMetadata = new GXFormScriptMetadataImpl();
        Map<String, GEntity> entitys = new HashMap<>();
        entitys.put("TestTable", entityDelete.getEntity());
        jdbcMetadata.setEntities(entitys);
        statement.setMetadata(jdbcMetadata);

        Assert.assertEquals(null, entityDelete.getWhereExpression());
        Assert.assertEquals(null, entityDelete.getTargetRecord());

        GSqlStatement2DeleteWhereHandler handle = new GSqlStatement2DeleteWhereHandler();
        handle.handle(entityDelete, statement);

        Assert.assertEquals(GPKWhereExpression.class, entityDelete.getWhereExpression().getClass());

        GPKWhereExpression gpkWhereExpression = (GPKWhereExpression) entityDelete.getWhereExpression();
        Assert.assertEquals(true, gpkWhereExpression.isUseRecord());
        List<GRecord> records = entityDelete.getTargetRecordList();
        Assert.assertEquals(1, records.size());
        Assert.assertEquals(2, records.get(0).getVariants().size());
        Assert.assertTrue(records.get(0).getVariants().containsKey("objectID"));
        Assert.assertTrue(records.get(0).getVariants().containsKey("ID"));
    }

    /**
     * {@link GSqlStatement2DeleteWhereHandler#handle(GEntityDelete, GSqlStatement)} のテスト.<br>
     * <br>
     * 主キーを検索条件として指定して、ApiTypeが「EXECUTE_LIST」で指定した場合、返却されるGEntityDeleteに
     * GPKWhereExpressionとtargetRecordListを確認すること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleWherePK_executeList() throws JSQLParserException {

        GEntityDelete entityDelete = delete("TestTable");
        String sql = "DELETE FROM geframe.TestTable WHERE geframe.TestTable.objectID = ? AND geframe.TestTable.ID = ?";
        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));
        statement.setApiType(new GCompoundApiImpl(GTerminatorApi.EXECUTE_LIST, GWhereApi.WHERE_PK));

        GXFormScriptMetadata jdbcMetadata = new GXFormScriptMetadataImpl();
        Map<String, GEntity> entitys = new HashMap<>();
        entitys.put("TestTable", entityDelete.getEntity());
        jdbcMetadata.setEntities(entitys);
        statement.setMetadata(jdbcMetadata);

        Assert.assertEquals(null, entityDelete.getWhereExpression());
        Assert.assertEquals(null, entityDelete.getTargetRecord());

        GSqlStatement2DeleteWhereHandler handle = new GSqlStatement2DeleteWhereHandler();
        handle.handle(entityDelete, statement);

        Assert.assertEquals(GPKWhereExpression.class, entityDelete.getWhereExpression().getClass());

        GPKWhereExpression gpkWhereExpression = (GPKWhereExpression) entityDelete.getWhereExpression();
        Assert.assertEquals(true, gpkWhereExpression.isUseRecord());

        List<GRecord> records = entityDelete.getTargetRecordList();
        Assert.assertEquals(1, records.size());
        Assert.assertEquals(2, records.get(0).getVariants().size());
        Assert.assertTrue(records.get(0).getVariants().containsKey("objectID"));
        Assert.assertTrue(records.get(0).getVariants().containsKey("ID"));
    }

    /**
     * {@link GSqlStatement2DeleteWhereHandler#handle(GEntityDelete, GSqlStatement)} のテスト.<br>
     * <br>
     * ユニークキーを検索条件として指定して、ApiTypeが「EXECUTE」で指定したが、EntityにUniqueKeyが未指定の場合、戻り値のNULLを確認する。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleWhereUK_isEmpty() throws JSQLParserException {

        GEntityDelete entityDelete = new GEntityDeleteImpl();
        entityDelete.init(new GEntityImpl("deleteEntity"), "");

        String sql = "DELETE FROM geframe.TestTable WHERE geframe.TestTable.objectID = ? AND geframe.TestTable.name = ?";
        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));
        statement.setApiType(new GCompoundApiImpl(GTerminatorApi.EXECUTE, GWhereApi.WHERE_UK));

        GXFormScriptMetadata jdbcMetadata = new GXFormScriptMetadataImpl();
        Map<String, GEntity> entitys = new HashMap<>();
        entitys.put("TestTable", entityDelete.getEntity());
        jdbcMetadata.setEntities(entitys);
        statement.setMetadata(jdbcMetadata);

        Assert.assertEquals(null, entityDelete.getWhereExpression());
        Assert.assertEquals(null, entityDelete.getTargetRecord());

        GSqlStatement2DeleteWhereHandler handle = new GSqlStatement2DeleteWhereHandler();

        Assert.assertNull(handle.handle(entityDelete, statement));

    }
    /**
     * {@link GSqlStatement2DeleteWhereHandler#handle(GEntityDelete, GSqlStatement)} のテスト.<br>
     * <br>
     * ユニークキーを検索条件として指定して、ApiTypeが「EXECUTE」で指定した場合、返却されるGEntityDeleteに
     * GUKWhereExpressionとtargetRecordを確認すること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleWhereUK_execute() throws JSQLParserException {

        GEntityDelete entityDelete = delete("TestTable");

        String sql = "DELETE FROM geframe.TestTable WHERE geframe.TestTable.objectID = ? AND geframe.TestTable.name = ?";
        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));
        statement.setApiType(new GCompoundApiImpl(GTerminatorApi.EXECUTE, GWhereApi.WHERE_UK));

        GXFormScriptMetadata jdbcMetadata = new GXFormScriptMetadataImpl();
        Map<String, GEntity> entitys = new HashMap<>();
        entitys.put("TestTable", entityDelete.getEntity());
        jdbcMetadata.setEntities(entitys);
        statement.setMetadata(jdbcMetadata);

        Assert.assertEquals(null, entityDelete.getWhereExpression());
        Assert.assertEquals(null, entityDelete.getTargetRecord());

        GSqlStatement2DeleteWhereHandler handle = new GSqlStatement2DeleteWhereHandler();
        handle.handle(entityDelete, statement);

        Assert.assertEquals(GUKWhereExpression.class, entityDelete.getWhereExpression().getClass());

        GUKWhereExpression gukWhereExpression = (GUKWhereExpression) entityDelete.getWhereExpression();
        Assert.assertEquals("itemNAKey", gukWhereExpression.getUniqueKeyName());
        Assert.assertEquals(true, gukWhereExpression.isUseRecord());

        GRecord record = entityDelete.getTargetRecord();
        Assert.assertEquals(1, record.getVariants().size());
        Assert.assertTrue(record.getVariants().containsKey("objectID"));

    }

    /**
     * {@link GSqlStatement2DeleteWhereHandler#handle(GEntityDelete, GSqlStatement)} のテスト.<br>
     * <br>
     * ユニークキーを検索条件として指定して、ApiTypeが「EXECUTE_BATCH」で指定した場合、返却されるGEntityDeleteに
     * GUKWhereExpressionとtargetRecordListを確認すること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleWhereUK_executeBatch() throws JSQLParserException {

        GEntityDelete entityDelete = delete("TestTable");

        String sql = "DELETE FROM geframe.TestTable WHERE geframe.TestTable.objectID = ? AND geframe.TestTable.name = ?";
        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));
        statement.setApiType(new GCompoundApiImpl(GTerminatorApi.EXECUTE_BATCH, GWhereApi.WHERE_UK));

        GXFormScriptMetadata jdbcMetadata = new GXFormScriptMetadataImpl();
        Map<String, GEntity> entitys = new HashMap<>();
        entitys.put("TestTable", entityDelete.getEntity());
        jdbcMetadata.setEntities(entitys);
        statement.setMetadata(jdbcMetadata);

        Assert.assertEquals(null, entityDelete.getWhereExpression());
        Assert.assertEquals(null, entityDelete.getTargetRecord());

        GSqlStatement2DeleteWhereHandler handle = new GSqlStatement2DeleteWhereHandler();
        handle.handle(entityDelete, statement);

        Assert.assertEquals(GUKWhereExpression.class, entityDelete.getWhereExpression().getClass());

        GUKWhereExpression gukWhereExpression = (GUKWhereExpression) entityDelete.getWhereExpression();
        Assert.assertEquals("itemNAKey", gukWhereExpression.getUniqueKeyName());
        Assert.assertEquals(true, gukWhereExpression.isUseRecord());

        List<GRecord> records = entityDelete.getTargetRecordList();
        Assert.assertEquals(1, records.size());
        Assert.assertEquals(1, records.get(0).getVariants().size());
        Assert.assertTrue(records.get(0).getVariants().containsKey("objectID"));
    }

    /**
     * {@link GSqlStatement2DeleteWhereHandler#handle(GEntityDelete, GSqlStatement)} のテスト.<br>
     * <br>
     * ユニークキーを検索条件として指定して、ApiTypeが「EXECUTE_LIST」で指定した場合、返却されるGEntityDeleteに
     * GUKWhereExpressionとtargetRecordListを確認すること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleWhereUK_executeList() throws JSQLParserException {

        GEntityDelete entityDelete = delete("TestTable");

        String sql = "DELETE FROM geframe.TestTable WHERE geframe.TestTable.objectID = ? AND geframe.TestTable.name = ?";
        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));
        statement.setApiType(new GCompoundApiImpl(GTerminatorApi.EXECUTE_LIST, GWhereApi.WHERE_UK));

        GXFormScriptMetadata jdbcMetadata = new GXFormScriptMetadataImpl();
        Map<String, GEntity> entitys = new HashMap<>();
        entitys.put("TestTable", entityDelete.getEntity());
        jdbcMetadata.setEntities(entitys);
        statement.setMetadata(jdbcMetadata);

        Assert.assertEquals(null, entityDelete.getWhereExpression());
        Assert.assertEquals(null, entityDelete.getTargetRecord());

        GSqlStatement2DeleteWhereHandler handle = new GSqlStatement2DeleteWhereHandler();
        handle.handle(entityDelete, statement);

        Assert.assertEquals(GUKWhereExpression.class, entityDelete.getWhereExpression().getClass());

        GUKWhereExpression gukWhereExpression = (GUKWhereExpression) entityDelete.getWhereExpression();
        Assert.assertEquals("itemNAKey", gukWhereExpression.getUniqueKeyName());
        Assert.assertEquals(true, gukWhereExpression.isUseRecord());

        List<GRecord> records = entityDelete.getTargetRecordList();
        Assert.assertEquals(1, records.size());
        Assert.assertEquals(1, records.get(0).getVariants().size());
        Assert.assertTrue(records.get(0).getVariants().containsKey("objectID"));

    }

    /**
     * {@link GSqlStatement2DeleteWhereHandler#handle(GEntityDelete, GSqlStatement)} のテスト.<br>
     * <br>
     * 任意の検索条件を指定して、ApiTypeが「EXECUTE」で指定した場合、返却されるGEntityDeleteに
     * GWhereExpressionを確認すること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleWhereExp_execute() throws JSQLParserException {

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

        Assert.assertEquals(null, entityDelete.getWhereExpression());
        Assert.assertEquals(null, entityDelete.getTargetRecord());

        GSqlStatement2DeleteWhereHandler handle = new GSqlStatement2DeleteWhereHandler();
        handle.handle(entityDelete, statement);

        Assert.assertEquals(GAssembledFactorExpression.class, entityDelete.getWhereExpression().getClass());

        GExpression gWhereExpression = entityDelete.getWhereExpression();
        GExpressionFactor rootFactor = ((GAssembledFactorExpression) gWhereExpression).getRootFactor();

        Assert.assertEquals("$(\"TestTable.updatedDT = [?]\").AND(\"TestTable.name = [?]\")", convertExpressionFactorToString(rootFactor, 0, null));
        Assert.assertEquals(1, ((GAssembledFactorExpression) gWhereExpression).getArrayParamsList().size());
        Assert.assertEquals(2, ((GAssembledFactorExpression) gWhereExpression).getArrayParamsList().get(0).length);
    }
    /**
     * {@link GSqlStatement2DeleteWhereHandler#handle(GEntityDelete, GSqlStatement)} のテスト.<br>
     * <br>
     * 任意の検索条件を指定して、ApiTypeが「EXECUTE_BATCH」で指定した場合、返却されるGEntityDeleteに
     * GWhereExpressionを確認すること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleWhereExp_executeBatch() throws JSQLParserException {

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

        Assert.assertEquals(null, entityDelete.getWhereExpression());
        Assert.assertEquals(null, entityDelete.getTargetRecord());

        GSqlStatement2DeleteWhereHandler handle = new GSqlStatement2DeleteWhereHandler();
        handle.handle(entityDelete, statement);

        Assert.assertEquals(GAssembledFactorExpression.class, entityDelete.getWhereExpression().getClass());

        GExpression gWhereExpression = entityDelete.getWhereExpression();
        GExpressionFactor rootFactor = ((GAssembledFactorExpression) gWhereExpression).getRootFactor();

        Assert.assertEquals("TestTable.updatedDT = [?]", rootFactor.getCondition());
        Assert.assertEquals(GExpressionFactor.Operator.AND, rootFactor.getSiblings().get(0).getOperator());
        Assert.assertEquals(GExpressionFactor.Operator.$, rootFactor.getSiblings().get(0).getChild().getOperator());
        Assert.assertEquals("TestTable.name = [?]", rootFactor.getSiblings().get(0).getChild().getCondition());
        Assert.assertEquals(1, ((GAssembledFactorExpression) gWhereExpression).getArrayParamsList().size());
        Assert.assertEquals(2, ((GAssembledFactorExpression) gWhereExpression).getArrayParamsList().get(0).length);
    }
    /**
     * {@link GSqlStatement2DeleteWhereHandler#handle(GEntityDelete, GSqlStatement)} のテスト.<br>
     * <br>
     * 任意のWhere条件を設定して、ApiTypeが「EXECUTE_LIST」で指定した場合、返却されるGEntityDeleteに
     * GWhereExpressionを確認すること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleWhereExp_executeList() throws JSQLParserException {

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

        Assert.assertEquals(null, entityDelete.getWhereExpression());
        Assert.assertEquals(null, entityDelete.getTargetRecord());

        GSqlStatement2DeleteWhereHandler handle = new GSqlStatement2DeleteWhereHandler();
        handle.handle(entityDelete, statement);

        Assert.assertEquals(GAssembledFactorExpression.class, entityDelete.getWhereExpression().getClass());

        GExpression gWhereExpression = entityDelete.getWhereExpression();
        GExpressionFactor rootFactor = ((GAssembledFactorExpression) gWhereExpression).getRootFactor();

        Assert.assertEquals("$(\"TestTable.updatedDT = [?]\").AND(\"TestTable.name = [?]\")", convertExpressionFactorToString(rootFactor, 0, null));
        Assert.assertEquals(1, ((GAssembledFactorExpression) gWhereExpression).getArrayParamsList().size());
        Assert.assertEquals(2, ((GAssembledFactorExpression) gWhereExpression).getArrayParamsList().get(0).length);

    }

}