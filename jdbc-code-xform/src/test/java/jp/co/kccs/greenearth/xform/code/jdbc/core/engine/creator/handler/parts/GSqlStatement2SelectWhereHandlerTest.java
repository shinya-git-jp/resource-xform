package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts;

import jp.co.kccs.greenearth.commons.collection.GListMap;
import jp.co.kccs.greenearth.commons.collection.GListMapImpl;
import jp.co.kccs.greenearth.framework.jdbc.*;
import jp.co.kccs.greenearth.framework.jdbc.entity.GEntitySelect;
import jp.co.kccs.greenearth.framework.jdbc.entity.GPKWhereExpression;
import jp.co.kccs.greenearth.framework.jdbc.entity.GUKWhereExpression;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GColumn;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GColumnImpl;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GEntity;
import jp.co.kccs.greenearth.xform.code.jdbc.core.*;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GJSqlParserStatement;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GSqlStatement;
import jp.co.kccs.greenearth.xform.code.jdbc.core.metadata.GXFormScriptMetadata;
import jp.co.kccs.greenearth.xform.code.jdbc.core.metadata.GXFormScriptMetadataImpl;
import net.sf.jsqlparser.JSQLParserException;
import net.sf.jsqlparser.parser.CCJSqlParserUtil;
import org.junit.Assert;
import org.junit.Test;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static jp.co.kccs.greenearth.framework.jdbc.GQueryAssistants.select;
import static jp.co.kccs.greenearth.xform.code.jdbc.core.util.GJdbcToolsUtil.convertExpressionFactorToString;

/**
 * {@link jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts.GSqlStatement2SelectWhereHandler}のテストケース.<br>
 *
 * @create GEF_NEXT_DATE
 * @author KCSS yangfeng
 * @since GEF_NEXT_VERSION
 */
public class GSqlStatement2SelectWhereHandlerTest {

