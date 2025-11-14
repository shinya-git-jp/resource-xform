package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator;


import jp.co.kccs.greenearth.commons.GFrameworkUtils;
import jp.co.kccs.greenearth.commons.collection.GListMap;
import jp.co.kccs.greenearth.commons.collection.GListMapImpl;
import jp.co.kccs.greenearth.framework.jdbc.entity.GEntityDelete;
import jp.co.kccs.greenearth.framework.jdbc.entity.GEntityInsert;
import jp.co.kccs.greenearth.framework.jdbc.entity.GEntitySelect;
import jp.co.kccs.greenearth.framework.jdbc.entity.GEntityUpdate;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GColumn;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GEntity;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GEntityFactory;
import jp.co.kccs.greenearth.xform.code.jdbc.core.*;
import jp.co.kccs.greenearth.xform.code.jdbc.core.metadata.GXFormScriptMetadata;
import jp.co.kccs.greenearth.xform.code.jdbc.core.metadata.GXFormScriptMetadataImpl;
import net.sf.jsqlparser.JSQLParserException;
import net.sf.jsqlparser.parser.CCJSqlParserUtil;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import static jp.co.kccs.greenearth.framework.jdbc.GQueryAssistants.*;

/**
 * {@link package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GXFormScriptCodeCreatorImpl}のテストケース.<br>
 *
 * @create GEF_NEXT_DATE
 * @author KCSS yangfeng
 * @since GEF_NEXT_VERSION
 */
public class GXFormScriptCodeCreatorImplTest {

    @Before
    public void setup() {
        GEntityFactory entityFactory = GFrameworkUtils.getComponent(GEntityFactory.class.getName());
        entityFactory.clearCache();
    }

