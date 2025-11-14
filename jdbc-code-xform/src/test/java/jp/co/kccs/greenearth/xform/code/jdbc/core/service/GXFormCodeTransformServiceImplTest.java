package jp.co.kccs.greenearth.xform.code.jdbc.core.service;


import jp.co.kccs.greenearth.xform.code.jdbc.configuration.GCodeTransformSetting;
import jp.co.kccs.greenearth.xform.code.jdbc.core.*;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts.GCreatUtils;
import jp.co.kccs.greenearth.xform.jdbc.common.*;
import jp.co.kccs.greenearth.xform.configuration.GXFormSettingHolder;
import org.junit.Assert;
import org.junit.Test;

import java.util.*;

/**
 * {@link package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.GXFormCodeTransformServiceImpl}のテストケース.<br>
 *
 * @create GEF_NEXT_DATE
 * @author KCSS yangfeng
 * @since GEF_NEXT_VERSION
 */
public class GXFormCodeTransformServiceImplTest {

    /**
     * {@link GXFormCodeTransformServiceImpl#transform(GXFormScript)}のテスト.<br>
     * <br>
     * 文法に問題ないSQL文である場合、返却される結果を確認する。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testTransformApiCodeNotEmpty() {
        GXFormSettingHolder.getSetting(GCodeTransformSetting.class).setUseExpMap(false);
        String sqlScript = "SELECT TestJoinTable.name FROM geframe.TestJoinTable TestJoinTable " +
                "INNER JOIN geframe.TestTable TestTable ON TestJoinTable.name=TestTable.name " +
                "WHERE TestJoinTable.updatedDT = ? GROUP BY TestJoinTable.name ORDER BY TestJoinTable.ID";

        List<GXFormScriptColumn> whereColumns = new ArrayList<>();
        List<GXFormScriptColumn> selectColumns = new ArrayList<>();
        Set<GCompoundApi> apiTypes = new HashSet<>();
        apiTypes.add(new GCompoundApiImpl(GTerminatorApi.FIND_RECORD_SET, GWhereApi.WHERE));
        apiTypes.add(new GCompoundApiImpl(GTerminatorApi.FIND_RECORD_SET, GWhereApi.WHERE_UK));

        GXFormEntity xFormEntity = GCreatUtils.gxFormEntityCreat();
        Map<String, GXFormEntity> entities = new HashMap<>();
        entities.put("TestJoinTable", xFormEntity);

        //TODO parameters is empty&null, OK?
        GXFormScript formScript = new GXFormScriptImpl(sqlScript, GCrudType.SELECT,
                "description", whereColumns, selectColumns, null, apiTypes, entities);

        GXFormCodeTransformServiceImpl gxFormCodeTransformer = new GXFormCodeTransformServiceImpl();
        GXFormCodeResult gxFormCodeResult = gxFormCodeTransformer.transform(formScript);

        Assert.assertEquals("SELECT" + System.lineSeparator() + "    TestJoinTable.name" + System.lineSeparator() + "FROM" + System.lineSeparator() + "    geframe.TestJoinTable TestJoinTable" + System.lineSeparator() + "    INNER JOIN geframe.TestTable TestTable ON TestJoinTable.name = TestTable.name" + System.lineSeparator() + "WHERE" + System.lineSeparator() + "    TestJoinTable.updatedDT = ?" + System.lineSeparator() + "GROUP BY" + System.lineSeparator() + "    TestJoinTable.name" + System.lineSeparator() + "ORDER BY" + System.lineSeparator() + "    TestJoinTable.ID", gxFormCodeResult.getSqlScript());
        Assert.assertEquals("description", gxFormCodeResult.getDescription());
        Assert.assertEquals(2, gxFormCodeResult.getApiCodes().size());
        Assert.assertEquals("Object[] whereParams = new Object[]{};" + System.lineSeparator() +
                "GRecordSet result = select(\"TestJoinTable\", \"TestJoinTable\")" + System.lineSeparator() +
                ".fields(colsAll())" + System.lineSeparator() +
                ".groupBy(col(\"TestJoinTable.name\"))" + System.lineSeparator() +
                ".innerJoin(\"TestTable\", \"TestTable\", exp($(\"TestJoinTable.name = TestTable.name\")))" + System.lineSeparator() +
                ".orderBy(asc(\"TestJoinTable.ID\"))" + System.lineSeparator() +
                ".where(exp($(\"TestJoinTable.updatedDT = ?\"), whereParams))" + System.lineSeparator() +
                ".findRecordSet();", gxFormCodeResult.getApiCodes().get(new GCompoundApiImpl(GTerminatorApi.FIND_RECORD_SET, GWhereApi.WHERE)));

        Assert.assertEquals("Object[] whereParams = new Object[]{};" + System.lineSeparator() +
                "GRecordSet result = select(\"TestJoinTable\", \"TestJoinTable\")" + System.lineSeparator() +
                ".fields(colsAll())" + System.lineSeparator() +
                ".groupBy(col(\"TestJoinTable.name\"))" + System.lineSeparator() +
                ".innerJoin(\"TestTable\", \"TestTable\", exp($(\"TestJoinTable.name = TestTable.name\")))" + System.lineSeparator() +
                ".orderBy(asc(\"TestJoinTable.ID\"))" + System.lineSeparator() +
                ".whereUK(\"itemNAKey\", whereParams)" + System.lineSeparator() +
                ".findRecordSet();", gxFormCodeResult.getApiCodes().get(new GCompoundApiImpl(GTerminatorApi.FIND_RECORD_SET, GWhereApi.WHERE_UK)));

        Assert.assertEquals(GCrudType.SELECT, gxFormCodeResult.getType());

    }

    /**
     * {@link GXFormCodeTransformServiceImpl#transform(GXFormScript)}のテスト.<br>
     * <br>
     * 文法に問題あるSQL文である場合、返却される結果を確認する。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testTransformApiCodeIsEmpty() {

        String sqlScript = "SELECT";

        List<GXFormScriptColumn> whereColumns = new ArrayList<>();
        List<GXFormScriptColumn> selectColumns = new ArrayList<>();

        Set<GCompoundApi> apiTypes = new HashSet<>();
        apiTypes.add(new GCompoundApiImpl(GTerminatorApi.EXECUTE, GWhereApi.WHERE));

        GXFormEntity xFormEntity = GCreatUtils.gxFormEntityCreat();
        Map<String, GXFormEntity> entities = new HashMap<>();
        entities.put("TestJoinTable", xFormEntity);

        GXFormScript formScript = new GXFormScriptImpl(sqlScript, GCrudType.SELECT,
                "description", whereColumns, selectColumns, null, apiTypes, entities);

        GXFormCodeTransformServiceImpl gxFormCodeTransformer = new GXFormCodeTransformServiceImpl();
        GXFormCodeResult gxFormCodeResult = gxFormCodeTransformer.transform(formScript);

        Assert.assertEquals(sqlScript, gxFormCodeResult.getSqlScript());
        Assert.assertEquals("description", gxFormCodeResult.getDescription());
        Assert.assertEquals(0, gxFormCodeResult.getApiCodes().size());

        Assert.assertEquals(GCrudType.SELECT, gxFormCodeResult.getType());

    }


    /**
     * [1] transform.useForeignKeyがtrueの場合、SQLのjoin句とエンティティの外部キーが異なる場合、innerJoinのAPIを使うこと。<br>
     * [2] transform.useForeignKeyがtrueの場合、SQLのjoin句とエンティティの外部キーが一致する場合、innerJoinFKのAPIを使うこと。<br>
     * [3] transform.useForeignKeyがfalseの場合、SQLのjoin句とエンティティの外部キーが一致場合、innerJoinのAPIを使うこと。<br>
     * [4] transform.useForeignKeyがデフォルトの場合、SQLのjoin句とエンティティの外部キーが一致場合、innerJoinのAPIを使うこと。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS dhiaz chebastian
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testTransformJoinWithForeignKey() {
        {
            GXFormSettingHolder.getSetting(GCodeTransformSetting.class).setUseForeignKey(true);
            GXFormSettingHolder.getSetting(GCodeTransformSetting.class).setUseExpMap(false);
            String sqlScript = "SELECT TestJoinTable.name FROM geframe.TestJoinTable TestJoinTable " +
                    "INNER JOIN geframe.TestTable TestTable ON TestJoinTable.name=TestTable.name " +
                    "WHERE TestJoinTable.updatedDT = ? GROUP BY TestJoinTable.name ORDER BY TestJoinTable.ID";

            List<GXFormScriptColumn> whereColumns = new ArrayList<>();
            List<GXFormScriptColumn> selectColumns = new ArrayList<>();
            Set<GCompoundApi> apiTypes = new HashSet<>();
            apiTypes.add(new GCompoundApiImpl(GTerminatorApi.EXECUTE, GWhereApi.WHERE));
            apiTypes.add(new GCompoundApiImpl(GTerminatorApi.EXECUTE_BATCH, GWhereApi.WHERE_UK));

            GXFormEntity xFormEntity = GCreatUtils.gxFormEntityCreat();
            Map<String, GXFormEntity> entities = new HashMap<>();
            entities.put("TestJoinTable", xFormEntity);

            //TODO parameters is empty&null, OK?
            GXFormScript formScript = new GXFormScriptImpl(sqlScript, GCrudType.SELECT,
                    "description", whereColumns, selectColumns, null, apiTypes, entities);

            GXFormCodeTransformServiceImpl gxFormCodeTransformer = new GXFormCodeTransformServiceImpl();
            GXFormCodeResult gxFormCodeResult = gxFormCodeTransformer.transform(formScript);

            Assert.assertEquals("SELECT" + System.lineSeparator() +
                    "    TestJoinTable.name" + System.lineSeparator() +
                    "FROM" + System.lineSeparator() +
                    "    geframe.TestJoinTable TestJoinTable" + System.lineSeparator() +
                    "    INNER JOIN geframe.TestTable TestTable ON TestJoinTable.name = TestTable.name" + System.lineSeparator() +
                    "WHERE" + System.lineSeparator() +
                    "    TestJoinTable.updatedDT = ?" + System.lineSeparator() +
                    "GROUP BY" + System.lineSeparator() +
                    "    TestJoinTable.name" + System.lineSeparator() +
                    "ORDER BY" + System.lineSeparator() +
                    "    TestJoinTable.ID", gxFormCodeResult.getSqlScript());
            Assert.assertEquals("description", gxFormCodeResult.getDescription());
            Assert.assertEquals(2, gxFormCodeResult.getApiCodes().size());
            Assert.assertEquals("Object[] whereParams = new Object[]{};" + System.lineSeparator() +
                    "GRecordSet result = select(\"TestJoinTable\", \"TestJoinTable\")" + System.lineSeparator() +
                    ".fields(colsAll())" + System.lineSeparator() +
                    ".groupBy(col(\"TestJoinTable.name\"))" + System.lineSeparator() +
                    ".innerJoin(\"TestTable\", \"TestTable\", exp($(\"TestJoinTable.name = TestTable.name\")))" + System.lineSeparator() +
                    ".orderBy(asc(\"TestJoinTable.ID\"))" + System.lineSeparator() +
                    ".where(exp($(\"TestJoinTable.updatedDT = ?\"), whereParams))" + System.lineSeparator() +
                    ".findRecordSet();", gxFormCodeResult.getApiCodes().get(new GCompoundApiImpl(GTerminatorApi.FIND_RECORD_SET, GWhereApi.WHERE)));
        }
        {
            GXFormSettingHolder.getSetting(GCodeTransformSetting.class).setUseForeignKey(true);
            String sqlScript = "SELECT TestJoinTable.name FROM geframe.TestJoinTable TestJoinTable " +
                    "INNER JOIN geframe.TestTable TestTable ON TestJoinTable.name=TestTable.name AND TestJoinTable.ID=TestTable.ID " +
                    "WHERE TestJoinTable.updatedDT = ? GROUP BY TestJoinTable.name ORDER BY TestJoinTable.ID";

            List<GXFormScriptColumn> whereColumns = new ArrayList<>();
            List<GXFormScriptColumn> selectColumns = new ArrayList<>();
            Set<GCompoundApi> apiTypes = new HashSet<>();
            apiTypes.add(new GCompoundApiImpl(GTerminatorApi.EXECUTE, GWhereApi.WHERE));
            apiTypes.add(new GCompoundApiImpl(GTerminatorApi.EXECUTE_BATCH, GWhereApi.WHERE_UK));

            GXFormEntity xFormEntity = GCreatUtils.gxFormEntityCreat();
            Map<String, GXFormEntity> entities = new HashMap<>();
            entities.put("TestJoinTable", xFormEntity);

            //TODO parameters is empty&null, OK?
            GXFormScript formScript = new GXFormScriptImpl(sqlScript, GCrudType.SELECT,
                    "description", whereColumns, selectColumns, null, apiTypes, entities);

            GXFormCodeTransformServiceImpl gxFormCodeTransformer = new GXFormCodeTransformServiceImpl();
            GXFormCodeResult gxFormCodeResult = gxFormCodeTransformer.transform(formScript);

            Assert.assertEquals("SELECT" + System.lineSeparator() +
                    "    TestJoinTable.name" + System.lineSeparator() +
                    "FROM" + System.lineSeparator() +
                    "    geframe.TestJoinTable TestJoinTable" + System.lineSeparator() +
                    "    INNER JOIN geframe.TestTable TestTable ON TestJoinTable.name = TestTable.name" + System.lineSeparator() +
                    "    AND TestJoinTable.ID = TestTable.ID" + System.lineSeparator() +
                    "WHERE" + System.lineSeparator() +
                    "    TestJoinTable.updatedDT = ?" + System.lineSeparator() +
                    "GROUP BY" + System.lineSeparator() +
                    "    TestJoinTable.name" + System.lineSeparator() +
                    "ORDER BY" + System.lineSeparator() +
                    "    TestJoinTable.ID", gxFormCodeResult.getSqlScript());
            Assert.assertEquals("description", gxFormCodeResult.getDescription());
            Assert.assertEquals(2, gxFormCodeResult.getApiCodes().size());
            Assert.assertEquals("Object[] whereParams = new Object[]{};" + System.lineSeparator() +
                    "GRecordSet result = select(\"TestJoinTable\", \"TestJoinTable\")" + System.lineSeparator() +
                    ".fields(colsAll())" + System.lineSeparator() +
                    ".groupBy(col(\"TestJoinTable.name\"))" + System.lineSeparator() +
                    ".innerJoinFK(\"testJoinForeignKey\", \"TestTable\")" + System.lineSeparator() +
                    ".orderBy(asc(\"TestJoinTable.ID\"))" + System.lineSeparator() +
                    ".where(exp($(\"TestJoinTable.updatedDT = ?\"), whereParams))" + System.lineSeparator() +
                    ".findRecordSet();", gxFormCodeResult.getApiCodes().get(new GCompoundApiImpl(GTerminatorApi.FIND_RECORD_SET, GWhereApi.WHERE)));
        }
        {
            GXFormSettingHolder.getSetting(GCodeTransformSetting.class).setUseForeignKey(false);
            String sqlScript = "SELECT TestJoinTable.name FROM geframe.TestJoinTable TestJoinTable " +
                    "INNER JOIN geframe.TestTable TestTable ON TestJoinTable.name=TestTable.name AND TestJoinTable.ID=TestTable.ID " +
                    "WHERE TestJoinTable.updatedDT = ? GROUP BY TestJoinTable.name ORDER BY TestJoinTable.ID";

            List<GXFormScriptColumn> whereColumns = new ArrayList<>();
            List<GXFormScriptColumn> selectColumns = new ArrayList<>();
            Set<GCompoundApi> apiTypes = new HashSet<>();
            apiTypes.add(new GCompoundApiImpl(GTerminatorApi.EXECUTE, GWhereApi.WHERE));
            apiTypes.add(new GCompoundApiImpl(GTerminatorApi.EXECUTE_BATCH, GWhereApi.WHERE_UK));

            GXFormEntity xFormEntity = GCreatUtils.gxFormEntityCreat();
            Map<String, GXFormEntity> entities = new HashMap<>();
            entities.put("TestJoinTable", xFormEntity);

            //TODO parameters is empty&null, OK?
            GXFormScript formScript = new GXFormScriptImpl(sqlScript, GCrudType.SELECT,
                    "description", whereColumns, selectColumns, null, apiTypes, entities);

            GXFormCodeTransformServiceImpl gxFormCodeTransformer = new GXFormCodeTransformServiceImpl();
            GXFormCodeResult gxFormCodeResult = gxFormCodeTransformer.transform(formScript);

            Assert.assertEquals("SELECT" + System.lineSeparator() +
                    "    TestJoinTable.name" + System.lineSeparator() +
                    "FROM" + System.lineSeparator() +
                    "    geframe.TestJoinTable TestJoinTable" + System.lineSeparator() +
                    "    INNER JOIN geframe.TestTable TestTable ON TestJoinTable.name = TestTable.name" + System.lineSeparator() +
                    "    AND TestJoinTable.ID = TestTable.ID" + System.lineSeparator() +
                    "WHERE" + System.lineSeparator() +
                    "    TestJoinTable.updatedDT = ?" + System.lineSeparator() +
                    "GROUP BY" + System.lineSeparator() +
                    "    TestJoinTable.name" + System.lineSeparator() +
                    "ORDER BY" + System.lineSeparator() +
                    "    TestJoinTable.ID", gxFormCodeResult.getSqlScript());
            Assert.assertEquals("description", gxFormCodeResult.getDescription());
            Assert.assertEquals(2, gxFormCodeResult.getApiCodes().size());
            Assert.assertEquals("Object[] whereParams = new Object[]{};" + System.lineSeparator() +
                    "GRecordSet result = select(\"TestJoinTable\", \"TestJoinTable\")" + System.lineSeparator() +
                    ".fields(colsAll())" + System.lineSeparator() +
                    ".groupBy(col(\"TestJoinTable.name\"))" + System.lineSeparator() +
                    ".innerJoin(\"TestTable\", \"TestTable\", exp($(\"TestJoinTable.name = TestTable.name\").AND(\"TestJoinTable.ID = TestTable.ID\")))" + System.lineSeparator() +
                    ".orderBy(asc(\"TestJoinTable.ID\"))" + System.lineSeparator() +
                    ".where(exp($(\"TestJoinTable.updatedDT = ?\"), whereParams))" + System.lineSeparator() +
                    ".findRecordSet();", gxFormCodeResult.getApiCodes().get(new GCompoundApiImpl(GTerminatorApi.FIND_RECORD_SET, GWhereApi.WHERE)));
        }
        {
            String sqlScript = "SELECT TestJoinTable.name FROM geframe.TestJoinTable TestJoinTable " +
                    "INNER JOIN geframe.TestTable TestTable ON TestJoinTable.name=TestTable.name AND TestJoinTable.ID=TestTable.ID " +
                    "WHERE TestJoinTable.updatedDT = ? GROUP BY TestJoinTable.name ORDER BY TestJoinTable.ID";

            List<GXFormScriptColumn> whereColumns = new ArrayList<>();
            List<GXFormScriptColumn> selectColumns = new ArrayList<>();
            Set<GCompoundApi> apiTypes = new HashSet<>();
            apiTypes.add(new GCompoundApiImpl(GTerminatorApi.EXECUTE, GWhereApi.WHERE));
            apiTypes.add(new GCompoundApiImpl(GTerminatorApi.EXECUTE_BATCH, GWhereApi.WHERE_UK));

            GXFormEntity xFormEntity = GCreatUtils.gxFormEntityCreat();
            Map<String, GXFormEntity> entities = new HashMap<>();
            entities.put("TestJoinTable", xFormEntity);

            //TODO parameters is empty&null, OK?
            GXFormScript formScript = new GXFormScriptImpl(sqlScript, GCrudType.SELECT,
                    "description", whereColumns, selectColumns, null, apiTypes, entities);

            GXFormCodeTransformServiceImpl gxFormCodeTransformer = new GXFormCodeTransformServiceImpl();
            GXFormCodeResult gxFormCodeResult = gxFormCodeTransformer.transform(formScript);

            Assert.assertEquals("SELECT" + System.lineSeparator() +
                    "    TestJoinTable.name" + System.lineSeparator() +
                    "FROM" + System.lineSeparator() +
                    "    geframe.TestJoinTable TestJoinTable" + System.lineSeparator() +
                    "    INNER JOIN geframe.TestTable TestTable ON TestJoinTable.name = TestTable.name" + System.lineSeparator() +
                    "    AND TestJoinTable.ID = TestTable.ID" + System.lineSeparator() +
                    "WHERE" + System.lineSeparator() +
                    "    TestJoinTable.updatedDT = ?" + System.lineSeparator() +
                    "GROUP BY" + System.lineSeparator() +
                    "    TestJoinTable.name" + System.lineSeparator() +
                    "ORDER BY" + System.lineSeparator() +
                    "    TestJoinTable.ID", gxFormCodeResult.getSqlScript());
            Assert.assertEquals("description", gxFormCodeResult.getDescription());
            Assert.assertEquals(2, gxFormCodeResult.getApiCodes().size());
            Assert.assertEquals("Object[] whereParams = new Object[]{};" + System.lineSeparator() +
                    "GRecordSet result = select(\"TestJoinTable\", \"TestJoinTable\")" + System.lineSeparator() +
                    ".fields(colsAll())" + System.lineSeparator() +
                    ".groupBy(col(\"TestJoinTable.name\"))" + System.lineSeparator() +
                    ".innerJoin(\"TestTable\", \"TestTable\", exp($(\"TestJoinTable.name = TestTable.name\").AND(\"TestJoinTable.ID = TestTable.ID\")))" + System.lineSeparator() +
                    ".orderBy(asc(\"TestJoinTable.ID\"))" + System.lineSeparator() +
                    ".where(exp($(\"TestJoinTable.updatedDT = ?\"), whereParams))" + System.lineSeparator() +
                    ".findRecordSet();", gxFormCodeResult.getApiCodes().get(new GCompoundApiImpl(GTerminatorApi.FIND_RECORD_SET, GWhereApi.WHERE)));
        }
    }

    /**
     * [1] transform.useExpMapがtrueの場合、expression句はexpMapのAPIを使うこと。<br>
     * [2] transform.useExpMapがfalseの場合、expression句はexpのAPIを使うこと。<br>
     * [3] transform.useExpMapが設定されないの場合、expression句はexpのAPIを使うこと。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS dhiaz chebastian
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testTransformJoinWithExpMap() {
        {
            GXFormSettingHolder.getSetting(GCodeTransformSetting.class).setUseExpMap(true);
            GXFormSettingHolder.getSetting(GCodeTransformSetting.class).setUseForeignKey(false);
            String sqlScript = "SELECT TestJoinTable.name FROM geframe.TestJoinTable TestJoinTable " +
                    "INNER JOIN geframe.TestTable TestTable ON TestJoinTable.name=TestTable.name AND TestJoinTable.ID=TestTable.ID " +
                    "WHERE TestJoinTable.updatedDT = ? GROUP BY TestJoinTable.name ORDER BY TestJoinTable.ID";

            List<GXFormScriptColumn> whereColumns = new ArrayList<>();
            List<GXFormScriptColumn> selectColumns = new ArrayList<>();
            Set<GCompoundApi> apiTypes = new HashSet<>();
            apiTypes.add(new GCompoundApiImpl(GTerminatorApi.EXECUTE, GWhereApi.WHERE));
            apiTypes.add(new GCompoundApiImpl(GTerminatorApi.EXECUTE_BATCH, GWhereApi.WHERE_UK));

            GXFormEntity xFormEntity = GCreatUtils.gxFormEntityCreat();
            Map<String, GXFormEntity> entities = new HashMap<>();
            entities.put("TestJoinTable", xFormEntity);

            //TODO parameters is empty&null, OK?
            GXFormScript formScript = new GXFormScriptImpl(sqlScript, GCrudType.SELECT,
                    "description", whereColumns, selectColumns, null, apiTypes, entities);

            GXFormCodeTransformServiceImpl gxFormCodeTransformer = new GXFormCodeTransformServiceImpl();
            GXFormCodeResult gxFormCodeResult = gxFormCodeTransformer.transform(formScript);

            Assert.assertEquals("SELECT" + System.lineSeparator() +
                    "    TestJoinTable.name" + System.lineSeparator() +
                    "FROM" + System.lineSeparator() +
                    "    geframe.TestJoinTable TestJoinTable" + System.lineSeparator() +
                    "    INNER JOIN geframe.TestTable TestTable ON TestJoinTable.name = TestTable.name" + System.lineSeparator() +
                    "    AND TestJoinTable.ID = TestTable.ID" + System.lineSeparator() +
                    "WHERE" + System.lineSeparator() +
                    "    TestJoinTable.updatedDT = ?" + System.lineSeparator() +
                    "GROUP BY" + System.lineSeparator() +
                    "    TestJoinTable.name" + System.lineSeparator() +
                    "ORDER BY" + System.lineSeparator() +
                    "    TestJoinTable.ID", gxFormCodeResult.getSqlScript());
            Assert.assertEquals("description", gxFormCodeResult.getDescription());
            Assert.assertEquals(2, gxFormCodeResult.getApiCodes().size());
            Assert.assertEquals("Map<String, Object> whereParams = new HashMap<>();" + System.lineSeparator() +
                    "whereParams.put(\"TestJoinTable.updatedDT\",);" + System.lineSeparator() +
                    "GRecordSet result = select(\"TestJoinTable\", \"TestJoinTable\")" + System.lineSeparator() +
                    ".fields(colsAll())" + System.lineSeparator() +
                    ".groupBy(col(\"TestJoinTable.name\"))" + System.lineSeparator() +
                    ".innerJoin(\"TestTable\", \"TestTable\", expMap($(\"TestJoinTable.name = TestTable.name\").AND(\"TestJoinTable.ID = TestTable.ID\"), Collections.emptyMap()))" + System.lineSeparator() +
                    ".orderBy(asc(\"TestJoinTable.ID\"))" + System.lineSeparator() +
                    ".where(expMap($(\"TestJoinTable.updatedDT = :TestJoinTable.updatedDT\"), whereParams))" + System.lineSeparator() +
                    ".findRecordSet();", gxFormCodeResult.getApiCodes().get(new GCompoundApiImpl(GTerminatorApi.FIND_RECORD_SET, GWhereApi.WHERE)));
        }
        {
            GXFormSettingHolder.getSetting(GCodeTransformSetting.class).setUseExpMap(false);
            String sqlScript = "SELECT TestJoinTable.name FROM geframe.TestJoinTable TestJoinTable " +
                    "INNER JOIN geframe.TestTable TestTable ON TestJoinTable.name=TestTable.name AND TestJoinTable.ID=TestTable.ID " +
                    "WHERE TestJoinTable.updatedDT = ? GROUP BY TestJoinTable.name ORDER BY TestJoinTable.ID";

            List<GXFormScriptColumn> whereColumns = new ArrayList<>();
            List<GXFormScriptColumn> selectColumns = new ArrayList<>();
            Set<GCompoundApi> apiTypes = new HashSet<>();
            apiTypes.add(new GCompoundApiImpl(GTerminatorApi.EXECUTE, GWhereApi.WHERE));
            apiTypes.add(new GCompoundApiImpl(GTerminatorApi.EXECUTE_BATCH, GWhereApi.WHERE_UK));

            GXFormEntity xFormEntity = GCreatUtils.gxFormEntityCreat();
            Map<String, GXFormEntity> entities = new HashMap<>();
            entities.put("TestJoinTable", xFormEntity);

            //TODO parameters is empty&null, OK?
            GXFormScript formScript = new GXFormScriptImpl(sqlScript, GCrudType.SELECT,
                    "description", whereColumns, selectColumns, null, apiTypes, entities);

            GXFormCodeTransformServiceImpl gxFormCodeTransformer = new GXFormCodeTransformServiceImpl();
            GXFormCodeResult gxFormCodeResult = gxFormCodeTransformer.transform(formScript);

            Assert.assertEquals("SELECT" + System.lineSeparator() +
                    "    TestJoinTable.name" + System.lineSeparator() +
                    "FROM" + System.lineSeparator() +
                    "    geframe.TestJoinTable TestJoinTable" + System.lineSeparator() +
                    "    INNER JOIN geframe.TestTable TestTable ON TestJoinTable.name = TestTable.name" + System.lineSeparator() +
                    "    AND TestJoinTable.ID = TestTable.ID" + System.lineSeparator() +
                    "WHERE" + System.lineSeparator() +
                    "    TestJoinTable.updatedDT = ?" + System.lineSeparator() +
                    "GROUP BY" + System.lineSeparator() +
                    "    TestJoinTable.name" + System.lineSeparator() +
                    "ORDER BY" + System.lineSeparator() +
                    "    TestJoinTable.ID", gxFormCodeResult.getSqlScript());
            Assert.assertEquals("description", gxFormCodeResult.getDescription());
            Assert.assertEquals(2, gxFormCodeResult.getApiCodes().size());
            Assert.assertEquals("Object[] whereParams = new Object[]{};" + System.lineSeparator() +
                    "GRecordSet result = select(\"TestJoinTable\", \"TestJoinTable\")" + System.lineSeparator() +
                    ".fields(colsAll())" + System.lineSeparator() +
                    ".groupBy(col(\"TestJoinTable.name\"))" + System.lineSeparator() +
                    ".innerJoin(\"TestTable\", \"TestTable\", exp($(\"TestJoinTable.name = TestTable.name\").AND(\"TestJoinTable.ID = TestTable.ID\")))" + System.lineSeparator() +
                    ".orderBy(asc(\"TestJoinTable.ID\"))" + System.lineSeparator() +
                    ".where(exp($(\"TestJoinTable.updatedDT = ?\"), whereParams))" + System.lineSeparator() +
                    ".findRecordSet();", gxFormCodeResult.getApiCodes().get(new GCompoundApiImpl(GTerminatorApi.FIND_RECORD_SET, GWhereApi.WHERE)));
        }
        {
            String sqlScript = "SELECT TestJoinTable.name FROM geframe.TestJoinTable TestJoinTable " +
                    "INNER JOIN geframe.TestTable TestTable ON TestJoinTable.name=TestTable.name AND TestJoinTable.ID=TestTable.ID " +
                    "WHERE TestJoinTable.updatedDT = ? GROUP BY TestJoinTable.name ORDER BY TestJoinTable.ID";

            List<GXFormScriptColumn> whereColumns = new ArrayList<>();
            List<GXFormScriptColumn> selectColumns = new ArrayList<>();
            Set<GCompoundApi> apiTypes = new HashSet<>();
            apiTypes.add(new GCompoundApiImpl(GTerminatorApi.EXECUTE, GWhereApi.WHERE));
            apiTypes.add(new GCompoundApiImpl(GTerminatorApi.EXECUTE_BATCH, GWhereApi.WHERE_UK));

            GXFormEntity xFormEntity = GCreatUtils.gxFormEntityCreat();
            Map<String, GXFormEntity> entities = new HashMap<>();
            entities.put("TestJoinTable", xFormEntity);

            //TODO parameters is empty&null, OK?
            GXFormScript formScript = new GXFormScriptImpl(sqlScript, GCrudType.SELECT,
                    "description", whereColumns, selectColumns, null, apiTypes, entities);

            GXFormCodeTransformServiceImpl gxFormCodeTransformer = new GXFormCodeTransformServiceImpl();
            GXFormCodeResult gxFormCodeResult = gxFormCodeTransformer.transform(formScript);

            Assert.assertEquals("SELECT" + System.lineSeparator() +
                    "    TestJoinTable.name" + System.lineSeparator() +
                    "FROM" + System.lineSeparator() +
                    "    geframe.TestJoinTable TestJoinTable" + System.lineSeparator() +
                    "    INNER JOIN geframe.TestTable TestTable ON TestJoinTable.name = TestTable.name" + System.lineSeparator() +
                    "    AND TestJoinTable.ID = TestTable.ID" + System.lineSeparator() +
                    "WHERE" + System.lineSeparator() +
                    "    TestJoinTable.updatedDT = ?" + System.lineSeparator() +
                    "GROUP BY" + System.lineSeparator() +
                    "    TestJoinTable.name" + System.lineSeparator() +
                    "ORDER BY" + System.lineSeparator() +
                    "    TestJoinTable.ID", gxFormCodeResult.getSqlScript());
            Assert.assertEquals("description", gxFormCodeResult.getDescription());
            Assert.assertEquals(2, gxFormCodeResult.getApiCodes().size());
            Assert.assertEquals("Object[] whereParams = new Object[]{};" + System.lineSeparator() +
                    "GRecordSet result = select(\"TestJoinTable\", \"TestJoinTable\")" + System.lineSeparator() +
                    ".fields(colsAll())" + System.lineSeparator() +
                    ".groupBy(col(\"TestJoinTable.name\"))" + System.lineSeparator() +
                    ".innerJoin(\"TestTable\", \"TestTable\", exp($(\"TestJoinTable.name = TestTable.name\").AND(\"TestJoinTable.ID = TestTable.ID\")))" + System.lineSeparator() +
                    ".orderBy(asc(\"TestJoinTable.ID\"))" + System.lineSeparator() +
                    ".where(exp($(\"TestJoinTable.updatedDT = ?\"), whereParams))" + System.lineSeparator() +
                    ".findRecordSet();", gxFormCodeResult.getApiCodes().get(new GCompoundApiImpl(GTerminatorApi.FIND_RECORD_SET, GWhereApi.WHERE)));
        }
    }
}