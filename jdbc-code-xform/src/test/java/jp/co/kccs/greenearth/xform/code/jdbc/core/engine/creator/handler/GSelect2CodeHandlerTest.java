package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler;

import jp.co.kccs.greenearth.commons.GFrameworkUtils;
import jp.co.kccs.greenearth.framework.jdbc.GQuery;
import jp.co.kccs.greenearth.framework.jdbc.entity.GEntitySelect;
import jp.co.kccs.greenearth.framework.jdbc.entity.GEntitySelectImpl;
import jp.co.kccs.greenearth.framework.jdbc.entity.GXFormEntitySelect;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GEntityImpl;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GCompoundApiImpl;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GTerminatorApi;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GWhereApi;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GJSqlParserStatement;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GSqlStatement;
import net.sf.jsqlparser.JSQLParserException;
import net.sf.jsqlparser.parser.CCJSqlParserUtil;
import org.junit.Assert;
import org.junit.Test;

import static jp.co.kccs.greenearth.framework.jdbc.GQueryAssistants.*;

/**
 * {@link jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.GSelect2CodeHandler}のテストケース.<br>
 *
 * @create GEF_NEXT_DATE
 * @author KCSS yangfeng
 * @since GEF_NEXT_VERSION
 */
public class GSelect2CodeHandlerTest {
    /**
     * {@link GSelect2CodeHandler#canHandle(GQuery, GSqlStatement)} のテスト.<br>
     * <br>
     * エンティティ―を利用するcanHandleの結果Trueが返却されること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testCanHandle()  throws JSQLParserException {

        GEntitySelect entitySelect = new GEntitySelectImpl();
        entitySelect.init(new GEntityImpl("selectEntity"), "");

        String sql = "SELECT * FROM geframe.TestJoinTable";
        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));

        GSelect2CodeHandler gSelect2CodeHandler = GFrameworkUtils.getComponent(GSelect2CodeHandler.class.getName());

        Assert.assertEquals(true, gSelect2CodeHandler.canHandle(entitySelect, statement));

    }

    /**
     * {@link GSelect2CodeHandler#canHandle(GQuery, GSqlStatement)} のテスト.<br>
     * <br>
     * エンティティ―を利用するselectのハンドルが返却されること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandle()  throws JSQLParserException {

        GEntitySelect union020 = select("TestJoinTable", "union020").fields("ID")
                .where(exp($("#union020.name = ?"), "A03name"));

        GXFormEntitySelect xFormEntitySelect020 = new GXFormEntitySelect(union020, "union020");

        GEntitySelect entitySelect = select("TestJoinTable","jTable").fields("ID")
                .innerJoinFK("testJoinForeignKey", "table", new Object[] {"15", "name"})
                .where(exp($("#jTable.name = ?"), "name"))
                .groupBy("jTable.ID")
                .having(exp($("#jTable.ID in (?, ?)"), "A02", "A04"))
                .orderBy(asc("jTable.ID"))
                .distinct()
                .union(xFormEntitySelect020);

        String sql = "SELECT DISTINCT jTable.ID FROM geframe.TestJoinTable jTable " +
                "INNER JOIN geframe.TestTable table ON jTable.ID = table.ID AND jTable.name = table.name " +
                "where jTable.name = 'name' GROUP BY jTable.ID HAVING jTable.ID in ('A02', 'A04')  ORDER BY jTable.ID " +
                "UNION SELECT union020.ID FROM geframe.TestJoinTable union020 WHERE union020.name = 'A03name' ";

        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));

        statement.setApiType(new GCompoundApiImpl(GTerminatorApi.FIND_LIST, GWhereApi.WHERE));

        GSelect2CodeHandler gSelect2CodeHandler = GFrameworkUtils.getComponent(GSelect2CodeHandler.class.getName());

        Assert.assertEquals("" + System.lineSeparator() +
                "Object[] whereParamsunion020 = new Object[]{};" + System.lineSeparator() +
                "GEntitySelect union020 = select(\"TestJoinTable\", \"union020\")" + System.lineSeparator() +
                ".fields(col(\"TestJoinTable.ID\"))" + System.lineSeparator() +
                ".where(exp($(\"#union020.name = ?\"), whereParamsunion020));" + System.lineSeparator() +
                "Object[] havingParam = new Object[]{,};" + System.lineSeparator() +
                "Object[] whereParams = new Object[]{};" + System.lineSeparator() +
                "Object[] joinParamstable = new Object[]{,};" + System.lineSeparator() +
                "List<GRecord> result = select(\"TestJoinTable\", \"jTable\")" + System.lineSeparator() +
                ".fields(col(\"TestJoinTable.ID\"),col(\"TestTable.objectID\"),col(\"TestTable.name\"),col(\"TestTable.registeredDT\"),col(\"TestTable.updatedDT\"),col(\"TestTable.exclusiveFG\"),col(\"TestTable.testChar\"),col(\"TestTable.testBoolean\"),col(\"TestTable.testNumeric\"),col(\"TestTable.testShort\"),col(\"TestTable.testInteger\"),col(\"TestTable.testLong\"),col(\"TestTable.testFloat\"),col(\"TestTable.testDouble\"),col(\"TestTable.testText\"))" + System.lineSeparator() +
                ".distinct()" + System.lineSeparator() +
                ".groupBy(col(\"TestJoinTable.ID\"))" + System.lineSeparator() +
                ".innerJoinFK(\"testJoinForeignKey\", \"table\",joinParamstable)" + System.lineSeparator() +
                ".having(exp($(\"#jTable.ID in (?, ?)\"), havingParams))" + System.lineSeparator() +
                ".orderBy(asc(\"TestJoinTable.ID\"))" + System.lineSeparator() +
                ".where(exp($(\"#jTable.name = ?\"), whereParams))" + System.lineSeparator() +
                ".union(union020)" + System.lineSeparator() +
                ".findList();", gSelect2CodeHandler.handle(entitySelect, statement).getApiCode());

    }
}