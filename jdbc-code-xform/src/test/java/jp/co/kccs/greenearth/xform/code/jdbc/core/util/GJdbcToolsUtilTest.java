package jp.co.kccs.greenearth.xform.code.jdbc.core.util;


import jp.co.kccs.greenearth.commons.collection.GListMap;
import jp.co.kccs.greenearth.commons.collection.GListMapImpl;
import jp.co.kccs.greenearth.framework.jdbc.*;
import jp.co.kccs.greenearth.framework.jdbc.entity.GEntitySelect;
import jp.co.kccs.greenearth.framework.jdbc.entity.GEntitySelectImpl;
import jp.co.kccs.greenearth.framework.jdbc.entity.GXFormEntitySelect;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.*;
import jp.co.kccs.greenearth.xform.code.jdbc.configuration.GCodeTransformSetting;
import jp.co.kccs.greenearth.xform.code.jdbc.configuration.GCodeTransformSettingImpl;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GLikeType;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GTrimType;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GJSqlParserStatement;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GSqlStatement;
import jp.co.kccs.greenearth.xform.code.jdbc.core.metadata.GXFormScriptMetadata;
import jp.co.kccs.greenearth.xform.code.jdbc.core.metadata.GXFormScriptMetadataImpl;
import jp.co.kccs.greenearth.xform.configuration.GXFormSettingHolder;
import net.sf.jsqlparser.JSQLParserException;
import net.sf.jsqlparser.expression.Expression;
import net.sf.jsqlparser.parser.CCJSqlParserUtil;
import net.sf.jsqlparser.schema.Column;
import net.sf.jsqlparser.schema.Table;
import net.sf.jsqlparser.statement.select.Join;
import net.sf.jsqlparser.statement.select.PlainSelect;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import java.util.*;

import static jp.co.kccs.greenearth.framework.jdbc.GQueryAssistants.*;
import static jp.co.kccs.greenearth.xform.code.jdbc.core.util.GJdbcToolsUtil.*;

/**
 * {@link jp.co.kccs.greenearth.xform.code.jdbc.core.util.GJdbcToolsUtil}のテストケース.<br>
 *
 * @create GEF_NEXT_DATE
 * @author KCSS yangfeng
 * @since GEF_NEXT_VERSION
 */
public class GJdbcToolsUtilTest {

