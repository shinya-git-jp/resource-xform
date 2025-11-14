package jp.co.kccs.greenearth.xform.jdbc.common;

import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.assertEquals;

public class GXFormEntityColumnByUniqueKeyBuilderTest {

	@Test
	public void testEmptyBuild() {
		List<GXFormEntityColumn> columns = new ArrayList<>();
		GXFormEntityUniqueKeyBuilder uniqueKeyBuilder = new GXFormEntityUniqueKeyBuilderImpl(null, null);
		GXFormEntityColumnByUniqueKeyBuilder builder = new GXFormEntityColumnByUniqueKeyBuilder(uniqueKeyBuilder, columns);
		Object obj = builder.finish();
		GXFormEntityColumn entityColumn = columns.get(0);
		
		assertEquals(obj, uniqueKeyBuilder);
		assertEquals(entityColumn.getName(), null);
		assertEquals(entityColumn.getGenerateType(), null);
		assertEquals(entityColumn.getScale(), 0);
		assertEquals(entityColumn.getSize(), 0);
		assertEquals(entityColumn.getPhyName(), null);
		assertEquals(entityColumn.getType(), null);
		assertEquals(entityColumn.isExclusiveKey(), false);
	}

	@Test
	public void testFullBuild() {
		List<GXFormEntityColumn> columns = new ArrayList<>();
		GXFormEntityUniqueKeyBuilder uniqueKeyBuilder = new GXFormEntityUniqueKeyBuilderImpl(null, null);
		GXFormEntityColumnByUniqueKeyBuilder builder = new GXFormEntityColumnByUniqueKeyBuilder(uniqueKeyBuilder, columns);
		Object obj = builder.name("xFormEntityColumnName")
				.phyName("xFormEntityColumnName")
				.type(GColumnType.VARCHAR)
				.generateType(GGenerateType.RANDOM_ID)
				.size(32)
				.scale(3)
				.exclusiveKey(true)
				.finish();
		
		GXFormEntityColumn entityColumn = columns.get(0);
		assertEquals(obj, uniqueKeyBuilder);
		assertEquals(entityColumn.getName(), "xFormEntityColumnName");
		assertEquals(entityColumn.getPhyName(), "xFormEntityColumnName");
		assertEquals(entityColumn.getType(), GColumnType.VARCHAR);
		assertEquals(entityColumn.getGenerateType(), GGenerateType.RANDOM_ID);
		assertEquals(entityColumn.getSize(), 32);
		assertEquals(entityColumn.getScale(), 3);
		assertEquals(entityColumn.isExclusiveKey(), true);
		
	}
}
