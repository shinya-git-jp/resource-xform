package jp.co.kccs.greenearth.xform.code.jdbc.core.engine;

import jp.co.kccs.greenearth.commons.collection.GListMap;
import jp.co.kccs.greenearth.commons.collection.GListMapImpl;
import jp.co.kccs.greenearth.framework.jdbc.entity.GEntitySelect;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GColumn;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GEntity;
import jp.co.kccs.greenearth.xform.code.jdbc.core.*;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.sql.GJSqlParser;
import jp.co.kccs.greenearth.xform.code.jdbc.core.metadata.GXFormScriptMetadata;
import jp.co.kccs.greenearth.xform.code.jdbc.core.metadata.GXFormScriptMetadataImpl;
import jp.co.kccs.greenearth.xform.code.jdbc.core.service.*;
import org.junit.Assert;
import org.junit.Test;

import java.util.HashMap;
import java.util.Map;

import static jp.co.kccs.greenearth.framework.jdbc.GQueryAssistants.select;

/**
 * {@link package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.GXFormCodeTransformerImpl}のテストケース.<br>
 *
 * @create GEF_NEXT_DATE
 * @author KCSS yangfeng
 * @since GEF_NEXT_VERSION
 */
public class GXFormCodeTransformerImplTest {

    /**
     * {@link GXFormCodeTransformerImpl#transform(GSqlDescriptor, GXFormScriptMetadata)}のテスト.<br>
     * <br>
     * 文法に問題ないSQL文である場合、ハンドルの内容の正常に返却されることを確認する。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testExecute() {

        GEntitySelect entitySelect = select("TestJoinTable");

        String sqlScript = "SELECT TestJoinTable.name FROM geframe.TestJoinTable TestJoinTable " +
                "INNER JOIN geframe.TestTable TestTable ON TestJoinTable.name=TestTable.name " +
                "WHERE TestJoinTable.updatedDT = ? GROUP BY TestJoinTable.name ORDER BY TestJoinTable.ID";

        GXFormScriptMetadata.WhereColumnAttribute whereColumnAttribute = new GXFormScriptMetadataImpl.WhereColumnAttributeImpl();
        whereColumnAttribute.setOptional(true);

        GListMap<GColumn, GXFormScriptMetadata.WhereColumnAttribute> columns = new GListMapImpl<>();

        GXFormScriptMetadata jdbcMetadata = new GXFormScriptMetadataImpl();
        jdbcMetadata.setWhereColumns(columns);

        Map<String, GEntity> entitys = new HashMap<>();
        entitys.put("TestJoinTable", entitySelect.getEntity());
        jdbcMetadata.setEntities(entitys);

        GJSqlParser gjSqlParser = new GJSqlParser();

        GXFormCodeTransformerImpl gxFormCodeTransformer = new GXFormCodeTransformerImpl(gjSqlParser);
        GSqlDescriptor gSqlDescriptor = new GSqlDescriptorImpl();
        gSqlDescriptor.setSqlScript(sqlScript);
        gSqlDescriptor.setApiType(new GCompoundApiImpl(GTerminatorApi.EXECUTE, GWhereApi.WHERE));

        Assert.assertEquals("Object[] whereParams = new Object[]{};" + System.lineSeparator() +
                "GRecordSet result = select(\"TestJoinTable\", \"TestJoinTable\")" + System.lineSeparator() +
                ".fields(col(\"TestJoinTable.name\"))" + System.lineSeparator() +
                ".groupBy(col(\"TestJoinTable.name\"))" + System.lineSeparator() +
                ".innerJoin(\"TestTable\", \"TestTable\", exp($(\"TestJoinTable.name = TestTable.name\")))" + System.lineSeparator() +
                ".orderBy(asc(\"TestJoinTable.ID\"))" + System.lineSeparator() +
                ".where(exp($(\"TestJoinTable.updatedDT = ?\"), whereParams))" + System.lineSeparator() +
                ".findRecordSet();", gxFormCodeTransformer.transform(gSqlDescriptor, jdbcMetadata).getApiCode());

    }

    /**
     * {@link GXFormCodeTransformerImpl#transform(GSqlDescriptor, GXFormScriptMetadata)}のテスト.<br>
     * <br>
     * 文法に問題あるSQL文である場合、NULLの返却されることを確認する。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testExecuteNull() {

        String sqlScript = "SELECT ";

        GXFormScriptMetadata jdbcMetadata = new GXFormScriptMetadataImpl();
        GJSqlParser gjSqlParser = new GJSqlParser();

        GXFormCodeTransformerImpl gxFormCodeTransformer = new GXFormCodeTransformerImpl(gjSqlParser);
        GSqlDescriptor gSqlDescriptor = new GSqlDescriptorImpl();
        gSqlDescriptor.setSqlScript(sqlScript);

        Assert.assertEquals(null, gxFormCodeTransformer.transform(gSqlDescriptor, jdbcMetadata));

    }

}