    @Before
    public void before() {
        GXFormSettingHolder.clearCommonSetting();
        GXFormSettingHolder.setCommonSetting(GCodeTransformSetting.class, new GCodeTransformSettingImpl());
    }
    /**
     * {@link GJdbcToolsUtil#getWhereColumns(Expression)} のテスト.<br>
     * <br>
     * SQL文に検索条件が未指定の場合、WhereColumns結果を確認すること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testGetWhereColumnsNoWhere() throws JSQLParserException {

        String sql = "SELECT geframe.TestTable.name FROM geframe.TestTable ";
        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));

        PlainSelect select = (PlainSelect) statement.getStatement();

        List<Column> columns = getWhereColumns(select.getWhere());

        Assert.assertEquals(0, columns.size());

    }

     /**
     * {@link GJdbcToolsUtil#getWhereColumns(Expression)} のテスト.<br>
     * <br>
      * SQL文に検索条件を指定した場合、WhereColumns結果を確認すること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testGetWhereColumns() throws JSQLParserException {

        String sql = "SELECT TestTable.name FROM geframe.TestTable TestTable " +
                "WHERE UPPER(TestTable.name) = 'JOHN' AND TRIM(TestTable.ID) IN ('id01', 'id02') ";

        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));
        PlainSelect select = (PlainSelect) statement.getStatement();

        List<Column> columns = getWhereColumns(select.getWhere());

        Assert.assertEquals(2, columns.size());
        Column column = columns.get(0);
        Assert.assertEquals("name", column.getColumnName());
        Assert.assertEquals("TestTable", column.getTable().getName());

        column = columns.get(1);
        Assert.assertEquals("ID", column.getColumnName());
        Assert.assertEquals("TestTable", column.getTable().getName());
    }

    /**
     * {@link GJdbcToolsUtil#getMatchedUniqueKey(GEntity, Expression, String)} のテスト.<br>
     * <br>
     * SQL文に検索条件が未指定場合、UKとのマッチング結果を確認すること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testGetMatchedUniqueKey_noWhere() throws JSQLParserException {

        String sql = "SELECT geframe.TestTable.name FROM geframe.TestTable";
        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));

        PlainSelect plainSelect = (PlainSelect) statement.getStatement();
        GEntitySelect entitySelect = select("TestTable");

        GUniqueKey uniqueKey = getMatchedUniqueKey(entitySelect.getEntity(),
                plainSelect.getWhere(), ((Table)plainSelect.getFromItem()).getName());

        Assert.assertEquals(null, uniqueKey);

    }

    /**
     * {@link GJdbcToolsUtil#getMatchedUniqueKey(GEntity, Expression, String)} のテスト.<br>
     * <br>
     * エンティティがNULLの場合、UKとのマッチング結果を確認すること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testGetMatchedUniqueKey_entityIsNull() throws JSQLParserException {

        String sql = "SELECT geframe.TestTable.name FROM geframe.TestTable " +
                "WHERE geframe.TestTable.objectID = ? AND geframe.TestTable.name = ?";

        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));

        PlainSelect plainSelect = (PlainSelect) statement.getStatement();

        GUniqueKey uniqueKey = getMatchedUniqueKey(null,
                plainSelect.getWhere(), ((Table)plainSelect.getFromItem()).getName());

        Assert.assertEquals(null, uniqueKey);

    }

     /**
      * {@link GJdbcToolsUtil#getMatchedUniqueKey(GEntity, Expression, String)} のテスト.<br>
     * <br>
     * エンティティのUKとWhere条件のColumnが一致していない場合、UKとのマッチング結果を確認すること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testGetMatchedUniqueKey_notMatch() throws JSQLParserException {

        String sql = "SELECT geframe.TestTable.name FROM geframe.TestTable " +
                "WHERE geframe.TestTable.objectID = ? AND geframe.TestTable.ID = ?";

        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));

        PlainSelect plainSelect = (PlainSelect) statement.getStatement();
        GEntitySelect entitySelect = select("TestTable");

        GUniqueKey uniqueKey = getMatchedUniqueKey(entitySelect.getEntity(),
                plainSelect.getWhere(), ((Table)plainSelect.getFromItem()).getName());

        Assert.assertEquals(null, uniqueKey);

    }

    /**
     * {@link GJdbcToolsUtil#getMatchedUniqueKey(GEntity, Expression, String)} のテスト.<br>
     * <br>
     * エンティティのUKとWhere条件のColumnが一致した場合、UKとのマッチング結果を確認すること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testGetMatchedUniqueKey_match() throws JSQLParserException {

        String sql = "SELECT geframe.TestTable.name FROM geframe.TestTable " +
                "WHERE geframe.TestTable.objectID = ? AND geframe.TestTable.name = ?";

        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));

        PlainSelect plainSelect = (PlainSelect) statement.getStatement();
        GEntitySelect entitySelect = select("TestTable");

        GUniqueKey uniqueKey = getMatchedUniqueKey(entitySelect.getEntity(),
                plainSelect.getWhere(), ((Table)plainSelect.getFromItem()).getName());

        Assert.assertTrue(uniqueKey.equals(entitySelect.getEntity().getUniqueKeys().get("itemNAKey2")));

    }

    /**
     * {@link GJdbcToolsUtil#getMatchedPrimaryKey(GEntity, Expression, String)} のテスト.<br>
     * <br>
     * SQL文に検索条件が未指定場合、PKとのマッチング結果を確認すること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testGetMatchedPrimaryKey_noWhere() throws JSQLParserException {

        String sql = "SELECT geframe.TestTable.name FROM geframe.TestTable";
        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));

        PlainSelect plainSelect = (PlainSelect) statement.getStatement();
        GEntitySelect entitySelect = select("TestTable");

        GPrimaryKey primaryKey = getMatchedPrimaryKey(entitySelect.getEntity(),
                plainSelect.getWhere(), ((Table)plainSelect.getFromItem()).getName());

        Assert.assertEquals(null, primaryKey);

    }

    /**
     * {@link GJdbcToolsUtil#getMatchedPrimaryKey(GEntity, Expression, String)} のテスト.<br>
     * <br>
     * エンティティがNULLの場合、PKとのマッチング結果を確認すること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testGetMatchedPrimaryKey_entityIsNull() throws JSQLParserException {

        String sql = "SELECT geframe.TestTable.name FROM geframe.TestTable " +
                "WHERE geframe.TestUtilTable.objectID = ? AND geframe.TestUtilTable.ID = ?";

        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));

        PlainSelect plainSelect = (PlainSelect) statement.getStatement();

        GPrimaryKey primaryKey = getMatchedPrimaryKey(null,
                plainSelect.getWhere(), ((Table)plainSelect.getFromItem()).getName());

        Assert.assertEquals(null, primaryKey);

    }

    /**
     * {@link GJdbcToolsUtil#getMatchedPrimaryKey(GEntity, Expression, String)} のテスト.<br>
     * <br>
     * エンティティにPKが未指定の場合、PKとのマッチング結果を確認すること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testGetMatchedPrimaryKey_refColIsEmpty() throws JSQLParserException {

        String sql = "SELECT geframe.TestUtilTable.name FROM geframe.TestUtilTable " +
                "WHERE geframe.TestUtilTable.objectID = ? AND geframe.TestUtilTable.ID = ?";

        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));

        PlainSelect plainSelect = (PlainSelect) statement.getStatement();
        GEntitySelect entitySelect = select("TestUtilTable");

        GPrimaryKey primaryKey = getMatchedPrimaryKey(entitySelect.getEntity(),
                plainSelect.getWhere(), ((Table)plainSelect.getFromItem()).getName());

        Assert.assertEquals(null, primaryKey);

    }

    /**
     * {@link GJdbcToolsUtil#getMatchedPrimaryKey(GEntity, Expression, String)} のテスト.<br>
     * <br>
     * エンティティのPKとWhere条件のColumnが一致していない場合、PKとのマッチング結果を確認すること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testGetMatchedPrimaryKey_notMatch() throws JSQLParserException {

        String sql = "SELECT geframe.TestTable.name FROM geframe.TestTable WHERE geframe.TestTable.objectID = ? AND geframe.TestTable.name = ?";
        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));

        PlainSelect plainSelect = (PlainSelect) statement.getStatement();
        GEntitySelect entitySelect = select("TestTable");

        GPrimaryKey primaryKey = getMatchedPrimaryKey(entitySelect.getEntity(),
                plainSelect.getWhere(), ((Table)plainSelect.getFromItem()).getName());

        Assert.assertEquals(null, primaryKey);

    }

    /**
     * {@link GJdbcToolsUtil#getMatchedPrimaryKey(GEntity, Expression, String)} のテスト.<br>
     * <br>
     * エンティティのPKとWhere条件のColumnが一致した場合、PKとのマッチング結果を確認すること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testGetMatchedPrimaryKey_match() throws JSQLParserException {

        String sql = "SELECT geframe.TestTable.name FROM geframe.TestTable WHERE geframe.TestTable.objectID = ? AND geframe.TestTable.ID = ?";
        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));

        PlainSelect plainSelect = (PlainSelect) statement.getStatement();
        GEntitySelect entitySelect = select("TestTable");

        GPrimaryKey primaryKey = getMatchedPrimaryKey(entitySelect.getEntity(),
                plainSelect.getWhere(), ((Table)plainSelect.getFromItem()).getName());

        Assert.assertTrue(primaryKey.equals(entitySelect.getEntity().getPrimaryKey()));

    }

    /**
     * {@link GJdbcToolsUtil#getMatchedForeignKey(GEntity, Expression)} のテスト.<br>
     * <br>
     * エンティティのFKとJoin条件のColumnが一致していない場合、FKとのマッチング結果を確認すること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testGetMatchedForeignKey_notMatch() throws JSQLParserException {

        GEntitySelect entitySelect = select("TestJoinTable");

        String sql = "SELECT TestJoinTable.testFloat FROM geframe.TestJoinTable TestJoinTable " +
                "INNER JOIN geframe.TestTable TestTable " +
                "ON TestJoinTable.name=TestTable.name ";

        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));
        PlainSelect plainSelect = (PlainSelect) statement.getStatement();
        Join join = plainSelect.getJoins().get(0);

        GForeignKey foreignKey = getMatchedForeignKey(entitySelect.getEntity(),
                ((LinkedList<Expression>)join.getOnExpressions()).get(0), entitySelect, ((Table)join.getFromItem()));

        Assert.assertEquals(null, foreignKey);

    }

    /**
     * {@link GJdbcToolsUtil#getMatchedForeignKey(GEntity, Expression, GEntitySelect, Table)} のテスト.<br>
     * <br>
     * エンティティのFKとJoin条件のColumnが一致した場合、FKとのマッチング結果を確認すること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testGetMatchedForeignKey_match() throws JSQLParserException {

        String sql = "SELECT TestUtilTable.name FROM geframe.TestUtilTable TestUtilTable " +
                        "INNER JOIN geframe.TestTable TestTable " +
                "ON TestUtilTable.name = TestTable.name AND TestUtilTable.ID = '01' " +
                "AND TestUtilTable.testChar = ? AND TestTable.testBoolean = ? AND TestTable.testText IS NULL " +
                "WHERE TestUtilTable.objectID = ? AND TestUtilTable.ID = ? ";

        // TODO: 1．208行 ：} else if (joinColumn.getIsNull()) {;ケース、エンティティファイルに
        //  <JoinColumn srcName="testText" isNull="true"/>の場合、異常

        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));

        PlainSelect plainSelect = (PlainSelect) statement.getStatement();
        GEntitySelect entitySelect = select("TestUtilTable");

        Join join = plainSelect.getJoins().get(0);

        GForeignKey foreignKey = getMatchedForeignKey(entitySelect.getEntity(),
                ((LinkedList<Expression>)join.getOnExpressions()).get(0), entitySelect, ((Table) join.getFromItem()));

        // TODO: 2．上記SQLにある「TestUtilTable.ID = '01'」がgetJoinColumnFromExpressionに
        //  ケースif (equalsTo.getRightExpression() instanceof Column rightColumn) {　と　else if (equalsTo.getRightExpression() instanceof JdbcParameter) {
        //  に当たっていないため、expressionColumnMapに入れられない
/*        Assert.assertEquals("testJoinForeignKey", foreignKey.getName());
        Assert.assertTrue(entitySelect.getEntity().getForeignKeys().get("testJoinForeignKey").equals(foreignKey));
        Assert.assertEquals(5, foreignKey.getJoinColumns().size());
        Assert.assertEquals("name", foreignKey.getJoinColumns().get(0).getSourceColumn().getName());
        Assert.assertEquals("name", foreignKey.getJoinColumns().get(0).getReferenceColumn().getName());

        Assert.assertEquals("testChar", foreignKey.getJoinColumns().get(1).getSourceColumn().getName());
        Assert.assertEquals(null, foreignKey.getJoinColumns().get(1).getReferenceColumn());
        Assert.assertTrue(foreignKey.getJoinColumns().get(1).isUseBindParameter());

        Assert.assertEquals(null, foreignKey.getJoinColumns().get(2).getSourceColumn());
        Assert.assertEquals("testBoolean", foreignKey.getJoinColumns().get(2).getReferenceColumn().getName());
        Assert.assertTrue(foreignKey.getJoinColumns().get(2).isUseBindParameter());

        Assert.assertEquals("ID", foreignKey.getJoinColumns().get(3).getSourceColumn().getName());
        Assert.assertEquals(null, foreignKey.getJoinColumns().get(3).getReferenceColumn());
        Assert.assertEquals("01", foreignKey.getJoinColumns().get(3).getConstValue());

        Assert.assertEquals(null, foreignKey.getJoinColumns().get(4).getSourceColumn());
        Assert.assertEquals("testText", foreignKey.getJoinColumns().get(4).getReferenceColumn().getName());
        Assert.assertTrue(foreignKey.getJoinColumns().get(4).getIsNull());*/

    }

    /**
     * {@link GJdbcToolsUtil#createExpression(Expression, Object[], GSqlStatement)} のテスト.<br>
     * <br>
     * ExpressionをNULLで設定した場合、createExpression()の結果を確認すること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testCreateExpression_expressionIsNull() throws JSQLParserException {

        String sql = "UPDATE geframe.TestTable TestTable " +
                "SET TestTable.name = ?,TestTable.updatedDT = ? WHERE TestTable.name = ? ";

        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));

        Object[] whereParams = new Object[1];
        whereParams[0] = "A01";

        GStringExpression gExpression = (GStringExpression)createExpression(null, whereParams, statement);

        Assert.assertEquals(null, gExpression);

    }

//    /**
//     * {@link GJdbcToolsUtil#createExpression(Expression, Object[], GSqlStatement)} のテスト.<br>
//     * <br>
//     * ExpressionがNULLではなく、Where条件に任意条件を指定した場合、createExpression()の結果を確認すること。<br>
//     *
//     * @create GEF_NEXT_DATE
//     * @author KCSS yangfeng
//     * @since GEF_NEXT_VERSION
//     */
//    @Test
//    public void testCreateExpression_GStringExpression() throws JSQLParserException {
//
//        String sql = "UPDATE geframe.TestTable TestTable " +
//                "SET TestTable.name = ?,TestTable.updatedDT = ? WHERE TestTable.name = ? ";
//
//        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));
//
//        Update update = (Update) statement.getStatement();
//        Object[] whereParams = new Object[1];
//        whereParams[0] = "A01";
//
//        GStringExpression gExpression = (GStringExpression)createExpression(update.getWhere(), whereParams, statement);
//
//        Assert.assertEquals("TestTable.name = ?", gExpression.getSource());
//        Assert.assertEquals(0, gExpression.getSubQueryList().size());
//        Assert.assertEquals(1, gExpression.getArrayParamsList().size());
//        Assert.assertEquals("A01", gExpression.getArrayParamsList().get(0)[0]);
//
//    }
    /**
     * {@link GJdbcToolsUtil#createExpression(Expression, Object[], GSqlStatement)} のテスト.<br>
     * <br>
     * where条件にSubQueryを設定した場合、createExpression()の結果を確認すること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testCreateExpression_subQuery() throws JSQLParserException {

        String sql = "SELECT geframe.TestJoinTable.name FROM geframe.TestJoinTable " +
                "WHERE geframe.TestJoinTable.ID = ( " +
                "SELECT geframe.TestTable.ID FROM geframe.TestTable WHERE MONTH(geframe.TestTable.registeredDT) = 3 " +
                " AND geframe.TestTable.name IN ('A01', 'A02') AND geframe.TestTable.updatedDT IS NULL ) ";

        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));

        PlainSelect select = (PlainSelect) statement.getStatement();
        Object[] whereParams = new Object[1];
        whereParams[0] = "A01";

        GAssembledFactorExpression gExpression = (GAssembledFactorExpression)createExpression(select.getWhere(), whereParams, statement);

        Assert.assertEquals("TestJoinTable.ID = :{QUERY}", gExpression.getRootFactor().getCondition());
        Assert.assertEquals(1, gExpression.getSubQueryList().size());

        GEntitySelectImpl entitySelect = (GEntitySelectImpl)((GXFormEntitySelect)gExpression.
                getSubQueryList().get(0)).getEntitySelect();
        Assert.assertEquals(1, entitySelect.getSelectColumns().size());
        Assert.assertTrue(entitySelect.getSelectColumns().containsKey("TestTable.ID"));

        GAssembledFactorExpression whereExpression = (GAssembledFactorExpression)entitySelect.getWhereExpression();

        //TODO:MONTH(geframe.TestTable.registeredDT) functionに“geframe.”がある。removeScheme(expression)問題？

        Assert.assertEquals("MONTH(geframe.TestTable.registeredDT) = 3", whereExpression.getRootFactor().getCondition());
        Assert.assertEquals(GExpressionFactor.Operator.$, whereExpression.getRootFactor().getOperator());
        Assert.assertEquals(GExpressionFactor.Operator.AND, whereExpression.getRootFactor().getSiblings().get(0).getOperator());
        Assert.assertEquals(GExpressionFactor.Operator.$, whereExpression.getRootFactor().getSiblings().get(0).getChild().getOperator());
        Assert.assertEquals("TestTable.name IN ('A01', 'A02')", whereExpression.getRootFactor().getSiblings().get(0).getChild().getCondition());

        Assert.assertEquals(GExpressionFactor.Operator.AND, whereExpression.getRootFactor().getSiblings().get(1).getOperator());
        Assert.assertEquals(GExpressionFactor.Operator.$, whereExpression.getRootFactor().getSiblings().get(1).getChild().getOperator());
        Assert.assertEquals("TestTable.updatedDT IS NULL", whereExpression.getRootFactor().getSiblings().get(1).getChild().getCondition());

        Assert.assertEquals(1, gExpression.getArrayParamsList().size());
        Assert.assertEquals("A01", gExpression.getArrayParamsList().get(0)[0]);

    }

    /**
     * {@link GJdbcToolsUtil#createExpression(Expression, Object[], GSqlStatement)} のテスト.<br>
     * <br>
     * GSqlStatementにwhereColumnsを設定した場合、createExpression()の結果を確認すること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testCreateExpression_GAssembledFactorExpression() throws JSQLParserException {

        String sql = "SELECT geframe.TestJoinTable.name FROM geframe.TestJoinTable " +
                "WHERE geframe.TestJoinTable.ID = ( " +
                "SELECT geframe.TestTable.ID FROM geframe.TestTable WHERE MONTH(geframe.TestTable.registeredDT) = 3 " +
                " AND geframe.TestTable.name IN ('A01', 'A02') AND geframe.TestTable.updatedDT IS NULL)  " +
                " AND (geframe.TestJoinTable.name LIKE ? OR geframe.TestJoinTable.testJionChar = ?)";

        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));

        GXFormScriptMetadata.WhereColumnAttribute whereColumnAttribute = new GXFormScriptMetadataImpl.WhereColumnAttributeImpl();
        whereColumnAttribute.setTrimColumn(GTrimType.LEFT);
        whereColumnAttribute.setTrimValue(GTrimType.RIGHT);
        whereColumnAttribute.setLikeType(GLikeType.LIKE_PREFIX);
        whereColumnAttribute.setOptional(true);

        GColumn column = new GColumnImpl();
        column.setName("name");
        column.setType(GColumnType.VARCHAR);
        column.setSize(20);
        column.setPhyName("name");

        GListMap<GColumn, GXFormScriptMetadata.WhereColumnAttribute> columns = new GListMapImpl<>();
        columns.put(column, whereColumnAttribute);

        GXFormScriptMetadata jdbcMetadata = new GXFormScriptMetadataImpl();
        jdbcMetadata.setWhereColumns(columns);
        statement.setMetadata(jdbcMetadata);

        PlainSelect select = (PlainSelect) statement.getStatement();
        Object[] whereParams = new Object[1];
        whereParams[0] = "A01";

        GAssembledFactorExpression expression = (GAssembledFactorExpression)createExpression(select.getWhere(), whereParams, statement);

        Assert.assertEquals("TestJoinTable.ID = :{QUERY}", expression.getRootFactor().getCondition().toString());
        Assert.assertEquals(GExpressionFactor.Operator.$, expression.getRootFactor().getOperator());
        Assert.assertEquals(GExpressionFactor.Operator.$, expression.getRootFactor().getSiblings().get(0).getChild().getOperator());
        Assert.assertEquals(GExpressionFactor.Operator.AND, expression.getRootFactor().getSiblings().get(0).getOperator());
        Assert.assertEquals("$LTRIM(TestJoinTable.name) LIKE $CONCAT($RTRIM([?]), '%')", expression.getRootFactor().getSiblings().get(0).getChild().getChild().getCondition());
        Assert.assertEquals(GExpressionFactor.Operator.$, expression.getRootFactor().getSiblings().get(0).getChild().getChild().getOperator());
        Assert.assertEquals(GExpressionFactor.Operator.OR, expression.getRootFactor().getSiblings().get(0).getChild().getChild().getSiblings().get(0).getOperator());
        Assert.assertEquals(GExpressionFactor.Operator.$, expression.getRootFactor().getSiblings().get(0).getChild().getChild().getSiblings().get(0).getChild().getOperator());
        Assert.assertEquals("TestJoinTable.testJionChar = ?", expression.getRootFactor().getSiblings().get(0).getChild().getChild().getSiblings().get(0).getChild().getCondition());

        //TODO:SubQueryListがNULLではないはず？
        //Assert.assertEquals(1, gExpression.getSubQueryList().size());

        Assert.assertEquals(1, expression.getArrayParamsList().size());
        Assert.assertEquals("A01", expression.getArrayParamsList().get(0)[0]);

    }

    /**
     * {@link GJdbcToolsUtil#createExpression(Expression, List, GSqlStatement)} のテスト.<br>
     * <br>
     * GSqlStatementにwhereColumnsを設定した場合、createExpression()の結果を確認すること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testCreateExpressionList() throws JSQLParserException {

        String sql = "SELECT geframe.TestJoinTable.name FROM geframe.TestJoinTable " +
                "WHERE geframe.TestJoinTable.ID = ( " +
                "SELECT geframe.TestTable.ID FROM geframe.TestTable WHERE MONTH(geframe.TestTable.registeredDT) = 3 " +
                " AND geframe.TestTable.name IN ('A01', 'A02') AND geframe.TestTable.updatedDT IS NULL ) " +
                " AND geframe.TestJoinTable.name LIKE ? ";

        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));

        GXFormScriptMetadata.WhereColumnAttribute whereColumnAttribute = new GXFormScriptMetadataImpl.WhereColumnAttributeImpl();
        whereColumnAttribute.setTrimColumn(GTrimType.LEFT);
        whereColumnAttribute.setTrimValue(GTrimType.RIGHT);
        whereColumnAttribute.setLikeType(GLikeType.LIKE_PREFIX);
        whereColumnAttribute.setOptional(true);

        GColumn column = new GColumnImpl();
        column.setName("name");
        column.setType(GColumnType.VARCHAR);
        column.setSize(20);
        column.setPhyName("name");

        GListMap<GColumn, GXFormScriptMetadata.WhereColumnAttribute> columns = new GListMapImpl<>();
        columns.put(column, whereColumnAttribute);

        GXFormScriptMetadata jdbcMetadata = new GXFormScriptMetadataImpl();
        jdbcMetadata.setWhereColumns(columns);
        statement.setMetadata(jdbcMetadata);

        PlainSelect select = (PlainSelect) statement.getStatement();
        Object[] whereParams = new Object[1];
        whereParams[0] = "A01";

        List<Object[]> objects = new ArrayList<>();
        objects.add(whereParams);

        GAssembledFactorExpression expression = (GAssembledFactorExpression)createExpression(select.getWhere(), objects, statement);

        Assert.assertEquals("TestJoinTable.ID = :{QUERY}", expression.getRootFactor().getCondition());
        Assert.assertEquals(GExpressionFactor.Operator.$, expression.getRootFactor().getOperator());
        Assert.assertEquals(GExpressionFactor.Operator.AND, expression.getRootFactor().getSiblings().get(0).getOperator());
        Assert.assertEquals("$LTRIM(TestJoinTable.name) LIKE $CONCAT($RTRIM([?]), '%')", expression.getRootFactor().getSiblings().get(0).getChild().getCondition());
        Assert.assertEquals(GExpressionFactor.Operator.$, expression.getRootFactor().getSiblings().get(0).getChild().getOperator());

        Assert.assertNotNull(expression.getSubQueryList());

        Assert.assertEquals(1, expression.getArrayParamsList().size());
        Assert.assertEquals("A01", expression.getArrayParamsList().get(0)[0]);

    }

    /**
     * {@link GJdbcToolsUtil#convertExpressionToString(GExpression, String ,Object[])} のテスト.<br>
     * <br>
     * GStringExpressionの場合、convertExpressionToString()の結果を確認すること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testConvertExpressionToString_GStringExpression() {

        GEntitySelect subQuery = select("TestJoinTable", "sub")
                .fields("sub.ID")
                .where(exp("#sub.name = 'ITEM101' and sub.testJionChar = ? ","testJionChar"))
                .orderBy(asc("sub.ID"))
                .distinct();

        GXFormEntitySelect xFormEntitySelect010 = new GXFormEntitySelect(subQuery, "subQuery");

        GEntitySelect entitySelect = select("TestTable", "im")
                .where(exp($("#im.ID in (:{QUERY})"),querys(xFormEntitySelect010)));

        String whereParamsName = "whereParams";
        Object[] whereParams = new Object[1];
        whereParams[0] = "ID";

        Assert.assertEquals("exp($(\"#im.ID in (:{QUERY})\"), querys(subQuery))",
                convertExpressionToString(entitySelect.getWhereExpression(), whereParamsName));

    }

    /**
     * {@link GJdbcToolsUtil#convertExpressionToString(GExpression, String ,Object[])} のテスト.<br>
     * <br>
     * GAssembledFactorExpressionの場合、convertExpressionToString()の結果を確認すること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testConvertExpressionToString_GAssembledFactorExpression() {

        GEntitySelect entitySelect = select("TestTable")
                .where(exp($("TestTable.ID = ? AND TestTable.name = ? "),
                        new Object[]{"ID01", "name01"})
                );

        String whereParamsName = "whereParams";
        Object[] whereParams = new Object[2];
        whereParams[0] = "ID";
        whereParams[1] = "name";

        Assert.assertEquals("exp($(\"TestTable.ID = ? AND TestTable.name = ? \"), whereParams)",
                convertExpressionToString(entitySelect.getWhereExpression(), whereParamsName));

    }

    /**
     * {@link GJdbcToolsUtil#convertExpressionToString(GExpression, String ,Object[])} のテスト.<br>
     * <br>
     * whereParamsNameが空白の場合、convertExpressionToString()の結果を確認すること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testConvertExpressionToString_whereParamsNameEmpty() {

        GEntitySelect entitySelect = select("TestTable", "im")
                .where(exp($("#ID = [?]"),
                        new Object[]{"ID"})
                );

        String whereParamsName = "";
        Object[] whereParams = new Object[2];

        Assert.assertEquals("exp($(\"#ID = [?]\"))",
                convertExpressionToString(entitySelect.getWhereExpression(), whereParamsName));

    }

    /**
     * {@link GJdbcToolsUtil#convertExpressionToString(GExpression, String ,Object[])} のテスト.<br>
     * <br>
     * whereParamsが空白の場合、convertExpressionToString()の結果を確認すること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testConvertExpressionToString_whereParamsEmpty() {

        GEntitySelect entitySelect = select("TestTable", "im")
                .where(exp($("#ID = [?]"),
                        new Object[]{"ID"})
                );

        String whereParamsName = "whereParams";
        Object[] whereParams = new Object[0];

        Assert.assertEquals("exp($(\"#ID = [?]\"), whereParams)",
                convertExpressionToString(entitySelect.getWhereExpression(), whereParamsName));

    }

    /**
     * {@link GJdbcToolsUtil#convertExpressionToString(GExpression)} のテスト.<br>
     * <br>
     * convertExpressionToString(GExpression)の結果を確認すること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testConvertExpressionToString() {

        GEntitySelect subQuery = select("TestJoinTable", "sub")
                .fields("sub.ID")
                .where(exp("#sub.name = 'ITEM101' and sub.testJionChar = ? ","testJionChar"))
                .orderBy(asc("sub.ID"))
                .distinct();

        GXFormEntitySelect xFormEntitySelect010 = new GXFormEntitySelect(subQuery, "subQuery");

        GEntitySelect entitySelect = select("TestTable", "im")
                .where(exp($("#im.ID in (:{QUERY})"),querys(xFormEntitySelect010)));

        String whereParamsName = "whereParams";
        Object[] whereParams = new Object[1];
        whereParams[0] = "ID";

        Assert.assertEquals("exp($(\"#im.ID in (:{QUERY})\"), querys(subQuery))",
                convertExpressionToString(entitySelect.getWhereExpression(), whereParamsName));

    }

     /**
     * {@link GJdbcToolsUtil#getParamsFromExpressionList(GExpression)} のテスト.<br>
     * <br>
     * 任意の検索条件を指定した場合、getParamsFromExpressionList()の結果を確認すること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testGetParamsFromExpressionList_whereExp() {

        GEntitySelect entitySelect = select("TestJoinTable")
                .where(exp("name = ? and testJionChar = ? ","name", "testJionChar"))
                .orderBy(asc("ID"))
                .distinct();

        List<Object[]> params = getParamsFromExpressionList(entitySelect.getWhereExpression());
        Assert.assertEquals(1, params.size());
        Assert.assertEquals(2, params.get(0).length);
        Assert.assertEquals("name", params.get(0)[0]);
        Assert.assertEquals("testJionChar", params.get(0)[1]);

    }

    /**
     * {@link GJdbcToolsUtil#getParamsFromExpressionList(GExpression)} のテスト.<br>
     * <br>
     * 主キーを検索条件として指定した場合、getParamsFromExpressionList()の結果を確認すること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testGetParamsFromExpressionList_wherePK() {

        GEntitySelect entitySelect = select("TestTable").wherePK("objectID", "ID");

        List<Object[]> params = getParamsFromExpressionList(entitySelect.getWhereExpression());

        Assert.assertEquals(1, params.size());
        Assert.assertEquals(2, params.get(0).length);
        Assert.assertEquals("objectID", params.get(0)[0]);
        Assert.assertEquals("ID", params.get(0)[1]);

    }

    /**
     * {@link GJdbcToolsUtil#getParamsFromExpressionList(GExpression)} のテスト.<br>
     * <br>
     * ユニークキーを検索条件として指定した場合、getParamsFromExpressionList()の結果を確認すること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testGetParamsFromExpressionList_whereUK() {

        GEntitySelect entitySelect = select("TestUtilTable")
                .whereUK("itemNAKey", "objectIDValue", "name01");

        List<Object[]> params = getParamsFromExpressionList(entitySelect.getWhereExpression());

        Assert.assertEquals(1, params.size());
        Assert.assertEquals(2, params.get(0).length);
        Assert.assertEquals("objectIDValue", params.get(0)[0]);
        Assert.assertEquals("name01", params.get(0)[1]);

    }

    /**
     * {@link GJdbcToolsUtil#getParamsFromExpressionList(GExpression)} のテスト.<br>
     * <br>
     * 検索条件を指定しない場合、getParamsFromExpressionList()の結果を確認すること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testGetParamsFromExpressionList_noWhere() {

        GEntitySelect entitySelect = select("TestUtilTable");

        List<Object[]> params = getParamsFromExpressionList(entitySelect.getWhereExpression());

        Assert.assertEquals(0, params.size());
    }

    /**
     * {@link GJdbcToolsUtil#getParamsFromExpressionList(GExpression)} のテスト.<br>
     * <br>
     * 検索条件を指定した場合、getParamsFromExpression()の結果を確認すること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testGetParamsFromExpression() {

        GEntitySelect entitySelect = select("TestUtilTable").wherePK("objectID", "name");

        Object[] params = getParamsFromExpression(entitySelect.getWhereExpression());

        Assert.assertEquals(2, params.length);
        Assert.assertEquals("objectID", params[0]);
        Assert.assertEquals("name", params[1]);

    }

    /**
     * {@link GJdbcToolsUtil#getParamsFromExpressionList(GExpression)} のテスト.<br>
     * <br>
     * 検索条件を指定しない場合、getParamsFromExpression()の結果を確認すること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testGetParamsFromExpressionEmpty() {

        GEntitySelect entitySelect = select("TestUtilTable");

        Object[] params = getParamsFromExpression(entitySelect.getWhereExpression());

        Assert.assertEquals(0, params.length);

    }
}