package jp.co.kccs.greenearth.xform.entity.jdbc.core.engine.exporter;

import jp.co.kccs.greenearth.commons.GFrameworkUtils;
import jp.co.kccs.greenearth.commons.di.GDIContainer;
import jp.co.kccs.greenearth.framework.jdbc.GDatabaseImpl;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.*;
import jp.co.kccs.greenearth.xform.entity.jdbc.core.service.GEntityFileDescriptor;
import org.junit.Assert;
import org.junit.Test;

import java.nio.charset.StandardCharsets;
/**
 * {@link jp.co.kccs.greenearth.xform.entity.jdbc.core.engine.exporter.GEntityFileTransformer}のテストケース.<br>
 *
 * @create GEF_NEXT_DATE
 * @author KCSS yangfeng
 * @since GEF_NEXT_VERSION
 */
public class GEntityFileTransformerTest {

	/**
	 * {@link GEntityFileTransformer#export(GEntity)} のテスト.<br>
	 * <br>
	 * エンティティ内容を全部設定した場合、GEntityFileDescriptorに内容を正常に設定される。<br>
	 *
	 * @create GEF_NEXT_DATE
	 * @author KCSS yangfeng
	 * @since GEF_NEXT_VERSION
	 */
	@Test
	public void testExportFull() {

		//[1]エンティティ内容を全部設定した場合、エンティティファイルに内容を正常に作成される。
		GEntity entity = new GEntityImpl("GEntityFileTransformerTestEntity");
		entity = GEntityCreatUtils.GEntityCreat(entity);

		GEntityFileTransformer transformer = GEntityFileTransformer.getInstance();
		GEntityFileDescriptor entityFileDescriptor = transformer.export(entity);

		Assert.assertEquals("<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?>\r\n" +
				"<Entity database=\"MainDataSource\" phyName=\"phyEntityName\">\r\n" +
				"  <Columns>\r\n" +
				"    <Column name=\"ObjectID\" phyName=\"ObjectIDPhy\" type=\"Long\" size=\"8\"/>\r\n" +
				"    <Column name=\"TypeCD\" phyName=\"TypeCDPhy\" type=\"Varchar\" size=\"6\"/>\r\n" +
				"    <Column name=\"DateVAL\" phyName=\"DateVALPhy\" type=\"Date\"/>\r\n" +
				"    <Column name=\"DoubleVAL\" phyName=\"DoubleVALPhy\" type=\"Double\" size=\"20\"/>\r\n" +
				"    <Column name=\"Identifying\" phyName=\"IdentifyingPhy\" type=\"Char\" size=\"1\"/>\r\n" +
				"    <Column name=\"StockQT\" phyName=\"StockQTPhy\" type=\"Numeric\" size=\"6\" scale=\"2\"/>\r\n" +
				"    <Column name=\"BinaryVAL\" phyName=\"BinaryVALPhy\" type=\"Binary\" size=\"3\"/>\r\n" +
				"    <Column name=\"ExclusiveFG\" phyName=\"ExclusiveFGPhy\" type=\"Varchar\" size=\"10\" generate=\"Exclusive\" exclusiveKey=\"true\"/>\r\n" +
				"    <Column name=\"BlobVAL\" phyName=\"BlobVALPhy\" type=\"Blob\" size=\"200\"/>\r\n" +
				"    <Column name=\"BooleanVAL\" phyName=\"BooleanVALPhy\" type=\"Boolean\" size=\"1\"/>\r\n" +
				"    <Column name=\"ByteVAL\" phyName=\"ByteVALPhy\" type=\"Byte\" size=\"2\"/>\r\n" +
				"    <Column name=\"floatVAL\" phyName=\"floatVALPhy\" type=\"Float\" size=\"5\" scale=\"2\"/>\r\n" +
				"    <Column name=\"IntegerBinaryVAL\" phyName=\"IntegerBinaryVALPhy\" type=\"Integer\" size=\"8\"/>\r\n" +
				"    <Column name=\"LongVarVAL\" phyName=\"LongVarVALPhy\" type=\"\" size=\"12\"/>\r\n" +
				"    <Column name=\"ShortVAL\" phyName=\"ShortVALPhy\" type=\"Short\" size=\"4\"/>\r\n" +
				"    <Column name=\"resultSetVAL\" phyName=\"resultSetVALPhy\" type=\"\" size=\"100\"/>\r\n" +
				"    <Column name=\"textVAL\" phyName=\"textVALPhy\" type=\"Text\" size=\"50\"/>\r\n" +
				"    <Column name=\"clobVAL\" phyName=\"clobVALPhy\" type=\"Clob\" size=\"1000\"/>\r\n" +
				"    <Column name=\"TimestampVAL\" phyName=\"TimestampVALPhy\" type=\"Timestamp\" size=\"19\"/>\r\n" +
				"  </Columns>\r\n" +
				"  <PrimaryKey>\r\n" +
				"    <ReferenceColumn refName=\"ObjectID\"/>\r\n" +
				"    <ReferenceColumn refName=\"TypeCD\"/>\r\n" +
				"  </PrimaryKey>\r\n" +
				"  <UniqueKeys>\r\n" +
				"    <UniqueKey name=\"GEntityFileSerializerTestUniqueKey\">\r\n" +
				"      <ReferenceColumn refName=\"ObjectID\"/>\r\n" +
				"      <ReferenceColumn refName=\"Identifying\"/>\r\n" +
				"    </UniqueKey>\r\n" +
				"  </UniqueKeys>\r\n" +
				"  <ForeignKeys>\r\n" +
				"    <ForeignKey name=\"GEntityFileSerializerTestForeignKey\" refEntity=\"entityRef\">\r\n" +
				"      <JoinColumn refName=\"ObjectID\" srcName=\"ObjectID\"/>\r\n" +
				"      <JoinColumn refName=\"TypeCD\" srcName=\"TypeCD\"/>\r\n" +
				"    </ForeignKey>\r\n" +
				"  </ForeignKeys>\r\n" +
				"</Entity>\r\n", new String(entityFileDescriptor.getResult(), StandardCharsets.UTF_8));

		Assert.assertEquals(entity.getName(), entityFileDescriptor.getName());
	}

	/**
	 * {@link GEntityFileTransformer#export(GEntity)} のテスト.<br>
	 * <br>
	 * エンティティ内容を空白に設定した場合、エンティティファイルに内容（空白）を正常に作成される。<br>
	 *
	 * @create GEF_NEXT_DATE
	 * @author KCSS yangfeng
	 * @since GEF_NEXT_VERSION
	 */
	@Test
	public void testExportEmpty() {

		GEntity entity = new GEntityImpl("GEntityFileTransformerTestEntity");
		entity.setPhyName("phyEntityName");

		GDIContainer diContainer = GFrameworkUtils.getDIContainer();
		GDatabaseImpl database = (GDatabaseImpl) diContainer.getComponent("MainDataSource");
		entity.setDatabase(database);

		GEntityFileTransformer transformer = GEntityFileTransformer.getInstance();
		GEntityFileDescriptor entityFileDescriptor = transformer.export(entity);

		Assert.assertEquals("<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?>\r\n" +
				"<Entity database=\"MainDataSource\" phyName=\"phyEntityName\">\r\n" +
				"  <Columns/>\r\n" +
				"</Entity>\r\n", new String(entityFileDescriptor.getResult(), StandardCharsets.UTF_8));

		Assert.assertEquals(entity.getName(), entityFileDescriptor.getName());
	}
}
