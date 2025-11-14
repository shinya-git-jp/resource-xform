package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts;

import jp.co.kccs.greenearth.commons.collection.GListMap;
import jp.co.kccs.greenearth.commons.collection.GListMapImpl;
import jp.co.kccs.greenearth.framework.jdbc.GAssembledFactorExpression;
import jp.co.kccs.greenearth.framework.jdbc.GStringExpression;
import jp.co.kccs.greenearth.framework.jdbc.entity.*;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.*;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GCompoundApiImpl;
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
 * {@link jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts.GSqlStatement2UpdateWhereHandler}のテストケース.<br>
 *
 * @create GEF_NEXT_DATE
 * @author KCSS yangfeng
 * @since GEF_NEXT_VERSION
 */
public class GSqlStatement2UpdateWhereHandlerTest {

    /**
     * {@link GSqlStatement2UpdateWhereHandler#handle(GEntityUpdate, GSqlStatement)} のテスト.<br>
     * <br>
     * 主キーを検索条件として指定した場合、GEntityUpdate.wherePK()を確認する。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleUpdateWherePK() throws JSQLParserException {

        GEntityUpdate entityUpdate = update("TestTable");

        String sql = "UPDATE geframe.TestTable TestTable " +
                "SET TestTable.name = ?,TestTable.updatedDT = ? WHERE ( TestTable.objectID = ? AND TestTable.ID = ? )";

        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));

        GXFormScriptMetadata jdbcMetadata = new GXFormScriptMetadataImpl();
        Map<String, GEntity> entitys = new HashMap<>();
        entitys.put("TestTable", entityUpdate.getEntity());
        jdbcMetadata.setEntities(entitys);
        statement.setMetadata(jdbcMetadata);

        statement.setApiType(new GCompoundApiImpl(null, GWhereApi.WHERE_PK));

        Assert.assertEquals(null, entityUpdate.getWhereExpression());

        GSqlStatement2UpdateWhereHandler handle = new GSqlStatement2UpdateWhereHandler();
        handle.handle(entityUpdate, statement);

        Assert.assertEquals(GPKWhereExpression.class, entityUpdate.getWhereExpression().getClass());

        GPKWhereExpression gpkWhereExpression = (GPKWhereExpression) entityUpdate.getWhereExpression();
        Assert.assertEquals(true, gpkWhereExpression.isUseRecord());
        Assert.assertEquals(true, entityUpdate.isExclusive());

    }

    /**
     * {@link GSqlStatement2UpdateWhereHandler#handle(GEntityUpdate, GSqlStatement)} のテスト.<br>
     * <br>
     * 主キーを検索条件として指定したが、EntityにPrimaryKeyが未指定の場合、戻り値のNULLを確認する。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleUpdateWherePK_isEmpty() throws JSQLParserException {

        GEntityUpdate entityUpdate = update("TestUtilTable");

        String sql = "UPDATE geframe.TestUtilTable TestTable " +
                "SET TestTable.name = ?,TestTable.updatedDT = ? WHERE ( TestTable.objectID = ? AND TestTable.ID = ? )";

        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));

        GXFormScriptMetadata jdbcMetadata = new GXFormScriptMetadataImpl();
        Map<String, GEntity> entitys = new HashMap<>();
        entitys.put("TestUtilTable", entityUpdate.getEntity());
        jdbcMetadata.setEntities(entitys);
        statement.setMetadata(jdbcMetadata);

        statement.setApiType(new GCompoundApiImpl(null, GWhereApi.WHERE_PK));

        Assert.assertEquals(null, entityUpdate.getWhereExpression());

        GSqlStatement2UpdateWhereHandler handle = new GSqlStatement2UpdateWhereHandler();
        Assert.assertNull(handle.handle(entityUpdate, statement));
    }

    /**
     * {@link GSqlStatement2UpdateWhereHandler#handle(GEntityUpdate, GSqlStatement)} のテスト.<br>
     * <br>
     * ユニークキーを検索条件として指定した場合、GEntityUpdate.whereUK()を確認する。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleUpdateWhereUK() throws JSQLParserException {

        GEntityUpdate entityUpdate = update("TestTable");;

        String sql = "UPDATE geframe.TestTable TestTable " +
                "SET TestTable.name = ?,TestTable.updatedDT = ? WHERE ( TestTable.objectID = ? AND TestTable.name = ? )";

        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));

        GXFormScriptMetadata jdbcMetadata = new GXFormScriptMetadataImpl();
        Map<String, GEntity> entitys = new HashMap<>();
        entitys.put("TestTable", entityUpdate.getEntity());
        jdbcMetadata.setEntities(entitys);
        statement.setMetadata(jdbcMetadata);
        statement.setApiType(new GCompoundApiImpl(null, GWhereApi.WHERE_UK));

        Assert.assertEquals(null, entityUpdate.getWhereExpression());

        GSqlStatement2UpdateWhereHandler handle = new GSqlStatement2UpdateWhereHandler();
        handle.handle(entityUpdate, statement);

        Assert.assertEquals(GUKWhereExpression.class, entityUpdate.getWhereExpression().getClass());

        GUKWhereExpression gukWhereExpression = (GUKWhereExpression) entityUpdate.getWhereExpression();
        Assert.assertEquals(true, gukWhereExpression.isUseRecord());
        Assert.assertEquals("itemNAKey", gukWhereExpression.getUniqueKeyName());
        Assert.assertEquals(true, entityUpdate.isExclusive());
    }

    /**
     * {@link GSqlStatement2UpdateWhereHandler#handle(GEntityUpdate, GSqlStatement)} のテスト.<br>
     * <br>
     * ユニークキーを検索条件として指定したが、EntityにUniqueKeyが未指定の場合、戻り値のNULLを確認する。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleUpdateWhereUK_isEmpty() throws JSQLParserException {

        GEntityUpdate entityUpdate = new GEntityUpdateImpl();
        entityUpdate.init(new GEntityImpl("updateEntity"), "");

        String sql = "UPDATE geframe.TestTable TestTable " +
                "SET TestTable.name = ?,TestTable.updatedDT = ? WHERE ( TestTable.objectID = ? AND TestTable.name = ? )";

        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));

        GXFormScriptMetadata jdbcMetadata = new GXFormScriptMetadataImpl();
        Map<String, GEntity> entitys = new HashMap<>();
        entitys.put("TestTable", entityUpdate.getEntity());
        jdbcMetadata.setEntities(entitys);
        statement.setMetadata(jdbcMetadata);
        statement.setApiType(new GCompoundApiImpl(null, GWhereApi.WHERE_UK));

        Assert.assertEquals(null, entityUpdate.getWhereExpression());

        GSqlStatement2UpdateWhereHandler handle = new GSqlStatement2UpdateWhereHandler();

        Assert.assertNull(handle.handle(entityUpdate, statement));
    }

    /**
     * {@link GSqlStatement2UpdateWhereHandler#handle(GEntityUpdate, GSqlStatement)} のテスト.<br>
     * <br>
     * 任意の検索条件を指定した場合、GEntityUpdate.where()を確認する。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleUpdateWhereExp() throws JSQLParserException {

        GEntityUpdate entityUpdate = update("TestTable");;

        String sql = "UPDATE geframe.TestTable TestTable " +
                "SET TestTable.name = ?,TestTable.updatedDT = ? WHERE ( TestTable.name = ? )";

        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));

        GXFormScriptMetadata.WhereColumnAttribute whereColumnAttribute = new GXFormScriptMetadataImpl.WhereColumnAttributeImpl();
        whereColumnAttribute.setOptional(true);

        GListMap<GColumn, GXFormScriptMetadata.WhereColumnAttribute> columns = new GListMapImpl<>();

        GXFormScriptMetadata jdbcMetadata = new GXFormScriptMetadataImpl();
        jdbcMetadata.setWhereColumns(columns);

        Map<String, GEntity> entitys = new HashMap<>();
        entitys.put("TestTable", entityUpdate.getEntity());
        jdbcMetadata.setEntities(entitys);
        statement.setMetadata(jdbcMetadata);
        statement.setApiType(new GCompoundApiImpl(null, GWhereApi.WHERE));
        Assert.assertEquals(null, entityUpdate.getWhereExpression());

        GSqlStatement2UpdateWhereHandler handle = new GSqlStatement2UpdateWhereHandler();
        handle.handle(entityUpdate, statement);

        Assert.assertEquals(GAssembledFactorExpression.class, entityUpdate.getWhereExpression().getClass());

        GAssembledFactorExpression expression = (GAssembledFactorExpression) entityUpdate.getWhereExpression();
        Assert.assertEquals("$($(\"TestTable.name = ?\"))", convertExpressionFactorToString((expression).getRootFactor(), 0, null));

        Assert.assertEquals(false, entityUpdate.isExclusive());

    }

    /**
     * {@link GSqlStatement2UpdateWhereHandler#handle(GEntityUpdate, GSqlStatement)} のテスト.<br>
     * <br>
     * Where条件を設定しない場合、GEntityUpdate.where()（空白）を確認する。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleUpdateNoWhere() throws JSQLParserException {

        GEntityUpdate entityUpdate = update("TestTable");

        String sql = "UPDATE geframe.TestTable TestTable " +
                "SET TestTable.name = ?,TestTable.updatedDT = ?";

        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));
		Assert.assertEquals(null, entityUpdate.getWhereExpression());

        GSqlStatement2UpdateWhereHandler handle = new GSqlStatement2UpdateWhereHandler();
        Assert.assertEquals(entityUpdate, handle.handle(entityUpdate, statement));

    }
    /**
     * {@link GSqlStatement2UpdateWhereHandler#handle(GEntityUpdate, GSqlStatement)} のテスト.<br>
     * <br>
     * 主キーを検索条件として指定した場合、GEntityUpdate.wherePK()を確認する。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleWhereMainEntityIsNull() throws JSQLParserException {

        GEntityUpdate entityUpdate = update("TestTable");

        String sql = "UPDATE geframe.TestTable TestTable " +
                "SET TestTable.name = ?,TestTable.updatedDT = ? WHERE ( TestTable.objectID = ? AND TestTable.ID = ? )";

        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));

        statement.setApiType(new GCompoundApiImpl(null, GWhereApi.WHERE_PK));

        GSqlStatement2UpdateWhereHandler handle = new GSqlStatement2UpdateWhereHandler();
        handle.handle(entityUpdate, statement);

        Assert.assertEquals(GAssembledFactorExpression.class, entityUpdate.getWhereExpression().getClass());

        GAssembledFactorExpression expression = (GAssembledFactorExpression) entityUpdate.getWhereExpression();

        Assert.assertEquals("$($(\"TestTable.objectID = ?\").AND(\"TestTable.ID = ?\"))", convertExpressionFactorToString((expression).getRootFactor(), 0, null));
        Assert.assertEquals(false, entityUpdate.isExclusive());

    }
}