    /**
     * {@link GSqlStatement2SelectWhereHandler#handle(GEntitySelect, GSqlStatement)} のテスト.<br>
     * <br>
     * 検索条件が未指定の場合、空白のハンドルの返却されること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleNoWhere() throws JSQLParserException {

        GEntitySelect entitySelect = select("TestTable");

        String sql = "SELECT geframe.TestTable.name FROM geframe.TestTable TestTable " ;
        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));

        Map<String, GEntity> entitys = new HashMap<>();
        entitys.put("TestTable", entitySelect.getEntity());

        GXFormScriptMetadata jdbcMetadata = new GXFormScriptMetadataImpl();
        jdbcMetadata.setEntities(entitys);

        statement.setMetadata(jdbcMetadata);

        Assert.assertEquals(null, entitySelect.getWhereExpression());

        GSqlStatement2SelectWhereHandler handle = new GSqlStatement2SelectWhereHandler();
        handle.handle(entitySelect, statement);

        Assert.assertEquals(null, entitySelect.getWhereExpression());

    }

    /**
     * {@link GSqlStatement2SelectWhereHandler#handle(GEntitySelect, GSqlStatement)} のテスト.<br>
     * <br>
     * 主キーを検索条件として指定した場合、返却されるGEntitySelectに
     * GPKWhereExpressionを確認すること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleWherePK() throws JSQLParserException {

        GEntitySelect entitySelect = select("TestTable");
        String sql = "SELECT geframe.TestTable.name FROM geframe.TestTable WHERE geframe.TestTable.objectID = ? AND geframe.TestTable.ID = ?";
        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));

        GXFormScriptMetadata jdbcMetadata = new GXFormScriptMetadataImpl();
        Map<String, GEntity> entitys = new HashMap<>();
        entitys.put("TestTable", entitySelect.getEntity());
        jdbcMetadata.setEntities(entitys);
        statement.setMetadata(jdbcMetadata);
        statement.setApiType(new GCompoundApiImpl(null, GWhereApi.WHERE_PK));

        Assert.assertEquals(null, entitySelect.getWhereExpression());

        GSqlStatement2SelectWhereHandler handle = new GSqlStatement2SelectWhereHandler();
        handle.handle(entitySelect, statement);

        Assert.assertEquals(GPKWhereExpression.class, entitySelect.getWhereExpression().getClass());

        GPKWhereExpression gpkWhereExpression = (GPKWhereExpression) entitySelect.getWhereExpression();
        Assert.assertEquals(false, gpkWhereExpression.isUseRecord());
        Assert.assertEquals(2, gpkWhereExpression.getPrimaryKeys().length);

    }

    /**
     * {@link GSqlStatement2SelectWhereHandler#handle(GEntitySelect, GSqlStatement)} のテスト.<br>
     * <br>
     * ユニークキーを検索条件として指定した場合、返却されるGEntitySelectに
     * GUKWhereExpressionを確認すること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleWhereUK() throws JSQLParserException {

        GEntitySelect entitySelect = select("TestTable");

        String sql = "SELECT geframe.TestTable.ID FROM geframe.TestTable " +
                "WHERE geframe.TestTable.objectID = ? AND geframe.TestTable.name = ?";
        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));

        GXFormScriptMetadata jdbcMetadata = new GXFormScriptMetadataImpl();
        Map<String, GEntity> entitys = new HashMap<>();
        entitys.put("TestTable", entitySelect.getEntity());
        jdbcMetadata.setEntities(entitys);
        statement.setMetadata(jdbcMetadata);
        statement.setApiType(new GCompoundApiImpl(null, GWhereApi.WHERE_UK));

        Assert.assertEquals(null, entitySelect.getWhereExpression());

        GSqlStatement2SelectWhereHandler handle = new GSqlStatement2SelectWhereHandler();
        handle.handle(entitySelect, statement);

        Assert.assertEquals(GUKWhereExpression.class, entitySelect.getWhereExpression().getClass());

        GUKWhereExpression gukWhereExpression = (GUKWhereExpression) entitySelect.getWhereExpression();
        Assert.assertEquals(false, gukWhereExpression.isUseRecord());
        Assert.assertEquals("itemNAKey", gukWhereExpression.getUniqueKeyName());
        Assert.assertEquals(2, gukWhereExpression.getUniqueKeys().length);

    }

    /**
     * {@link GSqlStatement2SelectWhereHandler#handle(GEntitySelect, GSqlStatement)} のテスト.<br>
     * <br>
     * 任意の検索条件を指定した場合、返却されるGEntitySelectに
     * WhereExpressionを確認すること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleWhere() throws JSQLParserException {

        GEntitySelect entitySelect = select("TestTable");

        String sql = "SELECT geframe.TestTable.ID FROM geframe.TestTable " +
                "WHERE geframe.TestTable.updatedDT = ? AND geframe.TestTable.name = ?";
        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));

        GXFormScriptMetadata.WhereColumnAttribute whereColumnAttribute = new GXFormScriptMetadataImpl.WhereColumnAttributeImpl();
        whereColumnAttribute.setOptional(true);

        GListMap<GColumn, GXFormScriptMetadata.WhereColumnAttribute> columns = new GListMapImpl<>();

        GXFormScriptMetadata jdbcMetadata = new GXFormScriptMetadataImpl();
        jdbcMetadata.setWhereColumns(columns);

        Map<String, GEntity> entitys = new HashMap<>();
        entitys.put("TestTable", entitySelect.getEntity());
        jdbcMetadata.setEntities(entitys);
        statement.setMetadata(jdbcMetadata);
        statement.setApiType(new GCompoundApiImpl(null, GWhereApi.WHERE));

        Assert.assertEquals(null, entitySelect.getWhereExpression());

        GSqlStatement2SelectWhereHandler handle = new GSqlStatement2SelectWhereHandler();
        handle.handle(entitySelect, statement);

        Assert.assertEquals(GAssembledFactorExpression.class, entitySelect.getWhereExpression().getClass());

        GAssembledFactorExpression expression = (GAssembledFactorExpression) entitySelect.getWhereExpression();
        Assert.assertEquals("$(\"TestTable.updatedDT = ?\").AND(\"TestTable.name = ?\")", convertExpressionFactorToString((expression).getRootFactor(), 0, null));

    }
    /**
     * {@link GSqlStatement2SelectWhereHandler#handle(GEntitySelect, GSqlStatement)} のテスト.<br>
     * <br>
     * 主キーを検索条件として指定して、GSqlStatementにEntitiesを設定していない場合、返却されるGEntitySelectに
     * WhereExpressionを確認すること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleWhereMainEntityIsNull() throws JSQLParserException {

        GEntitySelect entitySelect = select("TestTable");
        String sql = "SELECT geframe.TestTable.name FROM geframe.TestTable WHERE geframe.TestTable.objectID = ? AND geframe.TestTable.ID = ?";
        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));

        statement.setApiType(new GCompoundApiImpl(null, GWhereApi.WHERE_PK));

        Assert.assertEquals(null, entitySelect.getWhereExpression());

        GSqlStatement2SelectWhereHandler handle = new GSqlStatement2SelectWhereHandler();
        handle.handle(entitySelect, statement);

        Assert.assertEquals(GAssembledFactorExpression.class, entitySelect.getWhereExpression().getClass());

        GAssembledFactorExpression expression = (GAssembledFactorExpression) entitySelect.getWhereExpression();
        Assert.assertEquals("$(\"TestTable.objectID = ?\").AND(\"TestTable.ID = ?\")", convertExpressionFactorToString((expression).getRootFactor(), 0, null));

    }
}