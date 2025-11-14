package jp.co.kccs.greenearth.xform.code.jdbc.core.export;

import jp.co.kccs.greenearth.commons.provider.SupportedType;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
public @interface ExporterConfiguration {
	String[] mediaType();
	SupportedType targetType();
}
