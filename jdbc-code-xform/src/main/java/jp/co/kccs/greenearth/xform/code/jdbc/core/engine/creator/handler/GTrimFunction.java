package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler;

import jp.co.kccs.greenearth.xform.code.jdbc.core.GTrimType;
import lombok.Getter;
import lombok.Setter;
import net.sf.jsqlparser.expression.Expression;
import net.sf.jsqlparser.expression.TrimFunction;

import java.util.Objects;

@Getter
@Setter
public class GTrimFunction extends TrimFunction {
	private final Expression expression;
	private final GTrimType trimType;
	public GTrimFunction(Expression expression) {
		this.expression = expression;
		this.trimType = null;
	}
	public GTrimFunction(Expression expression, GTrimType trimType) {
		this.expression = expression;
		this.trimType = trimType;
	}
	@Override
	public String toString() {
		if (Objects.isNull(trimType)) {
			return String.format("$%s", expression.toString());
		}
		return String.format("$%s(%s)", trimType.getTrimExpression(), expression.toString());
	}
}
