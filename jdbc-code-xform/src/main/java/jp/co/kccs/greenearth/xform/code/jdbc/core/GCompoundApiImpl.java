package jp.co.kccs.greenearth.xform.code.jdbc.core;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.Objects;

@Getter
@Setter
@AllArgsConstructor
public class GCompoundApiImpl implements GCompoundApi {
	private GTerminatorApi terminatorType;
	private GWhereApi whereType;

	@Override
	public boolean equals(Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		GCompoundApi compoundApi = (GCompoundApi) o;
		return terminatorType == compoundApi.getTerminatorType() && whereType == compoundApi.getWhereType();
	}
	@Override
	public int hashCode() {
		return Objects.hash(terminatorType, whereType);
	}

	@Override
	public String toString() {
		String output = "";
		if (Objects.nonNull(terminatorType)) {
			output = terminatorType.toString();
		}
		if (Objects.nonNull(whereType)) {
			output += "-" + whereType;
		}
		return output;
	}
}
