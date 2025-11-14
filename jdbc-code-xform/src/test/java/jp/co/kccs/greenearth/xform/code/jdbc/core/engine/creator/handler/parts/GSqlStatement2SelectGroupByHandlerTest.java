package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts;

import jp.co.kccs.greenearth.commons.collection.GListMap;
import jp.co.kccs.greenearth.commons.collection.GListMapImpl;
import jp.co.kccs.greenearth.framework.jdbc.entity.GEntitySelect;
import jp.co.kccs.greenearth.framework.jdbc.entity.GSelectColumn;
import jp.co.kccs.greenearth.framework.jdbc.entity.GSelectColumnList;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GColumn;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GColumnImpl;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GLikeType;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GTrimType;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GJSqlParserStatement;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GSqlStatement;
import jp.co.kccs.greenearth.xform.code.jdbc.core.metadata.GXFormScriptMetadata;
import jp.co.kccs.greenearth.xform.code.jdbc.core.metadata.GXFormScriptMetadataImpl;
import net.sf.jsqlparser.JSQLParserException;
import net.sf.jsqlparser.parser.CCJSqlParserUtil;
import org.junit.Assert;
import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

import static jp.co.kccs.greenearth.framework.jdbc.GQueryAssistants.col;
import static jp.co.kccs.greenearth.framework.jdbc.GQueryAssistants.select;

/**
 * {@link jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts.GSqlStatement2SelectGroupByHandler}のテストケース.<br>
 *
 * @create GEF_NEXT_DATE
 * @author KCSS yangfeng
 * @since GEF_NEXT_VERSION
 */
public class GSqlStatement2SelectGroupByHandlerTest {
    /**
     * {@link GSqlStatement2SelectGroupByHandler#handle(GEntitySelect, GSqlStatement)} のテスト.<br>
     * <br>
     * sql文にGroup byを指定していない場合、GEntitySelectにGroup byの項目（空白）を確認すること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleNoGroupBy() throws JSQLParserException {

        GEntitySelect entitySelect = select("TestJoinTable").fields(col("objectID"));

        String sql = "SELECT geframe.TestJoinTable.name, geframe.TestJoinTable.registeredDT FROM geframe.TestJoinTable" ;
        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));

        GSqlStatement2SelectGroupByHandler handle = new GSqlStatement2SelectGroupByHandler();
        handle.handle(entitySelect, statement);

        List<GSelectColumn> groupColumns = entitySelect.getGroupColumns();
        Assert.assertEquals(0, groupColumns.size());

    }
    /**
     * {@link GSqlStatement2SelectGroupByHandler#handle(GEntitySelect, GSqlStatement)} のテスト.<br>
     * <br>
     * sql文にGroup byを指定した場合、GEntitySelectにGroup byの項目を確認すること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleGroupByColumn() throws JSQLParserException {

        GEntitySelect entitySelect = select("TestJoinTable").fields(col("objectID"));

        String sql = "SELECT geframe.TestJoinTable.name, geframe.TestJoinTable.registeredDT FROM geframe.TestJoinTable " +
                "GROUP BY geframe.TestJoinTable.name, geframe.TestJoinTable.registeredDT";
        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));

        GSqlStatement2SelectGroupByHandler handle = new GSqlStatement2SelectGroupByHandler();
        handle.handle(entitySelect, statement);

        List<GSelectColumn> groupColumns = entitySelect.getGroupColumns();
        Assert.assertEquals(2, groupColumns.size());
        Assert.assertEquals("name",groupColumns.get(0).getColumn().getName());
        Assert.assertEquals("registeredDT",groupColumns.get(1).getColumn().getName());

    }

    /**
     * {@link GSqlStatement2SelectGroupByHandler#handle(GEntitySelect, GSqlStatement)} のテスト.<br>
     * <br>
     * 上記以外の場合、GSelectColumnListに含まれる項目を確認すること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleOther() throws JSQLParserException {

        GEntitySelect entitySelect = select("TestJoinTable").fields("ID","testJionChar");

        GSelectColumnList selectColumns = entitySelect.getSelectColumns();
        Assert.assertEquals(2, selectColumns.size());

        String sql = "SELECT MAX(ID) FROM geframe.TestJoinTable GROUP BY MAX(ID)";
        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));

        GXFormScriptMetadata.WhereColumnAttribute whereColumnAttribute = new GXFormScriptMetadataImpl.WhereColumnAttributeImpl();
        whereColumnAttribute.setTrimColumn(GTrimType.LEFT);
        whereColumnAttribute.setTrimValue(GTrimType.LEFT);
        whereColumnAttribute.setLikeType(GLikeType.LIKE_PART);
        whereColumnAttribute.setOptional(true);

        GColumn gColumn = new GColumnImpl();
        GListMap<GColumn, GXFormScriptMetadata.WhereColumnAttribute> columns = new GListMapImpl<>();
        columns.put(gColumn, whereColumnAttribute);

        GXFormScriptMetadata jdbcMetadata = new GXFormScriptMetadataImpl();
        jdbcMetadata.setWhereColumns(columns);

        statement.setMetadata(jdbcMetadata);

        GSqlStatement2SelectGroupByHandler handle = new GSqlStatement2SelectGroupByHandler();
        handle.handle(entitySelect, statement);

        List<GSelectColumn> groupColumns = entitySelect.getGroupColumns();
        Assert.assertEquals(1, groupColumns.size());
        Assert.assertEquals(GColumn.FuncType.MAX, groupColumns.get(0).getFuncType());
        Assert.assertEquals("ID", groupColumns.get(0).getColumn().getName());
        Assert.assertEquals("MAX(ID)", groupColumns.get(0).getAlias());

    }
}