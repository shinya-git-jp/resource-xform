package jp.co.kccs.greenearth.xform.code.jdbc.core.service;

import jp.co.kccs.greenearth.commons.GFrameworkProperties;
import jp.co.kccs.greenearth.xform.code.jdbc.configuration.GCodeTransformSetting;
import jp.co.kccs.greenearth.xform.code.jdbc.core.*;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts.GCreatUtils;
import jp.co.kccs.greenearth.xform.jdbc.common.*;
import jp.co.kccs.greenearth.xform.configuration.GXFormSettingHolder;
import org.junit.After;
import org.junit.Assert;
import org.junit.Test;

import java.util.Map;
import java.util.Set;

/**
 * {@link package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.GXFormScriptBuilderImpl}のテストケース.<br>
 *
 * @create GEF_NEXT_DATE
 * @author KCSS yangfeng
 * @since GEF_NEXT_VERSION
 */
public class GXFormScriptBuilderImplTest {


    @After
    public void tearDown(){
        GFrameworkProperties.refleshProperty();
    }

    /**
     * {@link GXFormScriptBuilderImpl#build()} のテスト.<br>
     * <br>
     * 設定なしの場合、ビルド結果を確認する。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testBuild_empty() {

        GXFormScriptBuilder gxFormScriptBuilder = new GXFormScriptBuilderImpl();

        GXFormScriptImpl gxFormScript =  (GXFormScriptImpl)gxFormScriptBuilder
                .build();

        Assert.assertEquals(null, gxFormScript.getScript());
        Assert.assertEquals(null, gxFormScript.getDescription());

        Set<GCompoundApi> apiTypes = gxFormScript.getApiTypes();
        Assert.assertEquals(0, apiTypes.size());

        Assert.assertEquals(null, gxFormScript.getCrudType());
        Assert.assertEquals(0, gxFormScript.getWhereColumns().size());
        Assert.assertEquals(0, gxFormScript.getSelectColumns().size());
        Assert.assertEquals(null, gxFormScript.getExclusiveColumn());

        Assert.assertEquals(0, gxFormScript.getEntities().size());

    }

    /**
     * {@link GXFormScriptBuilderImpl#build()} のテスト.<br>
     * <br>
     * [1] 設定あり、かつGCrudTypeが「SELECT」の場合、ビルド結果を確認する。<br>
     * [2] forceAliasColumnがfalseの場合、{@link GXFormScript#getSelectColumns()}が空になること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testBuild_select() {
        //[1]
        {
            GXFormSettingHolder.getSetting(GCodeTransformSetting.class).setForceAliasColumn(true);
            String script = "SELECT DISTINCT TestJoinTable.name FROM geframe.TestJoinTable TestJoinTable " +
                    "INNER JOIN geframe.TestTable TestTable ON TestJoinTable.name=TestTable.name " +
                    "WHERE TestJoinTable.registeredDT = ? GROUP BY TestJoinTable.name ORDER BY TestJoinTable.ID";

            GXFormScriptBuilder gxFormScriptBuilder = new GXFormScriptBuilderImpl();
            GXFormEntity xFormEntity = GCreatUtils.gxFormEntityCreat();

            GXFormScriptImpl gxFormScript =  (GXFormScriptImpl)gxFormScriptBuilder
                    .script(script)
                    .description("description")
                    .crudType(GCrudType.SELECT)
                    .addEntity(xFormEntity)
                    .addScriptColumn()
                    .name("registeredDT")
                    .isWhereColumn(true)
                    .isSelectColumn(true)
                    .trimColumn(GTrimType.LEFT)
                    .trimValue(GTrimType.LEFT)
                    .like(GLikeType.LIKE_PREFIX)
                    .optional(true)
                    .finish()
                    .addScriptColumn()
                    .name("name")
                    .isSelectColumn(true)
                    .optional(false)
                    .finish()
                    .addScriptColumn()
                    .type(GColumnType.VARCHAR)
                    .phyName("phyObjectID")
                    .name("objectID")
                    .size(10)
                    .scale(0)
                    .exclusiveKey(true)
                    .generateType(GGenerateType.RANDOM_ID)
                    .alias("aliasObjectID")
                    .exclusiveKey(true)
                    .finish()
                    .build();

            Assert.assertEquals(script, gxFormScript.getScript());
            Assert.assertEquals("description", gxFormScript.getDescription());

            Set<GCompoundApi> apiTypes = gxFormScript.getApiTypes();
            Assert.assertEquals(9, apiTypes.size());
            Assert.assertTrue(apiTypes.contains(new GCompoundApiImpl(GTerminatorApi.FIND_LIST, GWhereApi.WHERE_PK)));
            Assert.assertTrue(apiTypes.contains(new GCompoundApiImpl(GTerminatorApi.FIND_LIST, GWhereApi.WHERE_UK)));
            Assert.assertTrue(apiTypes.contains(new GCompoundApiImpl(GTerminatorApi.FIND_LIST, GWhereApi.WHERE)));
            Assert.assertTrue(apiTypes.contains(new GCompoundApiImpl(GTerminatorApi.FIND_RECORD, GWhereApi.WHERE_PK)));
            Assert.assertTrue(apiTypes.contains(new GCompoundApiImpl(GTerminatorApi.FIND_RECORD, GWhereApi.WHERE_UK)));
            Assert.assertTrue(apiTypes.contains(new GCompoundApiImpl(GTerminatorApi.FIND_RECORD, GWhereApi.WHERE)));
            Assert.assertTrue(apiTypes.contains(new GCompoundApiImpl(GTerminatorApi.FIND_RECORD_SET, GWhereApi.WHERE_PK)));
            Assert.assertTrue(apiTypes.contains(new GCompoundApiImpl(GTerminatorApi.FIND_RECORD_SET, GWhereApi.WHERE_UK)));
            Assert.assertTrue(apiTypes.contains(new GCompoundApiImpl(GTerminatorApi.FIND_RECORD_SET, GWhereApi.WHERE)));

            Assert.assertEquals(GCrudType.SELECT, gxFormScript.getCrudType());

            Assert.assertEquals(1, gxFormScript.getWhereColumns().size());

            GXFormScriptColumnImpl gxFormScriptColumn = (GXFormScriptColumnImpl) gxFormScript.getWhereColumns().get(0);
            Assert.assertEquals("registeredDT", gxFormScriptColumn.getName());
            Assert.assertEquals(GTrimType.LEFT, gxFormScriptColumn.getTrimColumn());
            Assert.assertEquals(GTrimType.LEFT, gxFormScriptColumn.getTrimValue());
            Assert.assertTrue( gxFormScriptColumn.isOptional());
            Assert.assertEquals(GLikeType.LIKE_PREFIX, gxFormScriptColumn.getLikeType());

            Assert.assertEquals(2, gxFormScript.getSelectColumns().size());

            gxFormScriptColumn = (GXFormScriptColumnImpl) gxFormScript.getSelectColumns().get(0);
            Assert.assertEquals("registeredDT", gxFormScriptColumn.getName());
            Assert.assertEquals(GTrimType.LEFT, gxFormScriptColumn.getTrimColumn());
            Assert.assertEquals(GTrimType.LEFT, gxFormScriptColumn.getTrimValue());
            Assert.assertTrue( gxFormScriptColumn.isOptional());
            Assert.assertEquals(GLikeType.LIKE_PREFIX, gxFormScriptColumn.getLikeType());

            gxFormScriptColumn = (GXFormScriptColumnImpl) gxFormScript.getSelectColumns().get(1);
            Assert.assertEquals("name", gxFormScriptColumn.getName());
            Assert.assertFalse( gxFormScriptColumn.isOptional());

            //TODO: [課題整理No.8]ExclusiveColumnに値が設定されていない
            Assert.assertEquals("objectID", gxFormScript.getExclusiveColumn().getName());

            Map<String, GXFormEntity> entities = gxFormScript.getEntities();
            GXFormEntity entity =  entities.get("TestJoinTable");

            Assert.assertEquals(xFormEntity, entity);
        }
        //[2]
        {

            GXFormSettingHolder.getSetting(GCodeTransformSetting.class).setForceAliasColumn(false);
            String script = "SELECT DISTINCT TestJoinTable.name FROM geframe.TestJoinTable TestJoinTable " +
                    "INNER JOIN geframe.TestTable TestTable ON TestJoinTable.name=TestTable.name " +
                    "WHERE TestJoinTable.registeredDT = ? GROUP BY TestJoinTable.name ORDER BY TestJoinTable.ID";

            GXFormScriptBuilder gxFormScriptBuilder = new GXFormScriptBuilderImpl();
            GXFormEntity xFormEntity = GCreatUtils.gxFormEntityCreat();

            GXFormScriptImpl gxFormScript =  (GXFormScriptImpl)gxFormScriptBuilder
                    .script(script)
                    .description("description")
                    .crudType(GCrudType.SELECT)
                    .addEntity(xFormEntity)
                    .addScriptColumn()
                    .name("registeredDT")
                    .isWhereColumn(true)
                    .isSelectColumn(true)
                    .trimColumn(GTrimType.LEFT)
                    .trimValue(GTrimType.LEFT)
                    .like(GLikeType.LIKE_PREFIX)
                    .optional(true)
                    .finish()
                    .addScriptColumn()
                    .name("name")
                    .isSelectColumn(true)
                    .optional(false)
                    .finish()
                    .addScriptColumn()
                    .type(GColumnType.VARCHAR)
                    .phyName("phyObjectID")
                    .name("objectID")
                    .size(10)
                    .scale(0)
                    .exclusiveKey(true)
                    .generateType(GGenerateType.RANDOM_ID)
                    .alias("aliasObjectID")
                    .exclusiveKey(true)
                    .finish()
                    .build();

            Assert.assertEquals(script, gxFormScript.getScript());
            Assert.assertEquals("description", gxFormScript.getDescription());

            Set<GCompoundApi> apiTypes = gxFormScript.getApiTypes();
            Assert.assertEquals(9, apiTypes.size());
            Assert.assertTrue(apiTypes.contains(new GCompoundApiImpl(GTerminatorApi.FIND_LIST, GWhereApi.WHERE_PK)));
            Assert.assertTrue(apiTypes.contains(new GCompoundApiImpl(GTerminatorApi.FIND_LIST, GWhereApi.WHERE_UK)));
            Assert.assertTrue(apiTypes.contains(new GCompoundApiImpl(GTerminatorApi.FIND_LIST, GWhereApi.WHERE)));
            Assert.assertTrue(apiTypes.contains(new GCompoundApiImpl(GTerminatorApi.FIND_RECORD, GWhereApi.WHERE_PK)));
            Assert.assertTrue(apiTypes.contains(new GCompoundApiImpl(GTerminatorApi.FIND_RECORD, GWhereApi.WHERE_UK)));
            Assert.assertTrue(apiTypes.contains(new GCompoundApiImpl(GTerminatorApi.FIND_RECORD, GWhereApi.WHERE)));
            Assert.assertTrue(apiTypes.contains(new GCompoundApiImpl(GTerminatorApi.FIND_RECORD_SET, GWhereApi.WHERE_PK)));
            Assert.assertTrue(apiTypes.contains(new GCompoundApiImpl(GTerminatorApi.FIND_RECORD_SET, GWhereApi.WHERE_UK)));
            Assert.assertTrue(apiTypes.contains(new GCompoundApiImpl(GTerminatorApi.FIND_RECORD_SET, GWhereApi.WHERE)));

            Assert.assertEquals(GCrudType.SELECT, gxFormScript.getCrudType());

            Assert.assertEquals(1, gxFormScript.getWhereColumns().size());

            GXFormScriptColumnImpl gxFormScriptColumn = (GXFormScriptColumnImpl) gxFormScript.getWhereColumns().get(0);
            Assert.assertEquals("registeredDT", gxFormScriptColumn.getName());
            Assert.assertEquals(GTrimType.LEFT, gxFormScriptColumn.getTrimColumn());
            Assert.assertEquals(GTrimType.LEFT, gxFormScriptColumn.getTrimValue());
            Assert.assertTrue( gxFormScriptColumn.isOptional());
            Assert.assertEquals(GLikeType.LIKE_PREFIX, gxFormScriptColumn.getLikeType());

            Assert.assertEquals(0, gxFormScript.getSelectColumns().size());

            //TODO: [課題整理No.8]ExclusiveColumnに値が設定されていない
            Assert.assertEquals("objectID", gxFormScript.getExclusiveColumn().getName());

            Map<String, GXFormEntity> entities = gxFormScript.getEntities();
            GXFormEntity entity =  entities.get("TestJoinTable");

            Assert.assertEquals(xFormEntity, entity);
        }
    }

    /**
     * {@link GXFormScriptBuilderImpl#build()} のテスト.<br>
     * <br>
     * 設定あり、かつGCrudTypeが「INSERT」の場合、ビルド結果を確認する。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testBuild_insert() {

        String script = "INSERT INTO geframe.TestJoinTable(objectID,ID, name, registeredDT, updatedDT) VALUES(?, ?, ?, ?)";
        GXFormScriptBuilder gxFormScriptBuilder = new GXFormScriptBuilderImpl();
        GXFormEntity xFormEntity = GCreatUtils.gxFormEntityCreat();

        GXFormScriptImpl gxFormScript =  (GXFormScriptImpl)gxFormScriptBuilder
                .script(script)
                .description("description")
                .crudType(GCrudType.INSERT)
                .addEntity(xFormEntity)
                .addScriptColumn()
                    .name("name")
                    .isWhereColumn(true)
                    .entity(xFormEntity)
                    .trimColumn(GTrimType.LEFT)
                    .trimValue(GTrimType.LEFT)
                    .like(GLikeType.LIKE_PREFIX)
                    .optional(true)
                    .finish()
                .addScriptColumn()
                    .type(GColumnType.VARCHAR)
                    .phyName("phyObjectID")
                    .name("objectID")
                    .size(10)
                    .scale(0)
                    .generateType(GGenerateType.RANDOM_ID)
                    .entity(xFormEntity)
                    .alias("aliasObjectID")
                    .isWhereColumn(true)
                    .exclusiveKey(true)
                    .finish()
                .build();

        Assert.assertEquals(script, gxFormScript.getScript());
        Assert.assertEquals("description", gxFormScript.getDescription());

        Set<GCompoundApi> apiTypes = gxFormScript.getApiTypes();
        Assert.assertEquals(3, apiTypes.size());
        Assert.assertTrue(apiTypes.contains(new GCompoundApiImpl(GTerminatorApi.EXECUTE, null)));
        Assert.assertTrue(apiTypes.contains(new GCompoundApiImpl(GTerminatorApi.EXECUTE_LIST, null)));
        Assert.assertTrue(apiTypes.contains(new GCompoundApiImpl(GTerminatorApi.EXECUTE_BATCH, null)));

        Assert.assertEquals(GCrudType.INSERT, gxFormScript.getCrudType());

        Assert.assertEquals(2, gxFormScript.getWhereColumns().size());
        GXFormScriptColumnImpl gxFormScriptColumn = (GXFormScriptColumnImpl) gxFormScript.getWhereColumns().get(0);
        Assert.assertEquals("name", gxFormScriptColumn.getName());
        Assert.assertEquals(GTrimType.LEFT, gxFormScriptColumn.getTrimColumn());
        Assert.assertEquals(GTrimType.LEFT, gxFormScriptColumn.getTrimValue());
        Assert.assertTrue( gxFormScriptColumn.isOptional());
        Assert.assertEquals(GLikeType.LIKE_PREFIX, gxFormScriptColumn.getLikeType());

        gxFormScriptColumn = (GXFormScriptColumnImpl) gxFormScript.getWhereColumns().get(1);
        Assert.assertEquals("objectID", gxFormScriptColumn.getName());
        Assert.assertEquals("phyObjectID", gxFormScriptColumn.getPhyName());
        Assert.assertEquals(10, gxFormScriptColumn.getSize());
        Assert.assertEquals(0, gxFormScriptColumn.getScale());

        Assert.assertEquals(0, gxFormScript.getSelectColumns().size());

        Assert.assertEquals("objectID", gxFormScript.getExclusiveColumn().getName());

        Map<String, GXFormEntity> entities = gxFormScript.getEntities();
        GXFormEntity entity =  entities.get("TestJoinTable");

        Assert.assertEquals(xFormEntity, entity);
    }

    /**
     * {@link GXFormScriptBuilderImpl#build()} のテスト.<br>
     * <br>
     * 設定あり、かつGCrudTypeが「SELECT」と「INSERT」以外の場合、ビルド結果を確認する。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testBuild_other() {

        String script = "DELETE FROM geframe.TestJoinTable WHERE geframe.TestJoinTable.objectID = ? AND geframe.TestJoinTable.ID = ?";;

        GXFormScriptBuilder gxFormScriptBuilder = new GXFormScriptBuilderImpl();
        GXFormEntity xFormEntity = GCreatUtils.gxFormEntityCreat();

        GXFormScriptImpl gxFormScript =  (GXFormScriptImpl)gxFormScriptBuilder
                .script(script)
                .description("description")
                .crudType(GCrudType.DELETE)
                .addEntity(xFormEntity)
                .addScriptColumn()
                .name("name")
                .isWhereColumn(true)
                .entity(xFormEntity)
                .trimColumn(GTrimType.LEFT)
                .trimValue(GTrimType.LEFT)
                .like(GLikeType.LIKE_PREFIX)
                .optional(true)
                .finish()
                .addScriptColumn()
                .type(GColumnType.VARCHAR)
                .phyName("phyObjectID")
                .name("objectID")
                .size(10)
                .scale(0)
                .generateType(GGenerateType.RANDOM_ID)
                .entity(xFormEntity)
                .alias("aliasObjectID")
                .isWhereColumn(true)
                .exclusiveKey(true)
                .finish()
                .build();

        Assert.assertEquals(script, gxFormScript.getScript());
        Assert.assertEquals("description", gxFormScript.getDescription());

        Set<GCompoundApi> apiTypes = gxFormScript.getApiTypes();
        Assert.assertEquals(9, apiTypes.size());
        Assert.assertTrue(apiTypes.contains(new GCompoundApiImpl(GTerminatorApi.EXECUTE, GWhereApi.WHERE_PK)));
        Assert.assertTrue(apiTypes.contains(new GCompoundApiImpl(GTerminatorApi.EXECUTE, GWhereApi.WHERE_UK)));
        Assert.assertTrue(apiTypes.contains(new GCompoundApiImpl(GTerminatorApi.EXECUTE, GWhereApi.WHERE)));
        Assert.assertTrue(apiTypes.contains(new GCompoundApiImpl(GTerminatorApi.EXECUTE_LIST, GWhereApi.WHERE_PK)));
        Assert.assertTrue(apiTypes.contains(new GCompoundApiImpl(GTerminatorApi.EXECUTE_LIST, GWhereApi.WHERE_UK)));
        Assert.assertTrue(apiTypes.contains(new GCompoundApiImpl(GTerminatorApi.EXECUTE_LIST, GWhereApi.WHERE)));
        Assert.assertTrue(apiTypes.contains(new GCompoundApiImpl(GTerminatorApi.EXECUTE_BATCH, GWhereApi.WHERE_PK)));
        Assert.assertTrue(apiTypes.contains(new GCompoundApiImpl(GTerminatorApi.EXECUTE_BATCH, GWhereApi.WHERE_UK)));
        Assert.assertTrue(apiTypes.contains(new GCompoundApiImpl(GTerminatorApi.EXECUTE_BATCH, GWhereApi.WHERE)));

        Assert.assertEquals(GCrudType.DELETE, gxFormScript.getCrudType());

        Assert.assertEquals(2, gxFormScript.getWhereColumns().size());
        GXFormScriptColumnImpl gxFormScriptColumn = (GXFormScriptColumnImpl) gxFormScript.getWhereColumns().get(0);
        Assert.assertEquals("name", gxFormScriptColumn.getName());
        Assert.assertEquals(GTrimType.LEFT, gxFormScriptColumn.getTrimColumn());
        Assert.assertEquals(GTrimType.LEFT, gxFormScriptColumn.getTrimValue());
        Assert.assertTrue( gxFormScriptColumn.isOptional());
        Assert.assertEquals(GLikeType.LIKE_PREFIX, gxFormScriptColumn.getLikeType());

        gxFormScriptColumn = (GXFormScriptColumnImpl) gxFormScript.getWhereColumns().get(1);
        Assert.assertEquals("objectID", gxFormScriptColumn.getName());
        Assert.assertEquals("phyObjectID", gxFormScriptColumn.getPhyName());
        Assert.assertEquals(10, gxFormScriptColumn.getSize());
        Assert.assertEquals(0, gxFormScriptColumn.getScale());

        Assert.assertEquals(0, gxFormScript.getSelectColumns().size());

        Assert.assertEquals("objectID", gxFormScript.getExclusiveColumn().getName());

        Map<String, GXFormEntity> entities = gxFormScript.getEntities();
        GXFormEntity entity =  entities.get("TestJoinTable");

        Assert.assertEquals(xFormEntity, entity);
    }
}