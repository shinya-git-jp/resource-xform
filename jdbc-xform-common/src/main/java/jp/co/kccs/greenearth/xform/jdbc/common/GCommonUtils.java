package jp.co.kccs.greenearth.xform.jdbc.common;

import java.util.Objects;
import jp.co.kccs.greenearth.commons.GFrameworkUtils;

public class GCommonUtils {
	public static boolean isExclusion(String phyName) {
		String exclusiveKeyColumn = GFrameworkUtils.getProperty("geframe.dao.ExclusiveKey");
		return exclusiveKeyColumn.equals(phyName);
	}

	public static GGenerateType getGenerateType(String generateType) {
		if (Objects.isNull(generateType) || generateType.isEmpty()) {
			return null;
		}
		if (generateType.equals("RegisteredDate")) {
			return GGenerateType.REGISTERED_DATE;
		} else if (generateType.equals("UpdatedDate")) {
			return GGenerateType.UPDATED_DATE;
		} else if (generateType.equals("RandomID")) {
			return GGenerateType.RANDOM_ID;
		}
		return GGenerateType.valueOf(generateType);
	}
}
