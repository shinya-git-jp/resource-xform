package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts;

import jp.co.kccs.greenearth.commons.GFrameworkUtils;
import jp.co.kccs.greenearth.commons.collection.GListMap;
import jp.co.kccs.greenearth.commons.collection.GListMapImpl;
import jp.co.kccs.greenearth.framework.jdbc.GAssembledFactorExpression;
import jp.co.kccs.greenearth.framework.jdbc.entity.*;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GColumn;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GEntity;
import jp.co.kccs.greenearth.xform.code.jdbc.configuration.GCodeTransformSetting;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GLikeType;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GTrimType;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GJSqlParserStatement;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GSqlStatement;
import jp.co.kccs.greenearth.xform.code.jdbc.core.metadata.GXFormScriptMetadata;
import jp.co.kccs.greenearth.xform.code.jdbc.core.metadata.GXFormScriptMetadataImpl;
import jp.co.kccs.greenearth.xform.configuration.GXFormSettingHolder;
import net.sf.jsqlparser.JSQLParserException;
import net.sf.jsqlparser.parser.CCJSqlParserUtil;
import org.junit.Assert;
import org.junit.Test;

import java.util.HashMap;
import java.util.Map;

import static jp.co.kccs.greenearth.framework.jdbc.GQueryAssistants.select;
import static jp.co.kccs.greenearth.xform.code.jdbc.core.util.GJdbcToolsUtil.convertExpressionFactorToString;

/**
 * {@link jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts.GSqlStatement2SelectJoinHandler}のテストケース.<br>
 *
 * @create GEF_NEXT_DATE
 * @author KCSS yangfeng
 * @since GEF_NEXT_VERSION
 */
public class GSqlStatement2SelectJoinHandlerTest {