    /**
     * {@link GXFormScriptCodeCreatorImpl#process(GSqlStatement)} のテスト.<br>
     * <br>
     * 空白のハンドルを確認すること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testProcessEmptyHandler()  throws JSQLParserException {

        GEntityDelete entityDelete = delete("TestTable");
        entityDelete.getEntity().getPrimaryKey().setReferenceColumns(new ArrayList<>());

        String sql = "DELETE FROM geframe.TestTable WHERE geframe.TestTable.updatedDT = ? AND geframe.TestTable.name = ?";
        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));
        statement.setApiType(new GCompoundApiImpl(GTerminatorApi.EXECUTE_BATCH, GWhereApi.WHERE));

        GXFormScriptMetadata jdbcMetadata = new GXFormScriptMetadataImpl();
        GListMap<GColumn, GXFormScriptMetadata.WhereColumnAttribute> columns = new GListMapImpl<>();

        GXFormScriptMetadata.WhereColumnAttribute whereColumnAttribute = new GXFormScriptMetadataImpl.WhereColumnAttributeImpl();
        whereColumnAttribute.setTrimColumn(GTrimType.LEFT);
        whereColumnAttribute.setTrimValue(GTrimType.LEFT);
        whereColumnAttribute.setLikeType(GLikeType.LIKE_PART);
        whereColumnAttribute.setOptional(true);
        columns.put(entityDelete.getEntity().getColumns().get("updatedDT"), whereColumnAttribute);
        columns.put(entityDelete.getEntity().getColumns().get("name"), whereColumnAttribute);

        jdbcMetadata.setWhereColumns(columns);

//        jdbcMetadata.setTrimColumnWhereColumns(new GListMapImpl<>());
//        jdbcMetadata.setTrimValueWhereColumns(new GListMapImpl<>());
//        jdbcMetadata.setLikeWhereColumns(new GListMapImpl<>());

        Map<String, GEntity> entitys = new HashMap<>();
        entitys.put("TestTable", entityDelete.getEntity());
        jdbcMetadata.setEntities(entitys);
        statement.setMetadata(jdbcMetadata);

        GXFormScriptCodeCreatorImpl  gxFormScriptCodeCreator = GFrameworkUtils.
                getComponent(GXFormScriptCodeCreator.class.getName());

        Assert.assertEquals("", gxFormScriptCodeCreator.process(statement).getApiCode());

    }

    /**
     * {@link GXFormScriptCodeCreatorImpl#process(GSqlStatement)} のテスト.<br>
     * <br>
     * selectのハンドルを確認すること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testProcessSelectHandler()  throws JSQLParserException {

        GEntitySelect entitySelect = select("TestJoinTable");

        String sql = "SELECT TestJoinTable.name FROM geframe.TestJoinTable TestJoinTable " +
                "INNER JOIN geframe.TestTable TestTable ON TestJoinTable.name=TestTable.name " +
                "WHERE TestJoinTable.updatedDT = ? GROUP BY TestJoinTable.name ORDER BY TestJoinTable.ID";
        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));
        statement.setApiType(new GCompoundApiImpl(GTerminatorApi.FIND_RECORD_SET, GWhereApi.WHERE));

        GXFormScriptMetadata.WhereColumnAttribute whereColumnAttribute = new GXFormScriptMetadataImpl.WhereColumnAttributeImpl();
        whereColumnAttribute.setTrimColumn(GTrimType.LEFT);
        whereColumnAttribute.setTrimValue(GTrimType.LEFT);
        whereColumnAttribute.setLikeType(GLikeType.LIKE_PART);
        whereColumnAttribute.setOptional(true);

        GListMap<GColumn, GXFormScriptMetadata.WhereColumnAttribute> columns = new GListMapImpl<>();
        columns.put(entitySelect.getEntity().getColumns().get("updatedDT"), whereColumnAttribute);

        GXFormScriptMetadata jdbcMetadata = new GXFormScriptMetadataImpl();
        jdbcMetadata.setWhereColumns(columns);

        Map<String, GEntity> entitys = new HashMap<>();
        entitys.put("TestJoinTable", entitySelect.getEntity());
        jdbcMetadata.setEntities(entitys);

        statement.setMetadata(jdbcMetadata);

        GXFormScriptCodeCreatorImpl  gxFormScriptCodeCreator = GFrameworkUtils.
                getComponent(GXFormScriptCodeCreator.class.getName());

        Assert.assertEquals("Object[] whereParams = new Object[]{};" + System.lineSeparator() +
                "GRecordSet result = select(\"TestJoinTable\", \"TestJoinTable\")" + System.lineSeparator() +
                ".fields(col(\"TestJoinTable.name\"))" + System.lineSeparator() +
                ".groupBy(col(\"TestJoinTable.name\"))" + System.lineSeparator() +
                ".innerJoin(\"TestTable\", \"TestTable\", exp($(\"TestJoinTable.name = TestTable.name\")))" + System.lineSeparator() +
                ".orderBy(asc(\"TestJoinTable.ID\"))" + System.lineSeparator() +
                ".where(exp($(\"$LTRIM(TestJoinTable.updatedDT) = $LTRIM([?])\"), whereParams))" + System.lineSeparator() +
                ".findRecordSet();", gxFormScriptCodeCreator.process(statement).getApiCode());

    }

    /**
     * {@link GXFormScriptCodeCreatorImpl#process(GSqlStatement)} のテスト.<br>
     * <br>
     * insertのハンドルを確認すること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testProcessInsertHandler()  throws JSQLParserException {

        GEntityInsert entityInsert = insert("TestInsertTable");

        String sql = "INSERT INTO geframe.TestInsertTable(objectID,ID,name,testText) VALUES(?, ?, ?, ?)";
        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));
        statement.setApiType(new GCompoundApiImpl(GTerminatorApi.EXECUTE_BATCH, GWhereApi.WHERE));

        GXFormScriptMetadata jdbcMetadata = new GXFormScriptMetadataImpl();
        Map<String, GEntity> entitys = new HashMap<>();
        entitys.put("TestInsertTable", entityInsert.getEntity());
        jdbcMetadata.setEntities(entitys);
        statement.setMetadata(jdbcMetadata);

        GXFormScriptCodeCreatorImpl  gxFormScriptCodeCreator = GFrameworkUtils.
                getComponent(GXFormScriptCodeCreator.class.getName());

        Assert.assertEquals("List<GRecord> recordList = new ArrayList<>();" + System.lineSeparator() +
                "GRecord record = createRecord();" + System.lineSeparator() +
                "record.setObject(\"objectID\",);" + System.lineSeparator() +
                "record.setObject(\"ID\",);" + System.lineSeparator() +
                "record.setObject(\"name\",);" + System.lineSeparator() +
                "record.setObject(\"testText\",);" + System.lineSeparator() +
                "recordList.add(record);" + System.lineSeparator() +
                "" + System.lineSeparator() +
                "int count = insert(\"TestInsertTable\")" + System.lineSeparator() +
                ".values(recordList)" + System.lineSeparator() +
                ".executeBatch();", gxFormScriptCodeCreator.process(statement).getApiCode());

    }

    /**
     * {@link GXFormScriptCodeCreatorImpl#process(GSqlStatement)} のテスト.<br>
     * <br>
     * updateのハンドルを確認すること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testProcessUpdateHandler()  throws JSQLParserException {

        GEntityUpdate entityUpdate = update("TestTable");;

        String sql = "UPDATE geframe.TestTable TestTable " +
                "SET TestTable.name = ?,TestTable.updatedDT = ? WHERE ( TestTable.objectID = ? AND TestTable.ID = ? )";

        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));
        statement.setApiType(new GCompoundApiImpl(GTerminatorApi.EXECUTE, GWhereApi.WHERE_PK));

        GXFormScriptMetadata jdbcMetadata = new GXFormScriptMetadataImpl();
        Map<String, GEntity> entitys = new HashMap<>();
        entitys.put("TestTable", entityUpdate.getEntity());
        jdbcMetadata.setEntities(entitys);
        statement.setMetadata(jdbcMetadata);

        GXFormScriptCodeCreatorImpl  gxFormScriptCodeCreator = GFrameworkUtils.
                getComponent(GXFormScriptCodeCreator.class.getName());

        Assert.assertEquals("GRecord record = createRecord();" + System.lineSeparator() +
                "record.setObject(\"name\",);" + System.lineSeparator() +
                "record.setObject(\"updatedDT\",);" + System.lineSeparator() +
                "" + System.lineSeparator() +
                "int count = update(\"TestTable\")" + System.lineSeparator() +
                ".set(record)" + System.lineSeparator() +
                ".wherePK()" + System.lineSeparator() +
                ".execute();", gxFormScriptCodeCreator.process(statement).getApiCode());

    }

    /**
     * {@link GXFormScriptCodeCreatorImpl#process(GSqlStatement)} のテスト.<br>
     * <br>
     * deleteのハンドルを確認すること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testProcessDeleteHandler()  throws JSQLParserException {

        GEntityDelete entityDelete = delete("TestTable").where(exp($("#objectID = [?]"),
                new Object[]{"objectID"}));

        String sql = "DELETE FROM geframe.TestTable WHERE geframe.TestTable.objectID = ? AND geframe.TestTable.ID = ?";
        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));

        statement.setApiType(new GCompoundApiImpl(GTerminatorApi.EXECUTE, GWhereApi.WHERE));

        GXFormScriptMetadata.WhereColumnAttribute whereColumnAttribute = new GXFormScriptMetadataImpl.WhereColumnAttributeImpl();
        whereColumnAttribute.setTrimColumn(GTrimType.LEFT);
        whereColumnAttribute.setTrimValue(GTrimType.LEFT);
        whereColumnAttribute.setLikeType(GLikeType.LIKE_PART);
        whereColumnAttribute.setOptional(true);

        GListMap<GColumn, GXFormScriptMetadata.WhereColumnAttribute> columns = new GListMapImpl<>();
        columns.put(entityDelete.getEntity().getColumns().get("updatedDT"), whereColumnAttribute);
        columns.put(entityDelete.getEntity().getColumns().get("name"), whereColumnAttribute);

        GXFormScriptMetadata jdbcMetadata = new GXFormScriptMetadataImpl();
        jdbcMetadata.setWhereColumns(columns);

        Map<String, GEntity> entitys = new HashMap<>();
        entitys.put("TestTable", entityDelete.getEntity());
        jdbcMetadata.setEntities(entitys);
        statement.setMetadata(jdbcMetadata);

        GXFormScriptCodeCreatorImpl  gxFormScriptCodeCreator = GFrameworkUtils.
                getComponent(GXFormScriptCodeCreator.class.getName());

        Assert.assertEquals("Object[] whereParams = new Object[]{,};" + System.lineSeparator() +
                "" + System.lineSeparator() +
                "int count = delete(\"TestTable\")" + System.lineSeparator() +
                ".where(exp($(\"TestTable.objectID = ?\").AND(\"TestTable.ID = ?\"), whereParams))" + System.lineSeparator() +
                ".execute();", gxFormScriptCodeCreator.process(statement).getApiCode());

    }
}