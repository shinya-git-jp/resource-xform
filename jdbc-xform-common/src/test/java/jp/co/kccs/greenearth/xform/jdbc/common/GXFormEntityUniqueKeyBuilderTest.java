package jp.co.kccs.greenearth.xform.jdbc.common;

import org.junit.Assert;
import org.junit.Test;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GXFormEntityUniqueKeyBuilderTest {
	
	@Test
	public void testEmptyBuild() {
		Map<String, List<GXFormEntityColumn>> uniqueKeyMap = new HashMap<>();
		GXFormEntityUniqueKeyBuilder builder = new GXFormEntityUniqueKeyBuilderImpl(null, uniqueKeyMap);
		builder.finish();
		List<GXFormEntityColumn> uniqueKeys = uniqueKeyMap.get(null);
		
		Assert.assertEquals(uniqueKeys.size(), 0);
	}

	@Test
	public void testFullBuild() {
		
		Map<String, List<GXFormEntityColumn>> uniqueKeyMap = new HashMap<>();
		GXFormEntityUniqueKeyBuilder builder = new GXFormEntityUniqueKeyBuilderImpl(null, uniqueKeyMap);
		builder.name("unionKeyName")
				.addColumn()
					.name("unionKeyColumnName")
					.phyName("unionKeyColumnPhyName")
					.size(32)
					.scale(10)
					.type(GColumnType.DATE)
					.generateType(GGenerateType.REGISTERED_DATE)
					.exclusiveKey(true)
					.finish()
				.addColumn()
					.name("unionKeyColumnName02")
					.phyName("unionKeyColumnPhyName02")
					.size(20)
					.scale(0)
					.type(GColumnType.LONG)
					.generateType(GGenerateType.RANDOM_ID)
					.exclusiveKey(false)
					.finish()
				.finish();
		
		List<GXFormEntityColumn> uniqueKeys = uniqueKeyMap.get("unionKeyName");
		
		Assert.assertEquals(uniqueKeys.size(), 2);
		Assert.assertEquals(uniqueKeys.get(0).getName(), "unionKeyColumnName");
		Assert.assertEquals(uniqueKeys.get(0).getPhyName(), "unionKeyColumnPhyName");
		Assert.assertEquals(uniqueKeys.get(0).getSize(), 32);
		Assert.assertEquals(uniqueKeys.get(0).getScale(), 10);
		Assert.assertEquals(uniqueKeys.get(0).getType(), GColumnType.DATE);
		Assert.assertEquals(uniqueKeys.get(0).getGenerateType(), GGenerateType.REGISTERED_DATE);
		Assert.assertEquals(uniqueKeys.get(0).isExclusiveKey(), true);
		Assert.assertEquals(uniqueKeys.get(0).getEntity(), null);
		Assert.assertEquals(uniqueKeys.get(1).getName(), "unionKeyColumnName02");
		Assert.assertEquals(uniqueKeys.get(1).getPhyName(), "unionKeyColumnPhyName02");
		Assert.assertEquals(uniqueKeys.get(1).getSize(), 20);
		Assert.assertEquals(uniqueKeys.get(1).getScale(), 0);
		Assert.assertEquals(uniqueKeys.get(1).getType(), GColumnType.LONG);
		Assert.assertEquals(uniqueKeys.get(1).getGenerateType(), GGenerateType.RANDOM_ID);
		Assert.assertEquals(uniqueKeys.get(1).isExclusiveKey(), false);
		Assert.assertEquals(uniqueKeys.get(1).getEntity(), null);
	}
}
