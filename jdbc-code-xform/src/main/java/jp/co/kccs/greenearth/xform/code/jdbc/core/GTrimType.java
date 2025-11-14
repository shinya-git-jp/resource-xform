package jp.co.kccs.greenearth.xform.code.jdbc.core;

public enum GTrimType {
	LEFT("LTRIM"),
	RIGHT("RTRIM"),
	BOTH("TRIM");
	String trimExpression;
	GTrimType(String trimExpression) {
		this.trimExpression = trimExpression;
	}

	public String getTrimExpression() {
		return trimExpression;
	}
}
