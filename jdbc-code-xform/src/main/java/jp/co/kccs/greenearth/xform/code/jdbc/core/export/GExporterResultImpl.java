package jp.co.kccs.greenearth.xform.code.jdbc.core.export;

import jp.co.kccs.greenearth.xform.code.jdbc.core.service.GXFormCodeResult;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
public class GExporterResultImpl implements GExporterResult<List<GXFormCodeResult>, byte[]> {
	private String mediaType;
	private List<GXFormCodeResult> data;
	private byte[] result;

	@Override
	public int getDataSize() {
		return data.size();
	}
}
