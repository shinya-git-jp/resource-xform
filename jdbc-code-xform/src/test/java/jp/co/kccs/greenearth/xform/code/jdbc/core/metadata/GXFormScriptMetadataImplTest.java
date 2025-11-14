package jp.co.kccs.greenearth.xform.code.jdbc.core.metadata;


import jp.co.kccs.greenearth.commons.collection.GListMap;
import jp.co.kccs.greenearth.commons.collection.GListMapImpl;
import jp.co.kccs.greenearth.framework.jdbc.GColumnType;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GColumn;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GColumnImpl;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GLikeType;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GTrimType;
import org.junit.Assert;
import org.junit.Test;


/**
 * {@link package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.GXFormScriptMetadataImpl}のテストケース.<br>
 *
 * @create GEF_NEXT_DATE
 * @author KCSS yangfeng
 * @since GEF_NEXT_VERSION
 */
public class GXFormScriptMetadataImplTest {

    /**
     * {@link GXFormScriptMetadataImpl#getTrimColumnWhereColumns()}のテスト.<br>
     * <br>
     * getTrimColumnWhereColumns()結果を確認する。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testGetTrimColumnWhereColumns() {

        GListMap<GColumn, GXFormScriptMetadata.WhereColumnAttribute> columns = new GListMapImpl<>();
        GXFormScriptMetadata.WhereColumnAttribute whereColumnAttribute = new GXFormScriptMetadataImpl.WhereColumnAttributeImpl();
        GColumn column = new GColumnImpl();

        column.setName("ObjectID");
        column.setType(GColumnType.LONG);
        column.setSize(8);
        column.setPhyName("ObjectIDPhy");

        whereColumnAttribute.setTrimColumn(GTrimType.LEFT);
        whereColumnAttribute.setTrimValue(GTrimType.RIGHT);
        whereColumnAttribute.setLikeType(GLikeType.LIKE_PART);
        whereColumnAttribute.setOptional(true);

        columns.put(column, whereColumnAttribute);

        column = new GColumnImpl();
        column.setName("DateVAL");
        column.setType(GColumnType.DATE);
        column.setPhyName("DateVALPhy");

        whereColumnAttribute = new GXFormScriptMetadataImpl.WhereColumnAttributeImpl();
        whereColumnAttribute.setTrimColumn(GTrimType.RIGHT);
        whereColumnAttribute.setTrimValue(GTrimType.LEFT);
        whereColumnAttribute.setLikeType(GLikeType.LIKE_PREFIX);
        whereColumnAttribute.setOptional(false);

        columns.put(column, whereColumnAttribute);

        GXFormScriptMetadata metadata = new GXFormScriptMetadataImpl();
        metadata.setWhereColumns(columns);

        GListMap<GColumn, GTrimType>  trimColumnWhereColumns = metadata.getTrimColumnWhereColumns();

        Assert.assertEquals(columns.get(0).getTrimColumn(), trimColumnWhereColumns.get(0));
        Assert.assertEquals(columns.get(1).getTrimColumn(), trimColumnWhereColumns.get(1));

        Assert.assertEquals(columns.keySet(), trimColumnWhereColumns.keySet());

    }

    /**
     * {@link GXFormScriptMetadataImpl#getTrimValueWhereColumns()}のテスト.<br>
     * <br>
     * getTrimValueWhereColumns()結果を確認する。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testGetTrimValueWhereColumns() {

        GListMap<GColumn, GXFormScriptMetadata.WhereColumnAttribute> columns = new GListMapImpl<>();
        GXFormScriptMetadata.WhereColumnAttribute whereColumnAttribute = new GXFormScriptMetadataImpl.WhereColumnAttributeImpl();
        GColumn column = new GColumnImpl();

        column.setName("ObjectID");
        column.setType(GColumnType.LONG);
        column.setSize(8);
        column.setPhyName("ObjectIDPhy");

        whereColumnAttribute.setTrimColumn(GTrimType.LEFT);
        whereColumnAttribute.setTrimValue(GTrimType.RIGHT);
        whereColumnAttribute.setLikeType(GLikeType.LIKE_PART);
        whereColumnAttribute.setOptional(true);

        columns.put(column, whereColumnAttribute);

        column = new GColumnImpl();
        column.setName("DateVAL");
        column.setType(GColumnType.DATE);
        column.setPhyName("DateVALPhy");

        whereColumnAttribute = new GXFormScriptMetadataImpl.WhereColumnAttributeImpl();
        whereColumnAttribute.setTrimColumn(GTrimType.RIGHT);
        whereColumnAttribute.setTrimValue(GTrimType.LEFT);
        whereColumnAttribute.setLikeType(GLikeType.LIKE_PREFIX);
        whereColumnAttribute.setOptional(false);

        columns.put(column, whereColumnAttribute);

        GXFormScriptMetadata metadata = new GXFormScriptMetadataImpl();
        metadata.setWhereColumns(columns);

        GListMap<GColumn, GTrimType>  trimValueWhereColumns = metadata.getTrimValueWhereColumns();

        Assert.assertEquals(columns.get(0).getTrimValue(), trimValueWhereColumns.get(0));
        Assert.assertEquals(columns.get(1).getTrimValue(), trimValueWhereColumns.get(1));

        Assert.assertEquals(columns.keySet(), trimValueWhereColumns.keySet());

    }

    /**
     * {@link GXFormScriptMetadataImpl#getOptionalWhereColumns()}のテスト.<br>
     * <br>
     * getOptionalWhereColumns()結果を確認する。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testGetOptionalWhereColumns() {

        GListMap<GColumn, GXFormScriptMetadata.WhereColumnAttribute> columns = new GListMapImpl<>();
        GXFormScriptMetadata.WhereColumnAttribute whereColumnAttribute = new GXFormScriptMetadataImpl.WhereColumnAttributeImpl();
        GColumn column = new GColumnImpl();

        column.setName("ObjectID");
        column.setType(GColumnType.LONG);
        column.setSize(8);
        column.setPhyName("ObjectIDPhy");

        whereColumnAttribute.setTrimColumn(GTrimType.LEFT);
        whereColumnAttribute.setTrimValue(GTrimType.RIGHT);
        whereColumnAttribute.setLikeType(GLikeType.LIKE_PART);
        whereColumnAttribute.setOptional(true);

        columns.put(column, whereColumnAttribute);

        column = new GColumnImpl();
        column.setName("DateVAL");
        column.setType(GColumnType.DATE);
        column.setPhyName("DateVALPhy");

        whereColumnAttribute = new GXFormScriptMetadataImpl.WhereColumnAttributeImpl();
        whereColumnAttribute.setTrimColumn(GTrimType.RIGHT);
        whereColumnAttribute.setTrimValue(GTrimType.LEFT);
        whereColumnAttribute.setLikeType(GLikeType.LIKE_PREFIX);
        whereColumnAttribute.setOptional(false);

        columns.put(column, whereColumnAttribute);

        GXFormScriptMetadata metadata = new GXFormScriptMetadataImpl();
        metadata.setWhereColumns(columns);

        GListMap<GColumn, Boolean>  optionalWhereColumns = metadata.getOptionalWhereColumns();

        Assert.assertEquals(columns.get(0).isOptional(), optionalWhereColumns.get(0));
        Assert.assertEquals(columns.get(1).isOptional(), optionalWhereColumns.get(1));

        Assert.assertEquals(columns.keySet(), optionalWhereColumns.keySet());

    }

    /**
     * {@link GXFormScriptMetadataImpl#getLikeWhereColumns()}のテスト.<br>
     * <br>
     * getLikeWhereColumns()結果を確認する。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testGetLikeWhereColumns() {

        GListMap<GColumn, GXFormScriptMetadata.WhereColumnAttribute> columns = new GListMapImpl<>();
        GXFormScriptMetadata.WhereColumnAttribute whereColumnAttribute = new GXFormScriptMetadataImpl.WhereColumnAttributeImpl();
        GColumn column = new GColumnImpl();

        column.setName("ObjectID");
        column.setType(GColumnType.LONG);
        column.setSize(8);
        column.setPhyName("ObjectIDPhy");

        whereColumnAttribute.setTrimColumn(GTrimType.LEFT);
        whereColumnAttribute.setTrimValue(GTrimType.RIGHT);
        whereColumnAttribute.setLikeType(GLikeType.LIKE_PART);
        whereColumnAttribute.setOptional(true);

        columns.put(column, whereColumnAttribute);

        column = new GColumnImpl();
        column.setName("DateVAL");
        column.setType(GColumnType.DATE);
        column.setPhyName("DateVALPhy");

        whereColumnAttribute = new GXFormScriptMetadataImpl.WhereColumnAttributeImpl();
        whereColumnAttribute.setTrimColumn(GTrimType.RIGHT);
        whereColumnAttribute.setTrimValue(GTrimType.LEFT);
        whereColumnAttribute.setLikeType(GLikeType.LIKE_PREFIX);
        whereColumnAttribute.setOptional(false);

        columns.put(column, whereColumnAttribute);

        GXFormScriptMetadata metadata = new GXFormScriptMetadataImpl();
        metadata.setWhereColumns(columns);

        GListMap<GColumn, GLikeType>  likeWhereColumns = metadata.getLikeWhereColumns();

        Assert.assertEquals(columns.get(0).getLikeType(), likeWhereColumns.get(0));
        Assert.assertEquals(columns.get(1).getLikeType(), likeWhereColumns.get(1));

        Assert.assertEquals(columns.keySet(), likeWhereColumns.keySet());

    }

}