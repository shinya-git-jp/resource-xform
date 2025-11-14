package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler;

import jp.co.kccs.greenearth.commons.GFrameworkException;
import net.sf.jsqlparser.expression.Expression;
import net.sf.jsqlparser.expression.ExpressionVisitor;
import net.sf.jsqlparser.parser.ASTNodeAccessImpl;

public class GOptionalColumnExpression extends ASTNodeAccessImpl implements Expression {
	private Expression expression;
	public GOptionalColumnExpression(Expression expression) {
		this.expression = expression;
	}
	public Expression getExpression() {
		return expression;
	}
	public void setExpression(Expression expression) {
		this.expression = expression;
	}
	@Override
	public String toString() {
		return String.format("[%s]", expression.toString());
	}

	@Override
	public <T, S> T accept(ExpressionVisitor<T> expressionVisitor, S s) {
		throw new GFrameworkException("not support");
	}

	@Override
	public <T> void accept(ExpressionVisitor<T> expressionVisitor) {
		Expression.super.accept(expressionVisitor);
	}
}
