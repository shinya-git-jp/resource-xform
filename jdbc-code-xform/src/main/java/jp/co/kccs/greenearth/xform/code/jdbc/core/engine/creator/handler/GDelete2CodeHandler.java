package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler;

import jp.co.kccs.greenearth.framework.jdbc.GQuery;
import jp.co.kccs.greenearth.framework.jdbc.entity.GEntityDelete;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GApiCode;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GApiCodeImpl;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GCompoundApi;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GCompoundApiImpl;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GTerminatorApi;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GWhereApi;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GSqlStatement;
import lombok.AllArgsConstructor;
import net.sf.jsqlparser.statement.Statement;
import net.sf.jsqlparser.statement.delete.Delete;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@AllArgsConstructor
public class GDelete2CodeHandler implements GQuery2CodeHandler<GEntityDelete, Statement> {
	private List<GQuery2CodePartHandler<GEntityDelete, Statement>> partHandlers;

	@Override
	public boolean canHandle(GQuery<?> query, GSqlStatement<Statement> statement) {
		return GEntityDelete.class.isAssignableFrom(query.getClass()) && statement.getStatement() instanceof Delete;
	}

	@Override
	public GApiCode handle(GEntityDelete query, GSqlStatement<Statement> statement) {
		List<GApiCode> outputs = new ArrayList<>();
		for (GQuery2CodePartHandler<GEntityDelete, Statement> partHandler : partHandlers) {
			outputs.add(partHandler.handle(query, statement));
		}
		String code = outputs.stream().filter(output-> !output.getApiCode().isEmpty()).map(GApiCode::getApiCode).collect(Collectors.joining(System.lineSeparator()));
		return new GApiCodeImpl(code + ";", createCompoundApi(outputs));
	}
	private GCompoundApi createCompoundApi(List<GApiCode> outputs) {
		List<GCompoundApi> compoundApis = outputs.stream().filter(output-> Objects.nonNull(output.getApiType())).map(GApiCode::getApiType).toList();
		GTerminatorApi terminatorApi = null;
		GWhereApi whereApi = null;
		for (GCompoundApi compoundApi : compoundApis) {
			if (Objects.nonNull(compoundApi.getTerminatorType())) {
				terminatorApi = compoundApi.getTerminatorType();
			}
			if (Objects.nonNull(compoundApi.getWhereType())) {
				whereApi = compoundApi.getWhereType();
			}
		}
		return new GCompoundApiImpl(terminatorApi, whereApi);
	}
}