    /**
     * {@link GSqlStatement2SelectJoinHandler#handle(GEntitySelect, GSqlStatement)} のテスト.<br>
     * <br>
     * InnerJoinかつInnerJoin条件はForeignKeyである、JOIN_MODEが"false"の場合、
     * GEntitySelectにJoin条件内容(GExpressionJoinData)を確認すること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleInnerJoinFK_jionModeIsFalse() throws JSQLParserException {

        GXFormSettingHolder.getSetting(GCodeTransformSetting.class).setUseForeignKey(false);
        GEntitySelect entitySelect = select("TestJoinTable");
        Assert.assertEquals(0, entitySelect.getJoinList().size());

        String sql = "SELECT TestJoinTable.testFloat FROM geframe.TestJoinTable TestJoinTable INNER JOIN geframe.TestTable TestTable " +
                "ON TestJoinTable.name=TestTable.name AND TestJoinTable.ID=TestTable.ID";
        
        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));
        GXFormScriptMetadata jdbcMetadata = new GXFormScriptMetadataImpl();

        Map<String, GEntity> entitys = new HashMap<>();
        entitys.put("TestJoinTable", entitySelect.getEntity());
        jdbcMetadata.setEntities(entitys);
        statement.setMetadata(jdbcMetadata);

        GSqlStatement2SelectJoinHandler handle = new GSqlStatement2SelectJoinHandler();
        handle.handle(entitySelect, statement);

        Assert.assertEquals(1, entitySelect.getJoinList().size());

        GExpressionJoinData joinData = (GExpressionJoinData) entitySelect.getJoinList().get(0);
        Assert.assertEquals(GJoinData.JoinType.INNER_JOIN, joinData.getJoinType());
        Assert.assertEquals("TestTable", joinData.getJoinEntity().getName());

        Assert.assertEquals("$(\"TestJoinTable.name = TestTable.name\").AND(\"TestJoinTable.ID = TestTable.ID\")",
                convertExpressionFactorToString(((GAssembledFactorExpression)joinData.getExpression()).getRootFactor(), 0, null));

        GFrameworkUtils.refleshProperty();

    }
    /**
     * {@link GSqlStatement2SelectJoinHandler#handle(GEntitySelect, GSqlStatement)} のテスト.<br>
     * <br>
     * InnerJoinかつInnerJoin条件はForeignKeyである、JOIN_MODEが"true"の場合、
     * GEntitySelectにJoin条件内容(GForeignKeyJoinData)を確認すること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleInnerJoinFK_jionModeIsTrue() throws JSQLParserException {
        GXFormSettingHolder.getSetting(GCodeTransformSetting.class).setUseForeignKey(true);
        GEntitySelect entitySelect = select("TestJoinTable");
        Assert.assertEquals(0, entitySelect.getJoinList().size());

        String sql = "SELECT TestJoinTable.testFloat FROM geframe.TestJoinTable TestJoinTable INNER JOIN geframe.TestTable TestTable " +
                "ON TestJoinTable.name=TestTable.name AND TestJoinTable.ID=TestTable.ID";

        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));
        GXFormScriptMetadata jdbcMetadata = new GXFormScriptMetadataImpl();

        Map<String, GEntity> entitys = new HashMap<>();
        entitys.put("TestJoinTable", entitySelect.getEntity());
        jdbcMetadata.setEntities(entitys);
        statement.setMetadata(jdbcMetadata);

        GSqlStatement2SelectJoinHandler handle = new GSqlStatement2SelectJoinHandler();
        handle.handle(entitySelect, statement);

        Assert.assertEquals(1, entitySelect.getJoinList().size());

        GForeignKeyJoinData joinData = (GForeignKeyJoinData) entitySelect.getJoinList().get(0);
        Assert.assertEquals(GJoinData.JoinType.INNER_JOIN, joinData.getJoinType());
        Assert.assertEquals("TestTable", joinData.getJoinEntity().getName());

        Assert.assertEquals(2, joinData.getForeignKey().getJoinColumns().size());
        Assert.assertEquals("testJoinForeignKey", joinData.getForeignKey().getName());
        GFrameworkUtils.refleshProperty();

    }

    /**
     * {@link GSqlStatement2SelectJoinHandler#handle(GEntitySelect, GSqlStatement)} のテスト.<br>
     * <br>
     * LeftOuterかつLeftOuterJoin条件はForeignKeyである場合、GEntitySelectにJoin条件内容を確認すること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleLeftOuterJoinFK() throws JSQLParserException {

        GEntitySelect entitySelect = select("TestJoinTable");
        Assert.assertEquals(0, entitySelect.getJoinList().size());

        String sql = "SELECT TestJoinTable.testFloat FROM geframe.TestJoinTable TestJoinTable LEFT OUTER JOIN geframe.TestTable TestTable " +
                "ON TestJoinTable.name=TestTable.name AND TestJoinTable.ID=TestTable.ID";

        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));
        GXFormScriptMetadata jdbcMetadata = new GXFormScriptMetadataImpl();

        Map<String, GEntity> entitys = new HashMap<>();
        entitys.put("TestJoinTable", entitySelect.getEntity());
        jdbcMetadata.setEntities(entitys);
        statement.setMetadata(jdbcMetadata);

        GSqlStatement2SelectJoinHandler handle = new GSqlStatement2SelectJoinHandler();
        handle.handle(entitySelect, statement);

        Assert.assertEquals(1, entitySelect.getJoinList().size());

        GForeignKeyJoinData joinData = (GForeignKeyJoinData) entitySelect.getJoinList().get(0);
        Assert.assertEquals(GJoinData.JoinType.LEFT_OUTER_JOIN, joinData.getJoinType());
        Assert.assertEquals("TestTable", joinData.getJoinEntity().getName());

        Assert.assertEquals(2, joinData.getForeignKey().getJoinColumns().size());
        Assert.assertEquals("testJoinForeignKey", joinData.getForeignKey().getName());

    }

    /**
     * {@link GSqlStatement2SelectJoinHandler#handle(GEntitySelect, GSqlStatement)} のテスト.<br>
     * <br>
     * LeftOuterかつLeftOuterJoin条件はForeignKeyである場合、GEntitySelectにJoin条件内容を確認すること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleRightOuterJoinFK() throws JSQLParserException {

        GEntitySelect entitySelect = select("TestJoinTable");
        Assert.assertEquals(0, entitySelect.getJoinList().size());

        String sql = "SELECT TestJoinTable.testFloat FROM geframe.TestJoinTable TestJoinTable RIGHT OUTER JOIN geframe.TestTable TestTable " +
                "ON TestJoinTable.name=TestTable.name AND TestJoinTable.ID=TestTable.ID";

        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));
        GXFormScriptMetadata jdbcMetadata = new GXFormScriptMetadataImpl();

        Map<String, GEntity> entitys = new HashMap<>();
        entitys.put("TestJoinTable", entitySelect.getEntity());
        jdbcMetadata.setEntities(entitys);
        statement.setMetadata(jdbcMetadata);

        GSqlStatement2SelectJoinHandler handle = new GSqlStatement2SelectJoinHandler();
        handle.handle(entitySelect, statement);

        Assert.assertEquals(1, entitySelect.getJoinList().size());

        GForeignKeyJoinData joinData = (GForeignKeyJoinData) entitySelect.getJoinList().get(0);
        Assert.assertEquals(GJoinData.JoinType.RIGHT_OUTER_JOIN, joinData.getJoinType());
        Assert.assertEquals("TestTable", joinData.getJoinEntity().getName());

        Assert.assertEquals(2, joinData.getForeignKey().getJoinColumns().size());
        Assert.assertEquals("testJoinForeignKey", joinData.getForeignKey().getName());

    }

    /**
     * {@link GSqlStatement2SelectJoinHandler#handle(GEntitySelect, GSqlStatement)} のテスト.<br>
     * <br>
     * InnerJoinかつInnerJoin条件はForeignKeyではない場合、GEntitySelectにJoin条件内容を確認すること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleInnerJoinExp() throws JSQLParserException {

        GEntitySelect entitySelect = select("TestJoinTable");
        Assert.assertEquals(0, entitySelect.getJoinList().size());

        String sql = "SELECT TestJoinTable.testFloat FROM geframe.TestJoinTable TestJoinTable INNER JOIN geframe.TestTable TestTable " +
                "ON TestJoinTable.name=TestTable.name";

        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));

        GXFormScriptMetadata.WhereColumnAttribute whereColumnAttribute = new GXFormScriptMetadataImpl.WhereColumnAttributeImpl();
        whereColumnAttribute.setTrimColumn(GTrimType.LEFT);
        whereColumnAttribute.setTrimValue(GTrimType.LEFT);
        whereColumnAttribute.setLikeType(GLikeType.LIKE_PART);
        whereColumnAttribute.setOptional(true);

        GListMap<GColumn, GXFormScriptMetadata.WhereColumnAttribute> columns = new GListMapImpl<>();
        GXFormScriptMetadata jdbcMetadata = new GXFormScriptMetadataImpl();
        jdbcMetadata.setWhereColumns(columns);

        Map<String, GEntity> entitys = new HashMap<>();
        entitys.put("TestJoinTable", entitySelect.getEntity());
        jdbcMetadata.setEntities(entitys);
        statement.setMetadata(jdbcMetadata);

        GSqlStatement2SelectJoinHandler handle = new GSqlStatement2SelectJoinHandler();
        handle.handle(entitySelect, statement);

        Assert.assertEquals(1, entitySelect.getJoinList().size());

        GExpressionJoinData joinData = (GExpressionJoinData) entitySelect.getJoinList().get(0);
        Assert.assertEquals(GJoinData.JoinType.INNER_JOIN, joinData.getJoinType());
        Assert.assertEquals("TestTable", joinData.getJoinEntity().getName());

        Assert.assertEquals("$(\"TestJoinTable.name = TestTable.name\")",
                convertExpressionFactorToString(((GAssembledFactorExpression)joinData.getExpression()).getRootFactor(), 0, null));

    }

    /**
     * {@link GSqlStatement2SelectJoinHandler#handle(GEntitySelect, GSqlStatement)} のテスト.<br>
     * <br>
     * LeftOuterJoinかつLeftOuterJoin条件はForeignKeyではない場合、GEntitySelectにJoin条件内容を確認すること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleLeftOuterJoinExp() throws JSQLParserException {

        GEntitySelect entitySelect = select("TestJoinTable");
        Assert.assertEquals(0, entitySelect.getJoinList().size());

        String sql = "SELECT TestJoinTable.testFloat FROM geframe.TestJoinTable TestJoinTable LEFT OUTER JOIN geframe.TestTable TestTable " +
                "ON TestJoinTable.name=TestTable.name";

        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));

        GXFormScriptMetadata.WhereColumnAttribute whereColumnAttribute = new GXFormScriptMetadataImpl.WhereColumnAttributeImpl();
        whereColumnAttribute.setTrimColumn(GTrimType.LEFT);
        whereColumnAttribute.setTrimValue(GTrimType.LEFT);
        whereColumnAttribute.setLikeType(GLikeType.LIKE_PART);
        whereColumnAttribute.setOptional(true);

        GListMap<GColumn, GXFormScriptMetadata.WhereColumnAttribute> columns = new GListMapImpl<>();

        GXFormScriptMetadata jdbcMetadata = new GXFormScriptMetadataImpl();
        jdbcMetadata.setWhereColumns(columns);

        Map<String, GEntity> entitys = new HashMap<>();
        entitys.put("TestJoinTable", entitySelect.getEntity());
        jdbcMetadata.setEntities(entitys);
        statement.setMetadata(jdbcMetadata);

        GSqlStatement2SelectJoinHandler handle = new GSqlStatement2SelectJoinHandler();
        handle.handle(entitySelect, statement);

        Assert.assertEquals(1, entitySelect.getJoinList().size());

        GExpressionJoinData joinData = (GExpressionJoinData) entitySelect.getJoinList().get(0);
        Assert.assertEquals(GJoinData.JoinType.LEFT_OUTER_JOIN, joinData.getJoinType());
        Assert.assertEquals("TestTable", joinData.getJoinEntity().getName());

        Assert.assertEquals("$(\"TestJoinTable.name = TestTable.name\")",
                convertExpressionFactorToString(((GAssembledFactorExpression)joinData.getExpression()).getRootFactor(), 0, null));

    }

    /**
     * {@link GSqlStatement2SelectJoinHandler#handle(GEntitySelect, GSqlStatement)} のテスト.<br>
     * <br>
     * LeftOuterJoinかつLeftOuterJoin条件はForeignKeyではない場合、GEntitySelectにJoin条件内容を確認すること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleRightOuterJoinExp() throws JSQLParserException {

        GEntitySelect entitySelect = select("TestJoinTable");
        Assert.assertEquals(0, entitySelect.getJoinList().size());

        String sql = "SELECT TestJoinTable.testFloat FROM geframe.TestJoinTable TestJoinTable RIGHT OUTER JOIN geframe.TestTable TestTable " +
                "ON TestJoinTable.ID=TestTable.ID";

        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));

        GXFormScriptMetadata.WhereColumnAttribute whereColumnAttribute = new GXFormScriptMetadataImpl.WhereColumnAttributeImpl();
        whereColumnAttribute.setTrimColumn(GTrimType.LEFT);
        whereColumnAttribute.setTrimValue(GTrimType.LEFT);
        whereColumnAttribute.setLikeType(GLikeType.LIKE_PART);
        whereColumnAttribute.setOptional(true);

        GListMap<GColumn, GXFormScriptMetadata.WhereColumnAttribute> columns = new GListMapImpl<>();

        GXFormScriptMetadata jdbcMetadata = new GXFormScriptMetadataImpl();
        jdbcMetadata.setWhereColumns(columns);

        Map<String, GEntity> entitys = new HashMap<>();
        entitys.put("TestJoinTable", entitySelect.getEntity());
        jdbcMetadata.setEntities(entitys);
        statement.setMetadata(jdbcMetadata);

        GSqlStatement2SelectJoinHandler handle = new GSqlStatement2SelectJoinHandler();
        handle.handle(entitySelect, statement);

        Assert.assertEquals(1, entitySelect.getJoinList().size());

        GExpressionJoinData joinData = (GExpressionJoinData) entitySelect.getJoinList().get(0);
        Assert.assertEquals(GJoinData.JoinType.RIGHT_OUTER_JOIN, joinData.getJoinType());
        Assert.assertEquals("TestTable", joinData.getJoinEntity().getName());

        Assert.assertEquals("TestJoinTable.ID = TestTable.ID",
                ((GAssembledFactorExpression)joinData.getExpression()).getRootFactor().getCondition());

    }

    /**
     * {@link GSqlStatement2SelectJoinHandler#handle(GEntitySelect, GSqlStatement)} のテスト.<br>
     * <br>
     * JOIN条件を設定していない場合、GEntitySelectにJoin条件内容（空白）を確認すること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleNoJoin() throws JSQLParserException {

        GEntitySelect entitySelect = select("TestJoinTable");
        Assert.assertEquals(0, entitySelect.getJoinList().size());

        String sql = "SELECT TestJoinTable.testFloat FROM geframe.TestJoinTable TestJoinTable ";

        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));

        GSqlStatement2SelectJoinHandler handle = new GSqlStatement2SelectJoinHandler();
        handle.handle(entitySelect, statement);

        Assert.assertEquals(0, entitySelect.getJoinList().size());

    }
}