package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts;


import jp.co.kccs.greenearth.framework.jdbc.entity.GEntitySelect;
import jp.co.kccs.greenearth.framework.jdbc.entity.GXFormEntitySelect;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GApiType;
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
 * {@link jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts.GSelect2CodeSubQueryParamHandler}のテストケース.<br>
 *
 * @create GEF_NEXT_DATE
 * @author KCSS yangfeng
 * @since GEF_NEXT_VERSION
 */

public class GSelect2CodeSubQueryParamHandlerTest {
    /**
     * {@link GSelect2CodeSubQueryParamHandler#handle(GEntitySelect, GSqlStatement)} のテスト.<br>
     * <br>
     * Whereにサブクエリがある場合、ハンドル結果を確認する。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleWhere() throws JSQLParserException {

        GEntitySelect union020 = select("TestJoinTable", "union020").fields("ID")
                .where(exp($("#union020.name = ?"), "A03name"));

        GXFormEntitySelect xFormEntitySelect020 = new GXFormEntitySelect(union020, "union020");

        GEntitySelect subQuery = select("TestJoinTable", "sub")
                .fields("sub.ID")
                .innerJoinFK("testJoinForeignKey", "table", new Object[] {"15", "name"})
                .where(exp($("#sub.name = 'ITEM101' and sub.testJionChar = ? "),"testJionChar"))
                .groupBy("sub.ID")
                .having(exp($("#sub.ID in (?, ?)"), "A02", "A04"))
                .orderBy(asc("sub.ID"))
                .union(xFormEntitySelect020)
                .distinct();
        GXFormEntitySelect xFormEntitySelect010 = new GXFormEntitySelect(subQuery, "subQuery");

        GEntitySelect entitySelect = select("TestTable", "im")
                .where(exp($("#im.ID in (:{QUERY})"),querys(xFormEntitySelect010)));

        String sql = "SELECT * FROM TestJoinTable";
        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));
        statement.setApiType(new GCompoundApiImpl(GTerminatorApi.EXECUTE, GWhereApi.WHERE));

        GSelect2CodeSubQueryParamHandler handle = new GSelect2CodeSubQueryParamHandler();
        //TODO: [課題整理No.4]two "\n" ? 命名規則違反？：havingParamssubQuery、 whereParamssubQueryなど
        Assert.assertEquals("" + System.lineSeparator() +
                "" + System.lineSeparator() +
                "Object[] whereParamsunion020 = new Object[]{};" + System.lineSeparator() +
                "GEntitySelect union020 = select(\"TestJoinTable\", \"union020\")" + System.lineSeparator() +
                ".fields(col(\"TestJoinTable.ID\"))" + System.lineSeparator() +
                ".where(exp($(\"#union020.name = ?\"), whereParamsunion020));" + System.lineSeparator() +
                "Object[] havingParamssubQuery = new Object[]{,};" + System.lineSeparator() +
                "Object[] whereParamssubQuery = new Object[]{};" + System.lineSeparator() +
                "Object[] joinParamssubQuerytable = new Object[]{,};" + System.lineSeparator() +
                "GEntitySelect subQuery = select(\"TestJoinTable\", \"sub\")" + System.lineSeparator() +
                ".fields(col(\"TestJoinTable.ID\"),col(\"TestTable.objectID\"),col(\"TestTable.name\"),col(\"TestTable.registeredDT\"),col(\"TestTable.updatedDT\"),col(\"TestTable.exclusiveFG\"),col(\"TestTable.testChar\"),col(\"TestTable.testBoolean\"),col(\"TestTable.testNumeric\"),col(\"TestTable.testShort\"),col(\"TestTable.testInteger\"),col(\"TestTable.testLong\"),col(\"TestTable.testFloat\"),col(\"TestTable.testDouble\"),col(\"TestTable.testText\"))" + System.lineSeparator() +
                ".distinct()" + System.lineSeparator() +
                ".groupBy(col(\"TestJoinTable.ID\"))" + System.lineSeparator() +
                ".innerJoinFK(\"testJoinForeignKey\", \"table\",joinParamssubQuerytable)" + System.lineSeparator() +
                ".having(exp($(\"#sub.ID in (?, ?)\"), havingParamssubQuery))" + System.lineSeparator() +
                ".orderBy(asc(\"TestJoinTable.ID\"))" + System.lineSeparator() +
                ".union(union020)" + System.lineSeparator() +
                ".where(exp($(\"#sub.name = 'ITEM101' and sub.testJionChar = ? \"), whereParamssubQuery));", handle.handle(entitySelect, statement).getApiCode());

    }

    /**
     * {@link GSelect2CodeSubQueryParamHandler#handle(GEntitySelect, GSqlStatement)} のテスト.<br>
     * <br>
     * SelectColumnにサブクエリがある場合、ハンドル結果を確認する。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleSelectColumn() throws JSQLParserException {

        GEntitySelect subQuery1 = select("TestJoinTable", "sub1").fields("ID")
                .innerJoinFK("testJoinForeignKey", "table", new Object[] {"15", "name"})
                .where(exp($("#sub1.name = ?"), "A03name"))
                .groupBy("sub1.ID")
                .orderBy(asc("sub1.ID"))
                .distinct();

        GEntitySelect subQuery2 = select("TestJoinTable", "sub2").fields("name")
                .where(exp($("#sub2.ID = ?"), "ID01"))
                .groupBy("sub2.ID")
                .having(exp($("#sub2.ID in (?, ?)"), "A02", "A04"));

        GXFormEntitySelect xFormEntitySelect1 = new GXFormEntitySelect(subQuery1, "sub010");
        GXFormEntitySelect xFormEntitySelect2= new GXFormEntitySelect(subQuery2, "sub020");

        GEntitySelect entitySelect = select("TestJoinTable", "im")
                .fields(col(exp(":{QUERY}", querys(xFormEntitySelect1)), "ID"),
                        col(exp(":{QUERY}", querys(xFormEntitySelect2)), "name"))
                .innerJoinFK("testJoinForeignKey", "table", new Object[] {"15", "name"})
                .where(exp($("#im.name = ? "),"name"))
                .groupBy("im.ID")
                .having(exp($("#im.ID in (?, ?)"), "A02", "A04"))
                .orderBy(asc("im.ID"))
                .distinct();

        String sql = "SELECT * FROM TestJoinTable";
        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));
        statement.setApiType(new GCompoundApiImpl(GTerminatorApi.EXECUTE, GWhereApi.WHERE));

        GSelect2CodeSubQueryParamHandler handle = new GSelect2CodeSubQueryParamHandler();
        Assert.assertEquals("" + System.lineSeparator() +
                "Object[] whereParamssub010 = new Object[]{};" + System.lineSeparator() +
                "Object[] joinParamssub010table = new Object[]{,};" + System.lineSeparator() +
                "GEntitySelect sub010 = select(\"TestJoinTable\", \"sub1\")" + System.lineSeparator() +
                ".fields(col(\"TestJoinTable.ID\"),col(\"TestTable.objectID\"),col(\"TestTable.name\"),col(\"TestTable.registeredDT\"),col(\"TestTable.updatedDT\"),col(\"TestTable.exclusiveFG\"),col(\"TestTable.testChar\"),col(\"TestTable.testBoolean\"),col(\"TestTable.testNumeric\"),col(\"TestTable.testShort\"),col(\"TestTable.testInteger\"),col(\"TestTable.testLong\"),col(\"TestTable.testFloat\"),col(\"TestTable.testDouble\"),col(\"TestTable.testText\"))" + System.lineSeparator() +
                ".distinct()" + System.lineSeparator() +
                ".groupBy(col(\"TestJoinTable.ID\"))" + System.lineSeparator() +
                ".innerJoinFK(\"testJoinForeignKey\", \"table\",joinParamssub010table)" + System.lineSeparator() +
                ".orderBy(asc(\"TestJoinTable.ID\"))" + System.lineSeparator() +
                ".where(exp($(\"#sub1.name = ?\"), whereParamssub010));" + System.lineSeparator() +
                "Object[] havingParamssub020 = new Object[]{,};" + System.lineSeparator() +
                "Object[] whereParamssub020 = new Object[]{};" + System.lineSeparator() +
                "GEntitySelect sub020 = select(\"TestJoinTable\", \"sub2\")" + System.lineSeparator() +
                ".fields(col(\"TestJoinTable.name\"))" + System.lineSeparator() +
                ".groupBy(col(\"TestJoinTable.ID\"))" + System.lineSeparator() +
                ".having(exp($(\"#sub2.ID in (?, ?)\"), havingParamssub020))" + System.lineSeparator() +
                ".where(exp($(\"#sub2.ID = ?\"), whereParamssub020));", handle.handle(entitySelect, statement).getApiCode());
    }
}