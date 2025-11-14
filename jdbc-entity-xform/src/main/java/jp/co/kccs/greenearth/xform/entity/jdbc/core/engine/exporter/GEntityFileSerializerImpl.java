package jp.co.kccs.greenearth.xform.entity.jdbc.core.engine.exporter;

import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Marshaller;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlElementWrapper;
import jakarta.xml.bind.annotation.XmlRootElement;
import jp.co.kccs.greenearth.commons.GFrameworkException;
import jp.co.kccs.greenearth.framework.jdbc.GColumnType;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GEntity;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GForeignKey;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GPrimaryKey;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GUniqueKey;

import javax.xml.transform.OutputKeys;
import javax.xml.transform.Source;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerConfigurationException;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.sax.SAXSource;
import javax.xml.transform.stream.StreamResult;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class GEntityFileSerializerImpl implements GEntityFileSerializer<GEntity> {
	@Override
	public String serialize(GEntity entity) {
		try {
			Entity xmlEntity = new Entity();
			xmlEntity.phyName = entity.getPhyName();
			xmlEntity.database = entity.getDatabase().getName();
			if (Objects.nonNull(entity.getColumns())) {
				xmlEntity.columns = getColumns(entity);
			}
			if (Objects.nonNull(entity.getPrimaryKey()) && !entity.getPrimaryKey().getReferenceColumns().isEmpty()) {
				xmlEntity.primaryKey = getPrimaryKey(entity.getPrimaryKey());
			}
			if (Objects.nonNull(entity.getUniqueKeys()) && !entity.getUniqueKeys().isEmpty()) {
				xmlEntity.uniqueKeys = getUniqueKeys(entity.getUniqueKeys());
			}
			if (Objects.nonNull(entity.getForeignKeys()) && !entity.getForeignKeys().isEmpty()) {
				xmlEntity.foreignKeys = getForeignKeys(entity.getForeignKeys());
			}

			return marshalToString(xmlEntity);
		} catch (JAXBException e) {
			throw new GFrameworkException(e);
		}
	}
	private List<Entity.Column> getColumns(GEntity entity) {
		List<Entity.Column> columns = new ArrayList<>();
		entity.getColumns().forEach((s, col)-> {
			Entity.Column column = new Entity.Column();
			column.phyName = col.getPhyName();
			column.name = col.getName();
			if (col.getScale() > 0) {
				column.scale = String.valueOf(col.getScale());
			}
			if (col.getSize() > 0) {
				column.size = String.valueOf(col.getSize());
			}
			column.type = getTypeStr(col.getType());
			if (col.isExclusiveKey()) {
				column.exclusiveKey = String.valueOf(col.isExclusiveKey());
			}
			if (Objects.nonNull(col.getGenerateType()) && !col.getGenerateType().isEmpty()) {
				column.generate = col.getGenerateType();
			}
			columns.add(column);
		});
		return columns;
	}
	private List<Entity.ReferenceColumn> getPrimaryKey(GPrimaryKey primaryKey) {
		List<Entity.ReferenceColumn> referenceColumns = new ArrayList<>();
		primaryKey.getReferenceColumns().forEach(col -> {
			Entity.ReferenceColumn referenceColumn = new Entity.ReferenceColumn();
			referenceColumn.refName = col.getName();
			referenceColumns.add(referenceColumn);
		});
		return referenceColumns;
	}

	private List<Entity.UniqueKey> getUniqueKeys(Map<String, GUniqueKey> uniqueKeyMap) {
		List<Entity.UniqueKey> uniqueKeys = new ArrayList<>();
		uniqueKeyMap.forEach((s, uniqueKey) -> {
			Entity.UniqueKey uk = new Entity.UniqueKey();
			List<Entity.ReferenceColumn> referenceColumns = new ArrayList<>();
			uk.name = uniqueKey.getName();
			uniqueKey.getReferenceColumns().forEach(col -> {
				Entity.ReferenceColumn referenceColumn = new Entity.ReferenceColumn();
				referenceColumn.refName = col.getName();
				referenceColumns.add(referenceColumn);
			});
			uk.referenceColumns = referenceColumns;
			uniqueKeys.add(uk);
		});
		return uniqueKeys;
	}
	private List<Entity.ForeignKey> getForeignKeys(Map<String, GForeignKey> foreignKeyMap) {
		List<Entity.ForeignKey> foreignKeys = new ArrayList<>();
		foreignKeyMap.forEach((s, fk)-> {
			Entity.ForeignKey foreignKey = new Entity.ForeignKey();
			List<Entity.ForeignKey.JoinColumn> joinColumns = new ArrayList<>();
			foreignKey.refEntity = fk.getReferenceEntity().getName();
			foreignKey.name = s;
			fk.getJoinColumns().forEach(jc-> {
				Entity.ForeignKey.JoinColumn joinColumn = new Entity.ForeignKey.JoinColumn();
				if (Objects.nonNull(jc.getReferenceColumn())) {
					joinColumn.refName = jc.getReferenceColumn().getName();
				}
				if (Objects.nonNull(jc.getConstValue())) {
					joinColumn.constValue = jc.getConstValue();
				}
				if (Objects.nonNull(jc.getSourceColumn())) {
					joinColumn.srcName = jc.getSourceColumn().getName();
				}
				joinColumns.add(joinColumn);
			});
			foreignKey.joinColumns = joinColumns;
			foreignKeys.add(foreignKey);
		});
		return foreignKeys;
	}

	private static String getTypeStr(GColumnType type) {
		String str = "";
		if (GColumnType.VARCHAR.equals(type)) {
			str = "Varchar";
		} else if (GColumnType.CHAR.equals(type)) {
			str = "Char";
		} else if (GColumnType.BOOLEAN.equals(type)) {
			str = "Boolean";
		} else if (GColumnType.NUMERIC.equals(type)) {
			str = "Numeric";
		} else if (GColumnType.BYTE.equals(type)) {
			str = "Byte";
		} else if (GColumnType.SHORT.equals(type)) {
			str = "Short";
		} else if (GColumnType.INTEGER.equals(type)) {
			str = "Integer";
		} else if (GColumnType.LONG.equals(type)) {
			str = "Long";
		} else if (GColumnType.FLOAT.equals(type)) {
			str = "Float";
		} else if (GColumnType.DOUBLE.equals(type)) {
			str = "Double";
		} else if (GColumnType.DATE.equals(type)) {
			str = "Date";
		} else if (GColumnType.TIMESTAMP.equals(type)) {
			str = "Timestamp";
		} else if (GColumnType.TEXT.equals(type)) {
			str = "Text";
		} else if (GColumnType.CLOB.equals(type)) {
			str = "Clob";
		} else if (GColumnType.BINARY.equals(type)) {
			str = "Binary";
		} else if (GColumnType.BLOB.equals(type)) {
			str = "Blob";
		}

		return str;
	}

	public String marshalToString(Object obj) throws JAXBException {
		JAXBContext context = JAXBContext.newInstance(obj.getClass());
		Marshaller marshaller = context.createMarshaller();
		final ByteArrayOutputStream out = new ByteArrayOutputStream();
		marshaller.marshal(obj, out);
		try {
			out.flush();
		} catch (IOException e) {
			throw new RuntimeException(e);
		}
		return reformatXml(out);
	}

	private String reformatXml(ByteArrayOutputStream out) {
		TransformerFactory transformerFactory = TransformerFactory.newInstance();
		Transformer transformer = null;
		try {
			transformer = transformerFactory.newTransformer();
		} catch (TransformerConfigurationException e) {
			throw new RuntimeException(e);
		}
		byte[] in = out.toByteArray();
		ByteArrayInputStream input = new ByteArrayInputStream(in);
		Source xmlSource = new SAXSource(new org.xml.sax.InputSource(input));
		transformer.setOutputProperty(OutputKeys.INDENT, "yes");
		transformer.setOutputProperty(OutputKeys.STANDALONE, "yes");
		transformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "2");

		StringWriter writer = new StringWriter();
		StreamResult result = new StreamResult(writer);

		try {
			transformer.transform(xmlSource, result);
		} catch (TransformerException e) {
			throw new RuntimeException(e);
		}

		return writer.toString();
	}
	@XmlRootElement(name = "Entity")
	private static class Entity {
		@XmlAttribute
		private String database;
		@XmlAttribute
		private String phyName;
		@XmlElementWrapper(name = "Columns")
		@XmlElement(name = "Column")
		private List<Column> columns;

		@XmlElementWrapper(name = "PrimaryKey")
		@XmlElement(name = "ReferenceColumn")
		private List<ReferenceColumn> primaryKey;


		@XmlElementWrapper(name = "UniqueKeys")
		@XmlElement(name = "UniqueKey")
		private List<UniqueKey> uniqueKeys;

		@XmlElementWrapper(name = "ForeignKeys")
		@XmlElement(name = "ForeignKey")
		private List<ForeignKey> foreignKeys;



		private static class Column {
			@XmlAttribute
			private String name;
			@XmlAttribute
			private String phyName;
			@XmlAttribute
			private String type;
			@XmlAttribute
			private String size;
			@XmlAttribute
			private String scale;
			@XmlAttribute
			private String generate;
			@XmlAttribute
			private String exclusiveKey;
		}
		private static class ReferenceColumn {
			@XmlAttribute
			private String refName;
		}
		private static class UniqueKey {
			@XmlAttribute
			private String name;
			@XmlElement(name = "ReferenceColumn")
			private List<ReferenceColumn> referenceColumns;

		}
		private static class ForeignKey {
			@XmlAttribute
			private String name;
			@XmlAttribute
			private String refEntity;
			@XmlElement(name = "JoinColumn")
			private List<JoinColumn> joinColumns;

			private static class JoinColumn {
				@XmlAttribute
				private String refName;
				@XmlAttribute
				private String srcName;
				@XmlAttribute
				private String constValue;
			}
		}
	}
}
