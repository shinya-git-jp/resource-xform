package jp.co.kccs.greenearth.xform.code.jdbc.core.service;


import jp.co.kccs.greenearth.xform.code.jdbc.core.GLikeType;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GTrimType;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts.GCreatUtils;
import jp.co.kccs.greenearth.xform.jdbc.common.*;
import org.junit.Assert;
import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

public class GXFormScriptColumnBuilderImplTest {

    /**
     * {@link GXFormScriptColumnBuilderImpl#finish()} のテスト.<br>
     * <br>
     * 設定なしの場合、finish()の結果を確認する。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testFinishEmpty() {

        GXFormScriptBuilderImpl gxFormScriptBuilder = new GXFormScriptBuilderImpl();
        List<GXFormScriptColumn> whereColumns = new ArrayList<>();
        List<GXFormScriptColumn> selectColumns = new ArrayList<>();
		List<GXFormScriptColumn> scriptColumns = new ArrayList<>();

        GXFormScriptColumnBuilderImpl builder =
                new GXFormScriptColumnBuilderImpl(gxFormScriptBuilder, scriptColumns, whereColumns, selectColumns);

        builder.finish();

        Assert.assertEquals(0, whereColumns.size());
        Assert.assertEquals(0, selectColumns.size());

    }

    /**
     * {@link GXFormScriptColumnBuilderImpl#finish()} のテスト.<br>
     * <br>
     * 設定あり、かつisWhereColumnを「True」とisSelectColumnを「true」に設定した場合、finish()の結果を確認する。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testFinish_whereAndSelectColumn() {

        GXFormEntity xFormEntity = GCreatUtils.gxFormEntityCreat();
        GXFormScriptBuilderImpl gxFormScriptBuilder = new GXFormScriptBuilderImpl();
        List<GXFormScriptColumn> whereColumns = new ArrayList<>();
        List<GXFormScriptColumn> selectColumns = new ArrayList<>();
		List<GXFormScriptColumn> scriptColumns = new ArrayList<>();

        GXFormScriptColumnBuilderImpl builder =
                new GXFormScriptColumnBuilderImpl(gxFormScriptBuilder, scriptColumns, whereColumns, selectColumns);

                builder.type(GColumnType.VARCHAR)
                    .phyName("phyObjectID")
                    .name("objectID")
                    .trimColumn(GTrimType.LEFT)
                    .trimValue(GTrimType.LEFT)
                    .like(GLikeType.LIKE_PREFIX)
                    .optional(true)
                    .alias("aliasObjectID")
                    .size(10)
                    .scale(0)
                    .generateType(GGenerateType.RANDOM_ID)
                    .entity(xFormEntity)
                    .exclusiveKey(true)
                    .isSelectColumn(true)
                    .isWhereColumn(true)
                    .finish()
                .build();

        Assert.assertEquals(1, whereColumns.size());

        GXFormScriptColumnImpl gxFormScriptColumn = (GXFormScriptColumnImpl) whereColumns.get(0);

        Assert.assertEquals("objectID", gxFormScriptColumn.getName());
        Assert.assertEquals(GTrimType.LEFT, gxFormScriptColumn.getTrimColumn());
        Assert.assertEquals(GTrimType.LEFT, gxFormScriptColumn.getTrimValue());
        Assert.assertTrue( gxFormScriptColumn.isOptional());
        Assert.assertEquals(GLikeType.LIKE_PREFIX, gxFormScriptColumn.getLikeType());
        Assert.assertEquals("aliasObjectID", gxFormScriptColumn.getAlias());
        Assert.assertEquals(GColumnType.VARCHAR, gxFormScriptColumn.getType());
        Assert.assertEquals(10, gxFormScriptColumn.getSize());
        Assert.assertEquals(0, gxFormScriptColumn.getScale());
        Assert.assertEquals("phyObjectID", gxFormScriptColumn.getPhyName());
        Assert.assertTrue(gxFormScriptColumn.isExclusiveKey());
        Assert.assertEquals(GGenerateType.RANDOM_ID, gxFormScriptColumn.getGenerateType());

        GXFormEntity entity = gxFormScriptColumn.getEntity();

        Assert.assertEquals("TestJoinTable", entity.getName());
        Assert.assertEquals("TestJoinTable", entity.getPhyName());
        Assert.assertEquals("MainDataSource",entity.getDatabaseName());
        Assert.assertEquals(1, entity.getColumns().size());
        Assert.assertEquals("name", entity.getColumns().get(0).getName());
        Assert.assertEquals("name", entity.getColumns().get(0).getPhyName());
        Assert.assertEquals(GColumnType.VARCHAR, entity.getColumns().get(0).getType());
        Assert.assertEquals(20, entity.getColumns().get(0).getSize());
        Assert.assertEquals(GGenerateType.RANDOM_ID, entity.getColumns().get(0).getGenerateType());

        Assert.assertEquals(2, entity.getPrimaryKey().size());
        Assert.assertEquals("objectID", entity.getPrimaryKey().get(0).getName());
        Assert.assertEquals("objectID", entity.getPrimaryKey().get(0).getPhyName());
        Assert.assertEquals(GColumnType.VARCHAR, entity.getPrimaryKey().get(0).getType());
        Assert.assertEquals(36, entity.getPrimaryKey().get(0).getSize());
        Assert.assertEquals(xFormEntity, entity.getPrimaryKey().get(0).getEntity());
        Assert.assertEquals("ID", entity.getPrimaryKey().get(1).getName());
        Assert.assertEquals("ID", entity.getPrimaryKey().get(1).getPhyName());
        Assert.assertEquals(GColumnType.VARCHAR, entity.getPrimaryKey().get(1).getType());
        Assert.assertEquals(10, entity.getPrimaryKey().get(1).getSize());

        Assert.assertEquals(1, entity.getUniqueKeys().size());
        Assert.assertEquals(3, entity.getUniqueKeys().get("itemNAKey").size());
        Assert.assertEquals("objectID", entity.getUniqueKeys().get("itemNAKey").get(0).getName());
        Assert.assertEquals("objectID", entity.getUniqueKeys().get("itemNAKey").get(0).getPhyName());
        Assert.assertEquals(36, entity.getUniqueKeys().get("itemNAKey").get(0).getSize());
        Assert.assertEquals(GColumnType.VARCHAR, entity.getUniqueKeys().get("itemNAKey").get(0).getType());
        Assert.assertEquals("registeredDT", entity.getUniqueKeys().get("itemNAKey").get(1).getName());
        Assert.assertEquals("registeredDT", entity.getUniqueKeys().get("itemNAKey").get(1).getPhyName());
        Assert.assertEquals(GColumnType.DATE, entity.getUniqueKeys().get("itemNAKey").get(1).getType());
        Assert.assertEquals("updatedDT", entity.getUniqueKeys().get("itemNAKey").get(2).getName());
        Assert.assertEquals("updatedDT", entity.getUniqueKeys().get("itemNAKey").get(2).getPhyName());
        Assert.assertEquals(GColumnType.TIMESTAMP, entity.getUniqueKeys().get("itemNAKey").get(2).getType());

        Assert.assertEquals(1, entity.getForeignKeys().size(), 1);
        Assert.assertEquals("testJoinForeignKey", entity.getForeignKeys().get("testJoinForeignKey").getName());
        Assert.assertEquals("TestTable", entity.getForeignKeys().get("testJoinForeignKey").getRefEntity());
        Assert.assertEquals(xFormEntity, entity.getForeignKeys().get("testJoinForeignKey").getEntity());
        Assert.assertEquals(2, entity.getForeignKeys().get("testJoinForeignKey").getColumns().size());
        Assert.assertEquals("ID", entity.getForeignKeys().get("testJoinForeignKey").getColumns().get(0).getSrcColumn());
        Assert.assertEquals("ID", entity.getForeignKeys().get("testJoinForeignKey").getColumns().get(0).getRefColumn());
        Assert.assertEquals(null, entity.getForeignKeys().get("testJoinForeignKey").getColumns().get(0).getConstValue());
        Assert.assertEquals(false, entity.getForeignKeys().get("testJoinForeignKey").getColumns().get(0).isNull());
        Assert.assertEquals(false, entity.getForeignKeys().get("testJoinForeignKey").getColumns().get(0).isBindParameter());
        Assert.assertEquals("name", entity.getForeignKeys().get("testJoinForeignKey").getColumns().get(1).getSrcColumn());
        Assert.assertEquals("name", entity.getForeignKeys().get("testJoinForeignKey").getColumns().get(1).getRefColumn());
        Assert.assertEquals(null, entity.getForeignKeys().get("testJoinForeignKey").getColumns().get(1).getConstValue());
        Assert.assertEquals(false, entity.getForeignKeys().get("testJoinForeignKey").getColumns().get(1).isNull());
        Assert.assertEquals(false, entity.getForeignKeys().get("testJoinForeignKey").getColumns().get(1).isBindParameter());


        Assert.assertEquals(1, selectColumns.size());

        gxFormScriptColumn = (GXFormScriptColumnImpl) selectColumns.get(0);

        Assert.assertEquals("objectID", gxFormScriptColumn.getName());
        Assert.assertEquals(GTrimType.LEFT, gxFormScriptColumn.getTrimColumn());
        Assert.assertEquals(GTrimType.LEFT, gxFormScriptColumn.getTrimValue());
        Assert.assertTrue( gxFormScriptColumn.isOptional());
        Assert.assertEquals(GLikeType.LIKE_PREFIX, gxFormScriptColumn.getLikeType());
        Assert.assertEquals("aliasObjectID", gxFormScriptColumn.getAlias());
        Assert.assertEquals(GColumnType.VARCHAR, gxFormScriptColumn.getType());
        Assert.assertEquals(10, gxFormScriptColumn.getSize());
        Assert.assertEquals(0, gxFormScriptColumn.getScale());
        Assert.assertEquals("phyObjectID", gxFormScriptColumn.getPhyName());
        Assert.assertTrue( gxFormScriptColumn.isExclusiveKey());
        Assert.assertEquals(GGenerateType.RANDOM_ID, gxFormScriptColumn.getGenerateType());

        GXFormEntity entitySelect = gxFormScriptColumn.getEntity();
        Assert.assertTrue(entitySelect.equals(entity));
    }

    /**
     * {@link GXFormScriptColumnBuilderImpl#finish()} のテスト.<br>
     * <br>
     * 設定あり、かつisWhereColumnを「false」とisSelectColumnを「True」に設定した場合、finish()の結果を確認する。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testFinish_selectColumn() {

        GXFormScriptBuilderImpl gxFormScriptBuilder = new GXFormScriptBuilderImpl();
        List<GXFormScriptColumn> whereColumns = new ArrayList<>();
        List<GXFormScriptColumn> selectColumns = new ArrayList<>();
		List<GXFormScriptColumn> scriptColumns = new ArrayList<>();

        GXFormScriptColumnBuilderImpl builder = new GXFormScriptColumnBuilderImpl(gxFormScriptBuilder, scriptColumns, whereColumns, selectColumns);
                builder
                .name("xFormEntityColumnName")
                .type(GColumnType.VARCHAR)
                .phyName("phyObjectID")
                .name("objectID")
                .trimColumn(GTrimType.LEFT)
                .trimValue(GTrimType.LEFT)
                .like(GLikeType.LIKE_PREFIX)
                .optional(true)
                .alias("aliasObjectID")
                .size(10)
                .scale(0)
                .generateType(GGenerateType.RANDOM_ID)
                .alias("aliasObjectID")
                .exclusiveKey(false)
                .isSelectColumn(true)
                .isWhereColumn(false)
                .finish();

        Assert.assertEquals(0, whereColumns.size());

        Assert.assertEquals(1, selectColumns.size());
        GXFormScriptColumn gxFormScriptColumn = selectColumns.get(0);

        Assert.assertEquals("objectID", gxFormScriptColumn.getName());
        Assert.assertEquals(GTrimType.LEFT, gxFormScriptColumn.getTrimColumn());
        Assert.assertEquals(GTrimType.LEFT, gxFormScriptColumn.getTrimValue());
        Assert.assertTrue(gxFormScriptColumn.isOptional());
        Assert.assertEquals(GLikeType.LIKE_PREFIX, gxFormScriptColumn.getLikeType());
        Assert.assertEquals("aliasObjectID", gxFormScriptColumn.getAlias());
        Assert.assertEquals(GColumnType.VARCHAR, gxFormScriptColumn.getType());
        Assert.assertEquals(10, gxFormScriptColumn.getSize());
        Assert.assertEquals(0, gxFormScriptColumn.getScale());
        Assert.assertEquals("phyObjectID", gxFormScriptColumn.getPhyName());
        Assert.assertFalse(gxFormScriptColumn.isExclusiveKey());
        Assert.assertEquals(GGenerateType.RANDOM_ID, gxFormScriptColumn.getGenerateType());

        Assert.assertEquals(null, gxFormScriptColumn.getEntity());

    }

    /**
     * {@link GXFormScriptColumnBuilderImpl#finish()} のテスト.<br>
     * <br>
     * finish()の結果を確認する。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testFinish_whereColumn() {

        GXFormScriptBuilderImpl gxFormScriptBuilder = new GXFormScriptBuilderImpl();
        List<GXFormScriptColumn> whereColumns = new ArrayList<>();
        List<GXFormScriptColumn> selectColumns = new ArrayList<>();
		List<GXFormScriptColumn> scriptColumns = new ArrayList<>();

        GXFormScriptColumnBuilderImpl builder = new GXFormScriptColumnBuilderImpl(gxFormScriptBuilder, scriptColumns, whereColumns, selectColumns);
        builder
                .name("xFormEntityColumnName")
                .type(GColumnType.VARCHAR)
                .phyName("phyObjectID")
                .name("objectID")
                .trimColumn(GTrimType.LEFT)
                .trimValue(GTrimType.LEFT)
                .like(GLikeType.LIKE_PREFIX)
                .optional(true)
                .alias("aliasObjectID")
                .size(10)
                .scale(0)
                .generateType(GGenerateType.RANDOM_ID)
                .alias("aliasObjectID")
                .exclusiveKey(false)
                .isSelectColumn(false)
                .isWhereColumn(true)
                .finish();

        Assert.assertEquals(0, selectColumns.size());
        Assert.assertEquals(1, whereColumns.size());

        GXFormScriptColumn gxFormScriptColumn = whereColumns.get(0);

        Assert.assertEquals("objectID", gxFormScriptColumn.getName());
        Assert.assertEquals(GTrimType.LEFT, gxFormScriptColumn.getTrimColumn());
        Assert.assertEquals(GTrimType.LEFT, gxFormScriptColumn.getTrimValue());
        Assert.assertTrue(gxFormScriptColumn.isOptional());
        Assert.assertEquals(GLikeType.LIKE_PREFIX, gxFormScriptColumn.getLikeType());
        Assert.assertEquals("aliasObjectID", gxFormScriptColumn.getAlias());
        Assert.assertEquals(GColumnType.VARCHAR, gxFormScriptColumn.getType());
        Assert.assertEquals(10, gxFormScriptColumn.getSize());
        Assert.assertEquals(0, gxFormScriptColumn.getScale());
        Assert.assertEquals("phyObjectID", gxFormScriptColumn.getPhyName());
        Assert.assertFalse( gxFormScriptColumn.isExclusiveKey());
        Assert.assertEquals(GGenerateType.RANDOM_ID, gxFormScriptColumn.getGenerateType());

        Assert.assertEquals(null, gxFormScriptColumn.getEntity());

    }

    /**
     * {@link GXFormScriptColumnBuilderImpl#finish()} のテスト.<br>
     * <br>
     * 設定あり、かつisWhereColumnを「false」とisSelectColumnを「false」に設定した場合、finish()の結果を確認する。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testFinish() {

        GXFormScriptBuilderImpl gxFormScriptBuilder = new GXFormScriptBuilderImpl();
        List<GXFormScriptColumn> whereColumns = new ArrayList<>();
        List<GXFormScriptColumn> selectColumns = new ArrayList<>();
		List<GXFormScriptColumn> scriptColumns = new ArrayList<>();

        GXFormScriptColumnBuilderImpl builder = new GXFormScriptColumnBuilderImpl(gxFormScriptBuilder, scriptColumns, whereColumns, selectColumns);
        builder
                .name("xFormEntityColumnName")
                .type(GColumnType.VARCHAR)
                .phyName("phyObjectID")
                .name("objectID")
                .trimColumn(GTrimType.LEFT)
                .trimValue(GTrimType.LEFT)
                .like(GLikeType.LIKE_PREFIX)
                .optional(true)
                .alias("aliasObjectID")
                .size(10)
                .scale(0)
                .generateType(GGenerateType.RANDOM_ID)
                .alias("aliasObjectID")
                .exclusiveKey(false)
                .isSelectColumn(false)
                .isWhereColumn(false)
                .finish();

        Assert.assertEquals(0, whereColumns.size());
        Assert.assertEquals(0, selectColumns.size());

    }

    /**
     * {@link GXFormScriptColumnBuilderImpl#finish()} のテスト.<br>
     * <br>
     * fromColumn()の結果を確認する。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testFromColumn() {

        GXFormScriptBuilderImpl gxFormScriptBuilder = new GXFormScriptBuilderImpl();
        List<GXFormScriptColumn> whereColumns = new ArrayList<>();
        List<GXFormScriptColumn> selectColumns = new ArrayList<>();
        GXFormEntity xFormEntity = GCreatUtils.gxFormEntityCreat();
		List<GXFormScriptColumn> scriptColumns = new ArrayList<>();

        GXFormEntityColumn column = new GXFormEntityColumnImpl(
                GColumnType.TEXT, "columnName",11,0,"phyColumnName",
                false, GGenerateType.RANDOM_ID, xFormEntity
        );

        GXFormScriptColumnBuilderImpl builder = new GXFormScriptColumnBuilderImpl(gxFormScriptBuilder, scriptColumns, whereColumns, selectColumns);

        builder.fromColumn(column);
        builder.isSelectColumn(true);
        builder.finish();

        Assert.assertEquals(1, selectColumns.size());

        GXFormScriptColumn gxFormScriptColumn = selectColumns.get(0);

        Assert.assertEquals("columnName", gxFormScriptColumn.getName());
        Assert.assertEquals(GColumnType.TEXT, gxFormScriptColumn.getType());
        Assert.assertEquals(11, gxFormScriptColumn.getSize());
        Assert.assertEquals(0, gxFormScriptColumn.getScale());
        Assert.assertEquals("phyColumnName", gxFormScriptColumn.getPhyName());
        Assert.assertFalse( gxFormScriptColumn.isExclusiveKey());
        Assert.assertEquals(GGenerateType.RANDOM_ID, gxFormScriptColumn.getGenerateType());

        Assert.assertTrue(xFormEntity.equals(gxFormScriptColumn.getEntity()));

    }

}