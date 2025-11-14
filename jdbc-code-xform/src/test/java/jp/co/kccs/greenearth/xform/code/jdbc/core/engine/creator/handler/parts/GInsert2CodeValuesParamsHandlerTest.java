package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts;

import jp.co.kccs.greenearth.framework.jdbc.GRecord;
import jp.co.kccs.greenearth.framework.jdbc.GRecordImpl;
import jp.co.kccs.greenearth.framework.jdbc.entity.GEntityInsert;
import jp.co.kccs.greenearth.framework.jdbc.entity.GEntityInsertImpl;
import jp.co.kccs.greenearth.framework.jdbc.entity.GEntitySelect;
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

import java.util.ArrayList;
import java.util.List;

import static jp.co.kccs.greenearth.framework.jdbc.GQueryAssistants.*;

/**
 * {@link jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts.GInsert2CodeValuesParamsHandler}のテストケース.<br>
 *
 * @create GEF_NEXT_DATE
 * @author KCSS yangfeng
 * @since GEF_NEXT_VERSION
 */

public class GInsert2CodeValuesParamsHandlerTest {

    /**
     * {@link GInsert2CodeValuesParamsHandler#handle(GEntityInsert, GSqlStatement)} のテスト.<br>
     * <br>
     * .values(record)のハンドルの返却することをテスト。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleValueRecord() {

        GEntityInsert entityInsert = new GEntityInsertImpl();
        entityInsert.init(new GEntityImpl("insertEntity"), "");
        GInsert2CodeValuesParamsHandler handle = new GInsert2CodeValuesParamsHandler();

        GRecord record = new GRecordImpl();
        record.setObject("CompanyCode", "15");
        record.setObject("ItemCD", "101");
        entityInsert.values(record);

        Assert.assertEquals("GRecord record = createRecord();" + System.lineSeparator() +
                "record.setObject(\"CompanyCode\",);" + System.lineSeparator() +
                "record.setObject(\"ItemCD\",);" + System.lineSeparator(), handle.handle(entityInsert, null).getApiCode());
    }

    /**
     * {@link GInsert2CodeValuesParamsHandler#handle(GEntityInsert, GSqlStatement)} のテスト.<br>
     * <br>
     * .values(recordList)のハンドルの返却することをテスト。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleValueRecordList() {

        GEntityInsert entityInsert = new GEntityInsertImpl();
        entityInsert.init(new GEntityImpl("insertEntity"), "");
        GInsert2CodeValuesParamsHandler handle = new GInsert2CodeValuesParamsHandler();

        GRecord record = new GRecordImpl();
        record.setObject("CompanyCode", "15");
        record.setObject("ItemCD", "101");
        List<GRecord> recordList =  new ArrayList<>();
        recordList.add(record);

        entityInsert.values(recordList);

        Assert.assertEquals("List<GRecord> recordList = new ArrayList<>();" + System.lineSeparator() +
                "GRecord record = createRecord();" + System.lineSeparator() +
                "record.setObject(\"CompanyCode\",);" + System.lineSeparator() +
                "record.setObject(\"ItemCD\",);" + System.lineSeparator() +
                "recordList.add(record);" + System.lineSeparator(), handle.handle(entityInsert, null).getApiCode());
    }

    /**
     * {@link GInsert2CodeValuesParamsHandler#handle(GEntityInsert, GSqlStatement)} のテスト.<br>
     * <br>
     * .values(select)のハンドルの返却することをテスト。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleValueSelect() throws JSQLParserException {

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

        GXFormEntitySelect xFormEntitySelect = new GXFormEntitySelect(entitySelect, "selectValue");
        GEntityInsert entityInsert = insert("TestJoinTable").values(xFormEntitySelect);

        String sql = "SELECT DISTINCT jTable.ID FROM geframe.TestJoinTable jTable " +
                "INNER JOIN geframe.TestTable table ON jTable.ID = table.ID AND jTable.name = table.name " +
                "where jTable.name = 'name' GROUP BY jTable.ID HAVING jTable.ID in ('A02', 'A04')  ORDER BY jTable.ID " +
                "UNION SELECT union020.ID FROM geframe.TestJoinTable union020 WHERE union020.name = 'A03name' ";

        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));
        statement.setApiType(new GCompoundApiImpl(GTerminatorApi.FIND_LIST, GWhereApi.WHERE));

        GInsert2CodeValuesParamsHandler handle = new GInsert2CodeValuesParamsHandler();

        Assert.assertEquals("" + System.lineSeparator() +
                "Object[] whereParamsunion020 = new Object[]{};" + System.lineSeparator() +
                "GEntitySelect union020 = select(\"TestJoinTable\", \"union020\")" + System.lineSeparator() +
                ".fields(col(\"TestJoinTable.ID\"))" + System.lineSeparator() +
                ".where(exp($(\"#union020.name = ?\"), whereParamsunion020));" + System.lineSeparator() +
                "Object[] havingParamsselectValue = new Object[]{,};" + System.lineSeparator() +
                "Object[] whereParamsselectValue = new Object[]{};" + System.lineSeparator() +
                "Object[] joinParamsselectValuetable = new Object[]{,};" + System.lineSeparator() +
                "GEntitySelect selectValue = select(\"TestJoinTable\", \"jTable\")" + System.lineSeparator() +
                ".fields(col(\"TestJoinTable.ID\"),col(\"TestTable.objectID\"),col(\"TestTable.name\"),col(\"TestTable.registeredDT\"),col(\"TestTable.updatedDT\"),col(\"TestTable.exclusiveFG\"),col(\"TestTable.testChar\"),col(\"TestTable.testBoolean\"),col(\"TestTable.testNumeric\"),col(\"TestTable.testShort\"),col(\"TestTable.testInteger\"),col(\"TestTable.testLong\"),col(\"TestTable.testFloat\"),col(\"TestTable.testDouble\"),col(\"TestTable.testText\"))" + System.lineSeparator() +
                ".distinct()" + System.lineSeparator() +
                ".groupBy(col(\"TestJoinTable.ID\"))" + System.lineSeparator() +
                ".innerJoinFK(\"testJoinForeignKey\", \"table\",joinParamsselectValuetable)" + System.lineSeparator() +
                ".having(exp($(\"#jTable.ID in (?, ?)\"), havingParamsselectValue))" + System.lineSeparator() +
                ".orderBy(asc(\"TestJoinTable.ID\"))" + System.lineSeparator() +
                ".union(union020)" + System.lineSeparator() +
                ".where(exp($(\"#jTable.name = ?\"), whereParamsselectValue));", handle.handle(entityInsert, statement).getApiCode());
    }

}