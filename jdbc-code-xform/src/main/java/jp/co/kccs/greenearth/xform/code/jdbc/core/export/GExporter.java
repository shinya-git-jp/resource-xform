package jp.co.kccs.greenearth.xform.code.jdbc.core.export;

public interface GExporter {
	GExporterResult<?, ?> export(GExporterForm<?> form);
}
