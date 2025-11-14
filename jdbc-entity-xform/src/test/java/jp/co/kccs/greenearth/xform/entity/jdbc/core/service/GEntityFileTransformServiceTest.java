package jp.co.kccs.greenearth.xform.entity.jdbc.core.service;

import jp.co.kccs.greenearth.xform.jdbc.common.GXFormEntity;
import jp.co.kccs.greenearth.xform.jdbc.common.GXFormEntityBuilder;
import jp.co.kccs.greenearth.xform.jdbc.common.GXFormEntityBuilderImpl;
import org.junit.Assert;
import org.junit.Test;
import java.nio.charset.StandardCharsets;

/**
 * {@link jp.co.kccs.greenearth.xform.entity.jdbc.core.service.GEntityFileTransformService}のテストケース.<br>
 *
 * @create GEF_NEXT_DATE
 * @author KCSS yangfeng
 * @since GEF_NEXT_VERSION
 */
public class GEntityFileTransformServiceTest {

	/**
	 * {@link GEntityFileTransformService#transform(GXFormEntity)} のテスト.<br>
	 * <br>
	 * エンティティ内容を全部設定した場合、GEntityFileDescriptorに内容を正常に設定される。<br>
	 *
	 * @create GEF_NEXT_DATE
	 * @author KCSS yangfeng
	 * @since GEF_NEXT_VERSION
	 */
	@Test
	public void testExportFull() {

		// [1]エンティティ内容を全部設定した場合、GEntityFileDescriptorに内容を正常に設定される。
		GEntityFileTransformService transformService = GEntityFileTransformService.getInstance();
		GXFormEntity xFormEntity = GXFormEntityCreatUtils.GXFormEntityCreat();
		GEntityFileDescriptor entityFileDescriptor = transformService.transform(xFormEntity);

		Assert.assertEquals("<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?>\r\n" +
				"<Entity database=\"xFormEntityDatabaseName\" phyName=\"xFormEntityPhysicalNameTest\">\r\n" +
				"  <Columns>\r\n" +
				"    <Column name=\"xFormEntityColumnName\" phyName=\"xFormEntityColumnPhyName\" type=\"Varchar\" size=\"32\" scale=\"5\" generate=\"RandomID\" exclusiveKey=\"true\"/>\r\n" +
				"    <Column name=\"xFormEntityColumnName02\" phyName=\"xFormEntityColumnPhyName02\" type=\"Numeric\" size=\"20\" scale=\"3\" generate=\"RandomID\"/>\r\n" +
				"    <Column name=\"primaryKeyColumnName\" phyName=\"primaryKeyColumnPhyName\" type=\"Varchar\" size=\"32\" scale=\"10\" generate=\"RandomID\"/>\r\n" +
				"    <Column name=\"unionKeyColumnName\" phyName=\"unionKeyColumnPhyName\" type=\"Date\" size=\"32\" scale=\"10\" generate=\"RegisteredDate\" exclusiveKey=\"true\"/>\r\n" +
				"    <Column name=\"unionKeyColumnName02\" phyName=\"unionKeyColumnPhyName02\" type=\"Long\" size=\"20\" generate=\"RandomID\"/>\r\n" +
				"  </Columns>\r\n" +
				"  <PrimaryKey>\r\n" +
				"    <ReferenceColumn refName=\"primaryKeyColumnName\"/>\r\n" +
				"  </PrimaryKey>\r\n" +
				"  <UniqueKeys>\r\n" +
				"    <UniqueKey name=\"unionKeyName\">\r\n" +
				"      <ReferenceColumn refName=\"unionKeyColumnName\"/>\r\n" +
				"      <ReferenceColumn refName=\"unionKeyColumnName02\"/>\r\n" +
				"    </UniqueKey>\r\n" +
				"  </UniqueKeys>\r\n" +
				"  <ForeignKeys>\r\n" +
				"    <ForeignKey name=\"foreignKeyName\" refEntity=\"refEntity\">\r\n" +
				"      <JoinColumn refName=\"xFormEntityDatabaseName\" srcName=\"xFormEntityDatabaseName\"/>\r\n" +
				"      <JoinColumn refName=\"xFormEntityDatabaseName02\" constValue=\"constValue\"/>\r\n" +
				"    </ForeignKey>\r\n" +
				"  </ForeignKeys>\r\n" +
				"</Entity>\r\n", new String(entityFileDescriptor.getResult(), StandardCharsets.UTF_8));

		Assert.assertEquals(xFormEntity.toEntity().getName(), entityFileDescriptor.getName());
	}

	/**
	 * {@link GEntityFileTransformService#transform(GXFormEntity)} のテスト.<br>
	 * <br>
	 * エンティティ内容を空白に設定した場合、GEntityFileDescriptorに内容（空白）を正常に設定される。<br>
	 *
	 * @create GEF_NEXT_DATE
	 * @author KCSS yangfeng
	 * @since GEF_NEXT_VERSION
	 */
	@Test
	public void testExportEmpty() {

		GEntityFileTransformService transformService = GEntityFileTransformService.getInstance();
		GXFormEntityBuilder builder = new GXFormEntityBuilderImpl();
		GXFormEntity xFormEntity = builder.build();
		GEntityFileDescriptor entityFileDescriptor = transformService.transform(xFormEntity);

		Assert.assertEquals("<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?>\r\n" +
				"<Entity>\r\n" +
				"  <Columns/>\r\n" +
				"</Entity>\r\n", new String(entityFileDescriptor.getResult(), StandardCharsets.UTF_8));

		Assert.assertEquals(xFormEntity.toEntity().getName(), entityFileDescriptor.getName());

	}
}
