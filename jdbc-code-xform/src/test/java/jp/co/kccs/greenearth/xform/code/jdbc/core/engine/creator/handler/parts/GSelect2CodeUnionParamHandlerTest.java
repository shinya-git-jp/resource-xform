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
import static jp.co.kccs.greenearth.framework.jdbc.GQueryAssistants.col;

/**
 * {@link jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts.GSelect2CodeUnionParamHandler}のテストケース.<br>
 *
 * @create GEF_NEXT_DATE
 * @author KCSS yangfeng
 * @since GEF_NEXT_VERSION
 */
public class GSelect2CodeUnionParamHandlerTest {

    /**
     * {@link GSelect2CodeUnionParamHandler#handle(GEntitySelect, GSqlStatement)} のテスト.<br>
     * <br>
     * unionのハンドル結果を確認する。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandle() throws JSQLParserException {
        GEntitySelect union010 = select("TestJoinTable","union010")
                .fields(
                        col("union010.ID", "ID"),
                        col("union010.name", "name")
                )
                .innerJoinFK("testJoinForeignKey", "table", new Object[] {"15", "name"})
                .where(exp($("#union010.name = ?"), "name"))
                .groupBy("union010.ID")
                .orderBy(asc("union010.ID"));

        GEntitySelect union020 = select("TestJoinTable", "union020")
                .fields(
                        col("union020.ID", "ID"),
                        col("union020.name", "name")
                )
                .where(exp($("#union020.name = ?"), "A03name"));

        GXFormEntitySelect xFormEntitySelect010 = new GXFormEntitySelect(union010, "union010");
        GXFormEntitySelect xFormEntitySelect020 = new GXFormEntitySelect(union020, "union020");
        GEntitySelect entitySelect = select("TestJoinTable")
                .fields(
                        col("ID", "ID"),
                        col("name", "name")
                )
                .where(exp($("#name = ?"), "A01name"))
                .groupBy(col("name"))
                .union(xFormEntitySelect010)
                .unionAll(xFormEntitySelect020);

        String sql = "SELECT * FROM TestJoinTable";
        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));
        statement.setApiType(new GCompoundApiImpl(GTerminatorApi.EXECUTE, GWhereApi.WHERE));

        GSelect2CodeUnionParamHandler handle = new GSelect2CodeUnionParamHandler();

        //TODO: [課題整理No.14]handle()内output += getCodeHandler(unionEntitySelect).handle(unionEntitySelect, statement)
        // getCodeHandler返回值是new GApiCodeImpl(），output为String类型
        Assert.assertEquals("" + System.lineSeparator() +
                "Object[] whereParamsunion010 = new Object[]{};" + System.lineSeparator() +
                "Object[] joinParamsunion010table = new Object[]{,};" + System.lineSeparator() +
                "GEntitySelect union010 = select(\"TestJoinTable\", \"union010\")" + System.lineSeparator() +
                ".fields(col(\"TestJoinTable.ID\", \"ID\"),col(\"TestJoinTable.name\", \"name\"),col(\"TestTable.objectID\"),col(\"TestTable.registeredDT\"),col(\"TestTable.updatedDT\"),col(\"TestTable.exclusiveFG\"),col(\"TestTable.testChar\"),col(\"TestTable.testBoolean\"),col(\"TestTable.testNumeric\"),col(\"TestTable.testShort\"),col(\"TestTable.testInteger\"),col(\"TestTable.testLong\"),col(\"TestTable.testFloat\"),col(\"TestTable.testDouble\"),col(\"TestTable.testText\"))" + System.lineSeparator() +
                ".groupBy(col(\"TestJoinTable.ID\"))" + System.lineSeparator() +
                ".innerJoinFK(\"testJoinForeignKey\", \"table\",joinParamsunion010table)" + System.lineSeparator() +
                ".orderBy(asc(\"TestJoinTable.ID\"))" + System.lineSeparator() +
                ".where(exp($(\"#union010.name = ?\"), whereParamsunion010));" + System.lineSeparator() +
                "Object[] whereParamsunion020 = new Object[]{};" + System.lineSeparator() +
                "GEntitySelect union020 = select(\"TestJoinTable\", \"union020\")" + System.lineSeparator() +
                ".fields(col(\"TestJoinTable.ID\", \"ID\"),col(\"TestJoinTable.name\", \"name\"))" + System.lineSeparator() +
                ".where(exp($(\"#union020.name = ?\"), whereParamsunion020));", handle.handle(entitySelect, statement).getApiCode());
    }

    /**
     * {@link GSelect2CodeUnionParamHandler#handle(GEntitySelect, GSqlStatement)} のテスト.<br>
     * <br>
     * unionではない場合、ハンドル結果を確認する。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleNoUnion() throws JSQLParserException {

        GEntitySelect entitySelect = select("TestJoinTable")
                .fields(
                        col("ID", "ID"),
                        col("name", "name")
                )
                .where(exp("#name = ?", "A01name"))
                .groupBy(col("name"));

        String sql = "SELECT * FROM TestJoinTable";
        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));
        statement.setApiType(new GCompoundApiImpl(GTerminatorApi.EXECUTE, GWhereApi.WHERE));

        GSelect2CodeUnionParamHandler handle = new GSelect2CodeUnionParamHandler();

        Assert.assertEquals("", handle.handle(entitySelect, statement).getApiCode());
    }
}