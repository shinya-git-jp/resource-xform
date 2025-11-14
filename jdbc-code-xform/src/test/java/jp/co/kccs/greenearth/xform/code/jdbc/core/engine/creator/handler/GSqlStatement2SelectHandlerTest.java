package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler;


import jp.co.kccs.greenearth.commons.GFrameworkUtils;
import jp.co.kccs.greenearth.commons.collection.GListMap;
import jp.co.kccs.greenearth.commons.collection.GListMapImpl;
import jp.co.kccs.greenearth.framework.jdbc.*;
import jp.co.kccs.greenearth.framework.jdbc.entity.*;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GColumn;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GEntity;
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
import java.util.List;
import java.util.Map;

import static jp.co.kccs.greenearth.framework.jdbc.GQueryAssistants.select;
import static jp.co.kccs.greenearth.xform.code.jdbc.core.util.GJdbcToolsUtil.convertExpressionFactorToString;

/**
 * {@link jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.GSqlStatement2SelectHandler}のテストケース.<br>
 *
 * @create GEF_NEXT_DATE
 * @author KCSS yangfeng
 * @since GEF_NEXT_VERSION
 */
public class GSqlStatement2SelectHandlerTest {

    /**
     * {@link GSqlStatement2SelectHandler#canHandle(GSqlStatement)} のテスト.<br>
     * <br>
     * SELECTのsql文で、canHandleの結果Trueが返却されること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testCanHandle()  throws JSQLParserException {

        String sql = "SELECT * FROM geframe.TestJoinTable";
        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));

        GSqlStatement2SelectHandler gSelect2CodeHandler = GFrameworkUtils.getComponent(GSqlStatement2SelectHandler.class.getName());

        Assert.assertEquals(true, gSelect2CodeHandler.canHandle(statement));

    }

    /**
     * {@link GSqlStatement2SelectHandler#canHandle(GSqlStatement)} のテスト.<br>
     * <br>
     * SELECTのsql文により、返却されるハンドル結果のGEntitySelectにwhere&field&distinct&orderby&groupby
     * など内容を確認すること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandle()  throws JSQLParserException {

        GEntitySelect entitySelect = select("TestJoinTable");

        String sql = "SELECT TestJoinTable.name FROM geframe.TestJoinTable TestJoinTable " +
                "INNER JOIN geframe.TestTable TestTable ON TestJoinTable.name=TestTable.name " +
                "WHERE TestJoinTable.updatedDT = ? GROUP BY TestJoinTable.name ORDER BY TestJoinTable.ID";
        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));

        GXFormScriptMetadata.WhereColumnAttribute whereColumnAttribute = new GXFormScriptMetadataImpl.WhereColumnAttributeImpl();
        whereColumnAttribute.setOptional(true);

        GListMap<GColumn, GXFormScriptMetadata.WhereColumnAttribute> columns = new GListMapImpl<>();

        GXFormScriptMetadata jdbcMetadata = new GXFormScriptMetadataImpl();
        jdbcMetadata.setWhereColumns(columns);

        Map<String, GEntity> entitys = new HashMap<>();
        entitys.put("TestJoinTable", entitySelect.getEntity());
        jdbcMetadata.setEntities(entitys);
        statement.setMetadata(jdbcMetadata);

        statement.setApiType(new GCompoundApiImpl(null, GWhereApi.WHERE));
        GSqlStatement2SelectHandler gSelect2CodeHandler = GFrameworkUtils.getComponent(GSqlStatement2SelectHandler.class.getName());
        GEntitySelect entitySelectReturn = gSelect2CodeHandler.handle(statement);

        Assert.assertEquals(GAssembledFactorExpression.class, entitySelectReturn.getWhereExpression().getClass());

        GAssembledFactorExpression expression = (GAssembledFactorExpression) entitySelectReturn.getWhereExpression();
        Assert.assertEquals("$(\"TestJoinTable.updatedDT = ?\")", convertExpressionFactorToString((expression).getRootFactor(), 0, null));

        List<GSelectColumn> orderColumns = entitySelectReturn.getOrderColumns();
        Assert.assertEquals(1, orderColumns.size());
        Assert.assertEquals("ID", orderColumns.get(0).getColumn().getName());
        Assert.assertEquals(GSelectColumn.OrderType.ASC, orderColumns.get(0).getOrderType());

        Assert.assertEquals(1, entitySelectReturn.getJoinList().size());
        GExpressionJoinData joinData = (GExpressionJoinData) entitySelectReturn.getJoinList().get(0);
        Assert.assertEquals(GJoinData.JoinType.INNER_JOIN, joinData.getJoinType());
        Assert.assertEquals("TestTable", joinData.getJoinEntity().getName());
        Assert.assertEquals("TestJoinTable.name = TestTable.name",
                ((GAssembledFactorExpression)joinData.getExpression()).getRootFactor().getCondition());

        GSelectColumnList selectColumns = entitySelectReturn.getSelectColumns();
        Assert.assertEquals(1, selectColumns.size());

        Assert.assertTrue(selectColumns.containsKey("TestJoinTable.name"));

        List<GSelectColumn> groupColumns = entitySelectReturn.getGroupColumns();
        Assert.assertEquals(1, groupColumns.size());
        Assert.assertEquals("name",groupColumns.get(0).getColumn().getName());

    }

}