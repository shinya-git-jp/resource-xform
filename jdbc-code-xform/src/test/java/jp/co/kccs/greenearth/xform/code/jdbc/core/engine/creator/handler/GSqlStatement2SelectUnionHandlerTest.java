package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler;


import jp.co.kccs.greenearth.commons.GFrameworkUtils;
import jp.co.kccs.greenearth.commons.collection.GPair;
import jp.co.kccs.greenearth.framework.jdbc.GAssembledFactorExpression;
import jp.co.kccs.greenearth.framework.jdbc.GSelect;
import jp.co.kccs.greenearth.framework.jdbc.GStringExpression;
import jp.co.kccs.greenearth.framework.jdbc.entity.*;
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

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static jp.co.kccs.greenearth.framework.jdbc.GQueryAssistants.select;

/**
 * {@link jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.GSqlStatement2SelectUnionHandler}のテストケース.<br>
 *
 * @create GEF_NEXT_DATE
 * @author KCSS yangfeng
 * @since GEF_NEXT_VERSION
 */
public class GSqlStatement2SelectUnionHandlerTest {

    /**
     * {@link GSqlStatement2SelectUnionHandler#canHandle(GSqlStatement)} のテスト.<br>
     * <br>
     * Unionなしのsql文により、返却されるハンドル結果にunion内容がないことを確認する。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleNoUnion()  throws JSQLParserException {

        GEntitySelect entitySelect = select("TestJoinTable");

        String sql = "SELECT sub1.ID, sub1.name FROM geframe.TestJoinTable sub1 ";
        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));

        GXFormScriptMetadata jdbcMetadata = new GXFormScriptMetadataImpl();

        Map<String, GEntity> entitys = new HashMap<>();
        entitys.put("TestJoinTable", entitySelect.getEntity());
        jdbcMetadata.setEntities(entitys);
        statement.setMetadata(jdbcMetadata);

        GSqlStatement2SelectUnionHandler gSelect2CodeHandler = GFrameworkUtils.getComponent(GSqlStatement2SelectUnionHandler.class.getName());
        Assert.assertEquals(null, gSelect2CodeHandler.handle(statement));

    }

    /**
     * {@link GSqlStatement2SelectUnionHandler#canHandle(GSqlStatement)} のテスト.<br>
     * <br>
     * Unionのsql文により、返却されるハンドル結果にunion内容を確認する。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleUnion()  throws JSQLParserException {

        GEntitySelect entitySelect = select("TestJoinTable");

        String sql = "SELECT sub1.ID,sub1.name FROM geframe.TestJoinTable sub1 " +
                "WHERE sub1.updatedDT = ? " +
                "UNION SELECT sub2.ID,sub2.name FROM geframe.TestJoinTable sub2 WHERE sub2.name = ? "+
                "UNION ALL SELECT sub3.ID,sub3.name FROM geframe.TestJoinTable sub3 WHERE sub3.name = ? ";
        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));

        GXFormScriptMetadata jdbcMetadata = new GXFormScriptMetadataImpl();

        Map<String, GEntity> entitys = new HashMap<>();
        entitys.put("TestJoinTable", entitySelect.getEntity());
        jdbcMetadata.setEntities(entitys);
        statement.setMetadata(jdbcMetadata);
        statement.setApiType(new GCompoundApiImpl(GTerminatorApi.FIND_LIST, GWhereApi.WHERE));

        GSqlStatement2SelectUnionHandler gSelect2CodeHandler = GFrameworkUtils.getComponent(GSqlStatement2SelectUnionHandler.class.getName());
        GEntitySelect entitySelectReturn = gSelect2CodeHandler.handle(statement);

        Assert.assertEquals(GAssembledFactorExpression.class, entitySelectReturn.getWhereExpression().getClass());

        GAssembledFactorExpression expression = (GAssembledFactorExpression) entitySelectReturn.getWhereExpression();
        Assert.assertEquals("sub1.updatedDT = ?", expression.getRootFactor().getCondition());

        List<GPair<GSelect<?>, Boolean>>  unionList = entitySelectReturn.getUnionList();
        Assert.assertEquals(2, unionList.size());

        Assert.assertTrue(!unionList.get(0).getSecond());
        GXFormEntitySelect gxFormEntitySelect1 = (GXFormEntitySelect) unionList.get(0).getFirst();
        Assert.assertEquals(2, gxFormEntitySelect1.getSelectColumns().size());

        Assert.assertTrue(unionList.get(1).getSecond());
        GXFormEntitySelect gxFormEntitySelect2 = (GXFormEntitySelect) unionList.get(1).getFirst();
        Assert.assertEquals(2, gxFormEntitySelect2.getSelectColumns().size());

    }

}