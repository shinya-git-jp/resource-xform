package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler;

import net.sf.jsqlparser.expression.Function;

import java.util.Arrays;


public class GFunction extends Function {
	private static final String[] JDBC_FUNCTION = {"COUNT", "SUM", "MAX", "MIN", "AVG", "CONCAT", "SUBSTRING", "LENGTH", "UPPER", "TRIM", "REPLACE", "ABS", "RTRIM", "LTRIM", "LOCATE", "SQRT", "MOD", "FLOOR", "CURRENT_DATE", "CURRENT_TIMESTAMP", "NULLIF", "COALESCE"};
	private final Function expression;
	public GFunction(Function expression) {

		this.expression = expression;
	}
	@Override
	public String toString() {
		if (Arrays.stream(JDBC_FUNCTION).anyMatch(s-> s.equals(expression.getName()))) {
			return "$" + expression;
		}
		return expression.toString();
	}

}
