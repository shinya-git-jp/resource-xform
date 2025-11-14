package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler;

import jp.co.kccs.greenearth.framework.jdbc.entity.GEntitySelect;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GJSqlParserStatement;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GSqlStatement;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts.GSqlStatement2SelectDistinctHandler;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts.GSqlStatement2SelectFieldHandler;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts.GSqlStatement2SelectGroupByHandler;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts.GSqlStatement2SelectHavingHandler;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts.GSqlStatement2SelectJoinHandler;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts.GSqlStatement2SelectOrderByHandler;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts.GSqlStatement2SelectWhereHandler;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import net.sf.jsqlparser.statement.Statement;
import net.sf.jsqlparser.statement.select.ParenthesedSelect;

import java.io.Serial;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
public class GParenthesedSelect extends ParenthesedSelect {
	@Serial
	private static final long serialVersionUID = 1L;
	private ParenthesedSelect parenthesedSelect;
	private transient GSqlStatement2SelectHandler selectHandler;
	public GParenthesedSelect(ParenthesedSelect parenthesedSelect) {
		this.parenthesedSelect = parenthesedSelect;
		this.selectHandler = new GSqlStatement2SelectHandler(
				List.of(new GSqlStatement2SelectJoinHandler(),
						new GSqlStatement2SelectFieldHandler(),
						new GSqlStatement2SelectDistinctHandler(),
						new GSqlStatement2SelectGroupByHandler(),
						new GSqlStatement2SelectHavingHandler(),
						new GSqlStatement2SelectOrderByHandler(),
						new GSqlStatement2SelectWhereHandler())
		);
	}

	public GEntitySelect getEntitySelect() {
		GSqlStatement<Statement> statement = new GJSqlParserStatement(parenthesedSelect.getPlainSelect());
		return selectHandler.handle(statement);
	}

	@Override
	public String toString() {
		return ":{QUERY}";
	}
}
