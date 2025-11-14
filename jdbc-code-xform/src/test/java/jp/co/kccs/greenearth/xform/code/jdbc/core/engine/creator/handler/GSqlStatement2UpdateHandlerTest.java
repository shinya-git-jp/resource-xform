package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler;


import jp.co.kccs.greenearth.commons.GFrameworkUtils;
import jp.co.kccs.greenearth.framework.jdbc.GAssembledFactorExpression;
import jp.co.kccs.greenearth.framework.jdbc.GRecord;
import jp.co.kccs.greenearth.framework.jdbc.GStringExpression;
import jp.co.kccs.greenearth.framework.jdbc.entity.*;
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
import java.util.Map;

import static jp.co.kccs.greenearth.framework.jdbc.GQueryAssistants.update;
import static jp.co.kccs.greenearth.xform.code.jdbc.core.util.GJdbcToolsUtil.convertExpressionFactorToString;

/**
 * {@link jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.GSqlStatement2UpdateHandler}のテストケース.<br>
 *
 * @create GEF_NEXT_DATE
 * @author KCSS yangfeng
 * @since GEF_NEXT_VERSION
 */
public class GSqlStatement2UpdateHandlerTest {

    /**
     * {@link GSqlStatement2UpdateHandler#canHandle(GSqlStatement)} のテスト.<br>
     * <br>
     * UPDATEのsql文で、canHandleの結果Trueが返却されること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testCanHandle()  throws JSQLParserException {

        String sql = "UPDATE geframe.TestTable TestTable " +
                "SET TestTable.name = ?,TestTable.updatedDT = ? WHERE ( TestTable.ID=? )";
        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));

        GSqlStatement2UpdateHandler gSelect2CodeHandler = GFrameworkUtils.getComponent(GSqlStatement2UpdateHandler.class.getName());

        Assert.assertEquals(true, gSelect2CodeHandler.canHandle(statement));

    }

    /**
     * {@link GSqlStatement2UpdateHandler#canHandle(GSqlStatement)} のテスト.<br>
     * <br>
     * PKのWhere条件を設定して、ApiTypeが「EXECUTE」で指定した場合、
     * 返却されるハンドル結果のGEntityUpdateにWhereExpression&TargetRecord
     * など内容を確認すること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleWherePK()  throws JSQLParserException {

        GEntityUpdate entityUpdate = update("TestTable");;

        String sql = "UPDATE geframe.TestTable TestTable " +
                "SET TestTable.name = ?,TestTable.updatedDT = ? WHERE ( TestTable.objectID = ? AND TestTable.ID = ? )";

        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));
        statement.setApiType(new GCompoundApiImpl(GTerminatorApi.EXECUTE, GWhereApi.WHERE_PK));

        GXFormScriptMetadata jdbcMetadata = new GXFormScriptMetadataImpl();
        Map<String, GEntity> entitys = new HashMap<>();
        entitys.put("TestTable", entityUpdate.getEntity());
        jdbcMetadata.setEntities(entitys);
        statement.setMetadata(jdbcMetadata);

        GSqlStatement2UpdateHandler gSelect2CodeHandler = GFrameworkUtils.getComponent(GSqlStatement2UpdateHandler.class.getName());
        GEntityUpdate entityUpdateReturn = gSelect2CodeHandler.handle(statement);

        Assert.assertEquals(GPKWhereExpression.class, entityUpdateReturn.getWhereExpression().getClass());

        GPKWhereExpression gpkWhereExpression = (GPKWhereExpression) entityUpdateReturn.getWhereExpression();
        Assert.assertEquals(true, gpkWhereExpression.isUseRecord());

        GRecord record = entityUpdateReturn.getTargetRecord();
        Assert.assertEquals(2, record.getVariants().size());
        Assert.assertTrue(record.getVariants().containsKey("name"));
        Assert.assertTrue(record.getVariants().containsKey("updatedDT"));

    }

    /**
     * {@link GSqlStatement2UpdateHandler#canHandle(GSqlStatement)} のテスト.<br>
     * <br>
     * UKのWhere条件を設定して、ApiTypeが「EXECUTE」で指定した場合、
     * 返却されるハンドル結果のGEntityUpdateにWhereExpression&TargetRecord
     * など内容を確認すること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleWhereUK()  throws JSQLParserException {

        GEntityUpdate entityUpdate = update("TestTable");;

        String sql = "UPDATE geframe.TestTable TestTable " +
                "SET TestTable.name = ?,TestTable.updatedDT = ? WHERE TestTable.objectID = ? ";

        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));
        statement.setApiType(new GCompoundApiImpl(GTerminatorApi.EXECUTE, GWhereApi.WHERE_UK));

        GXFormScriptMetadata jdbcMetadata = new GXFormScriptMetadataImpl();
        Map<String, GEntity> entitys = new HashMap<>();
        entitys.put("TestTable", entityUpdate.getEntity());
        jdbcMetadata.setEntities(entitys);
        statement.setMetadata(jdbcMetadata);

        GSqlStatement2UpdateHandler gSelect2CodeHandler = GFrameworkUtils.getComponent(GSqlStatement2UpdateHandler.class.getName());
        GEntityUpdate entityUpdateReturn = gSelect2CodeHandler.handle(statement);

        Assert.assertEquals(GUKWhereExpression.class, entityUpdateReturn.getWhereExpression().getClass());

        GUKWhereExpression gukWhereExpression = (GUKWhereExpression) entityUpdateReturn.getWhereExpression();
        Assert.assertEquals(true, gukWhereExpression.isUseRecord());

        GRecord record = entityUpdateReturn.getTargetRecord();
        Assert.assertEquals(2, record.getVariants().size());
        Assert.assertTrue(record.getVariants().containsKey("name"));
        Assert.assertTrue(record.getVariants().containsKey("updatedDT"));

    }

    /**
     * {@link GSqlStatement2UpdateHandler#canHandle(GSqlStatement)} のテスト.<br>
     * <br>
     * 任意のWhere条件を設定して、ApiTypeが「EXECUTE_BATCH」で指定した場合、
     * 返却されるハンドル結果NULLを確認すること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleWhere_executeBatch()  throws JSQLParserException {

        GEntityUpdate entityUpdate = update("TestTable");;

        String sql = "UPDATE geframe.TestTable TestTable " +
                "SET TestTable.name = ?,TestTable.updatedDT = ? WHERE TestTable.testText = ? ";

        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));
        statement.setApiType(new GCompoundApiImpl(GTerminatorApi.EXECUTE_BATCH, GWhereApi.WHERE));

        GXFormScriptMetadata jdbcMetadata = new GXFormScriptMetadataImpl();
        Map<String, GEntity> entitys = new HashMap<>();
        entitys.put("TestTable", entityUpdate.getEntity());
        jdbcMetadata.setEntities(entitys);
        statement.setMetadata(jdbcMetadata);

        GSqlStatement2UpdateHandler gSelect2CodeHandler = GFrameworkUtils.getComponent(GSqlStatement2UpdateHandler.class.getName());
        GEntityUpdate entityUpdateReturn = gSelect2CodeHandler.handle(statement);

        Assert.assertEquals(null, entityUpdateReturn);

    }
    /**
     * {@link GSqlStatement2UpdateHandler#canHandle(GSqlStatement)} のテスト.<br>
     * <br>
     * 任意のWhere条件を設定して、ApiTypeが「EXECUTE_LIST」で指定した場合、
     * 返却されるハンドル結果NULLを確認すること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleWhere_executeList()  throws JSQLParserException {

        GEntityUpdate entityUpdate = update("TestTable");;

        String sql = "UPDATE geframe.TestTable TestTable " +
                "SET TestTable.name = ?,TestTable.updatedDT = ? WHERE TestTable.testText = ? ";

        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));
        statement.setApiType(new GCompoundApiImpl(GTerminatorApi.EXECUTE_LIST, GWhereApi.WHERE));

        GXFormScriptMetadata jdbcMetadata = new GXFormScriptMetadataImpl();
        Map<String, GEntity> entitys = new HashMap<>();
        entitys.put("TestTable", entityUpdate.getEntity());
        jdbcMetadata.setEntities(entitys);
        statement.setMetadata(jdbcMetadata);

        GSqlStatement2UpdateHandler gSelect2CodeHandler = GFrameworkUtils.getComponent(GSqlStatement2UpdateHandler.class.getName());
        GEntityUpdate entityUpdateReturn = gSelect2CodeHandler.handle(statement);

        Assert.assertEquals(null, entityUpdateReturn);

    }
    /**
     * {@link GSqlStatement2UpdateHandler#canHandle(GSqlStatement)} のテスト.<br>
     * <br>
     * 任意のWhere条件を設定して、ApiTypeが「EXECUTE」で指定した場合、
     * 返却されるハンドル結果のGEntityUpdateにWhereExpression内容を確認すること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleWhere_execute()  throws JSQLParserException {

        GEntityUpdate entityUpdate = update("TestTable");;

        String sql = "UPDATE geframe.TestTable TestTable " +
                "SET TestTable.name = ?,TestTable.updatedDT = ? WHERE TestTable.testText = ? ";

        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));
        statement.setApiType(new GCompoundApiImpl(GTerminatorApi.EXECUTE, GWhereApi.WHERE));

        GXFormScriptMetadata jdbcMetadata = new GXFormScriptMetadataImpl();
        Map<String, GEntity> entitys = new HashMap<>();
        entitys.put("TestTable", entityUpdate.getEntity());
        jdbcMetadata.setEntities(entitys);
        statement.setMetadata(jdbcMetadata);

        GSqlStatement2UpdateHandler gSelect2CodeHandler = GFrameworkUtils.getComponent(GSqlStatement2UpdateHandler.class.getName());
        GEntityUpdate entityUpdateReturn = gSelect2CodeHandler.handle(statement);

        Assert.assertEquals(GAssembledFactorExpression.class, entityUpdateReturn.getWhereExpression().getClass());

        GAssembledFactorExpression expression = (GAssembledFactorExpression) entityUpdateReturn.getWhereExpression();

        Assert.assertEquals("$(\"TestTable.testText = ?\")", convertExpressionFactorToString((expression).getRootFactor(), 0, null));

    }
}