package jp.co.kccs.greenearth.xform.code.jdbc.core.export;

import jp.co.kccs.greenearth.commons.service.GScanComponentService;
import jp.co.kccs.greenearth.commons.service.Modifier;
import jp.co.kccs.greenearth.commons.service.ScanConfiguration;

import java.util.List;
import java.util.Objects;

@ScanConfiguration(
		modifiers = {@Modifier(isPublic = true)},
		scannedAnnotations = ExporterConfiguration.class,
		scannedAssignableTypes = GExporterStrategy.class
)
public class GExporterImpl implements GExporter {

	private List<GExporterStrategy<?, ?>> strategies;
	@Override
	public GExporterResult<?, ?> export(GExporterForm<?> form) {
		if (Objects.isNull(strategies)) {
			load();
		}
		for (GExporterStrategy strategy : strategies) {
			if (strategy.canExport(form)) {
				return (GExporterResult<?, ?>) strategy.export(form);
			}
		}
		return null;
	}
	private void load() {
		strategies = GScanComponentService.getInstance().getScannedInstances(this.getClass());
	}
}
