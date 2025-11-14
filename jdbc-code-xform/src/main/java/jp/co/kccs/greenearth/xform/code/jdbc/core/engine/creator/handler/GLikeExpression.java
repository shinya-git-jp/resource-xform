package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler;

import jp.co.kccs.greenearth.xform.code.jdbc.core.GLikeType;
import lombok.Getter;
import lombok.Setter;
import net.sf.jsqlparser.expression.Expression;
import net.sf.jsqlparser.expression.operators.relational.LikeExpression;

import java.util.HashMap;
import java.util.Map;

@Getter
public class GLikeExpression extends LikeExpression {
	private final GLikeType likeType;
	@Setter
	private LikeExpression expression;
	private final Map<GLikeType, String> likeMap;
	public GLikeExpression(GLikeType likeType, LikeExpression expression) {
		this.likeType = likeType;
		this.expression = expression;
		likeMap = new HashMap<>();
		likeMap.put(GLikeType.LIKE_PART, "$CONCAT('%%', $CONCAT(%s, '%%'))");
		likeMap.put(GLikeType.LIKE_SUFFIX, "$CONCAT('%%', %s)");
		likeMap.put(GLikeType.LIKE_PREFIX, "$CONCAT(%s, '%%')");
	}

	@Override
	public String toString() {
		Expression leftExpression = expression.getLeftExpression();
		String rightExpression = String.format(likeMap.get(likeType), expression.getRightExpression());
		String retval = leftExpression + " " + (expression.isNot() ? "NOT " : "") + (expression.getLikeKeyWord() == LikeExpression.KeyWord.SIMILAR_TO ? "SIMILAR TO" : expression.getLikeKeyWord()) + " " + (expression.isUseBinary() ? "BINARY " : "") + rightExpression;
		if (expression.getEscape() != null) {
			retval = retval + " ESCAPE " + expression.getEscape();
		}

		return retval;
	}
}
