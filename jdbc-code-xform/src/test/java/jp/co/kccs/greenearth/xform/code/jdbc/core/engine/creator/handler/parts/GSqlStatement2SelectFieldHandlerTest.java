package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts;

import jp.co.kccs.greenearth.commons.collection.GListMap;
import jp.co.kccs.greenearth.commons.collection.GListMapImpl;
import jp.co.kccs.greenearth.framework.jdbc.GColumnType;
import jp.co.kccs.greenearth.framework.jdbc.entity.GEntitySelect;
import jp.co.kccs.greenearth.framework.jdbc.entity.GSelectColumnList;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GColumn;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GColumnImpl;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GJSqlParserStatement;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GSqlStatement;
import jp.co.kccs.greenearth.xform.code.jdbc.core.metadata.GXFormScriptMetadata;
import jp.co.kccs.greenearth.xform.code.jdbc.core.metadata.GXFormScriptMetadataImpl;
import net.sf.jsqlparser.JSQLParserException;
import net.sf.jsqlparser.parser.CCJSqlParserUtil;
import org.junit.Assert;
import org.junit.Test;

import static jp.co.kccs.greenearth.framework.jdbc.GQueryAssistants.col;
import static jp.co.kccs.greenearth.framework.jdbc.GQueryAssistants.select;

/**
 * {@link jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts.GSqlStatement2SelectFieldHandler}のテストケース.<br>
 *
 * @create GEF_NEXT_DATE
 * @author KCSS yangfeng
 * @since GEF_NEXT_VERSION
 */
public class GSqlStatement2SelectFieldHandlerTest {
    /**
     * {@link GSqlStatement2SelectFieldHandler#handle(GEntitySelect, GSqlStatement)} のテスト.<br>
     * <br>
     * sql文に「SELECT * 」で指定した場合、GSelectColumnListにエンティティの全項目が含まれることを確認する。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleAllColumns() throws JSQLParserException {

        GEntitySelect entitySelect = select("TestJoinTable").fields(col("objectID"));

        String sql = "SELECT * FROM geframe.TestJoinTable";
        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));

        GSelectColumnList selectColumns = entitySelect.getSelectColumns();
        Assert.assertEquals(1, selectColumns.size());

        GSqlStatement2SelectFieldHandler handle = new GSqlStatement2SelectFieldHandler();
        handle.handle(entitySelect, statement);

        selectColumns = entitySelect.getSelectColumns();
        Assert.assertEquals(7, selectColumns.size());
        Assert.assertTrue(selectColumns.containsKey("objectID"));
        Assert.assertTrue(selectColumns.containsKey("ID"));
        Assert.assertTrue(selectColumns.containsKey("name"));
        Assert.assertTrue(selectColumns.containsKey("registeredDT"));
        Assert.assertTrue(selectColumns.containsKey("updatedDT"));
        Assert.assertTrue(selectColumns.containsKey("exclusiveFG"));
        Assert.assertTrue(selectColumns.containsKey("testJionChar"));

    }

    /**
     * {@link GSqlStatement2SelectFieldHandler#handle(GEntitySelect, GSqlStatement)} のテスト.<br>
     * <br>
     * sql文は全項目検索ではない場合、GSelectColumnListに指定した項目しか含まれないことを確認する。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleNotAllColumns() throws JSQLParserException {

        GEntitySelect entitySelect = select("TestTable").fields(col("objectID"));

        GSelectColumnList selectColumns = entitySelect.getSelectColumns();
        Assert.assertEquals(1, selectColumns.size());

        String sql = "SELECT TestTable.ID, TestTable.name aliasname, TestTable.updatedDT" +
                " FROM geframe.TestTable TestTable";

        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));
        GXFormScriptMetadata jdbcMetadata = new GXFormScriptMetadataImpl();

        GListMap<GColumn, String> columns = new GListMapImpl<>();
        GColumnImpl column = new GColumnImpl();
        column.setName("ID");
        column.setType(GColumnType.VARCHAR);
        column.setSize(10);
        column.setPhyName("ID");
        column.setEntity(entitySelect.getEntity());
        columns.put(column, "IDAlias");
        jdbcMetadata.setSelectColumns(columns);

        statement.setMetadata(jdbcMetadata);

        GSqlStatement2SelectFieldHandler handle = new GSqlStatement2SelectFieldHandler();
        handle.handle(entitySelect, statement);

        selectColumns = entitySelect.getSelectColumns();
        Assert.assertEquals(3, selectColumns.size());
        Assert.assertTrue(selectColumns.containsKey("TestTable.ID"));
        Assert.assertTrue(selectColumns.containsKey("TestTable.name"));
        Assert.assertTrue(selectColumns.containsKey("TestTable.updatedDT"));

        Assert.assertEquals("IDAlias", selectColumns.get("TestTable.ID").getAlias());
        Assert.assertEquals("aliasname", selectColumns.get("TestTable.name").getAlias());
        Assert.assertEquals(null, selectColumns.get("TestTable.updatedDT").getAlias());

    }

    /**
     * {@link GSqlStatement2SelectFieldHandler#handle(GEntitySelect, GSqlStatement)} のテスト.<br>
     * <br>
     * 上記以外の場合、GSelectColumnListに含まれる項目を確認すること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleOther() throws JSQLParserException {

        GEntitySelect entitySelect = select("TestJoinTable");

        GSelectColumnList selectColumns = entitySelect.getSelectColumns();
        Assert.assertEquals(7, selectColumns.size());

        String sql = "SELECT COUNT(geframe.TestTable.ID) FROM geframe.TestJoinTable";
        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));

        GSqlStatement2SelectFieldHandler handle = new GSqlStatement2SelectFieldHandler();
        handle.handle(entitySelect, statement);

        selectColumns = entitySelect.getSelectColumns();
        Assert.assertEquals(1, selectColumns.size());
        Assert.assertEquals("COUNT(geframe.TestTable.ID)", selectColumns.get(0).getAlias());

    }

}