package jp.co.kccs.greenearth.xform.code.jdbc.core.export;

public interface GExporterStrategy<I, O> {
	boolean canExport(GExporterForm<I> form);
	GExporterResult<I, O> export(GExporterForm<I> form);

}
