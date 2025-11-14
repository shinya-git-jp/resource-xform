package jp.co.kccs.greenearth.xform.entity.jdbc.core.engine.exporter;

import jp.co.kccs.greenearth.commons.GFrameworkUtils;
import jp.co.kccs.greenearth.commons.collection.GListMap;
import jp.co.kccs.greenearth.commons.collection.GListMapImpl;
import jp.co.kccs.greenearth.commons.di.GDIContainer;
import jp.co.kccs.greenearth.framework.jdbc.GColumnType;
import jp.co.kccs.greenearth.framework.jdbc.GDatabaseImpl;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class GEntityCreatUtils {

	public static GEntity GEntityCreat(GEntity entity) {

		GEntity entityRef = new GEntityImpl("entityRef");
		entity.setPhyName("phyEntityName");
		entityRef.setPhyName("phyRefEntityName");

		Map<String, GForeignKey> foreignKeyMap = new HashMap<String, GForeignKey>();
		Map<String, GUniqueKey> uniqueKeyMap = new HashMap<String, GUniqueKey>();

		GListMap<String, GColumn> columns = new GListMapImpl<>();
		List<GColumn> refPrimaryColumns = new ArrayList<>();
		List<GJoinColumn> refForeignColumns = new ArrayList<>();
		List<GColumn> refUnikeyColumns = new ArrayList<>();

		GJoinColumn joinColumn = new GJoinColumnImpl();
		GColumn column = new GColumnImpl();
		column.setName("ObjectID");
		column.setType(GColumnType.LONG);
		column.setSize(8);
		column.setPhyName("ObjectIDPhy");
		columns.put("ObjectID", column);
		refPrimaryColumns.add(column);
		refUnikeyColumns.add(column);
		joinColumn.setReferenceColumn(column);
		joinColumn.setSourceColumn(column);
		refForeignColumns.add(joinColumn);

		joinColumn = new GJoinColumnImpl();
		column = new GColumnImpl();
		column.setName("TypeCD");
		column.setType(GColumnType.VARCHAR);
		column.setSize(6);
		column.setPhyName("TypeCDPhy");
		columns.put("TypeCD", column);
		refPrimaryColumns.add(column);
		joinColumn.setReferenceColumn(column);
		joinColumn.setSourceColumn(column);
		refForeignColumns.add(joinColumn);

		column = new GColumnImpl();
		column.setName("DateVAL");
		column.setType(GColumnType.DATE);
		column.setPhyName("DateVALPhy");
		columns.put("DateVAL", column);

		column = new GColumnImpl();
		column.setName("DoubleVAL");
		column.setType(GColumnType.DOUBLE);
		column.setSize(20);
		column.setPhyName("DoubleVALPhy");
		columns.put("DoubleVAL", column);

		column = new GColumnImpl();
		column.setName("Identifying");
		column.setType(GColumnType.CHAR);
		column.setSize(1);
		column.setPhyName("IdentifyingPhy");
		columns.put("Identifying", column);
		refUnikeyColumns.add(column);

		column = new GColumnImpl();
		column.setName("StockQT");
		column.setType(GColumnType.NUMERIC);
		column.setSize(6);
		column.setScale(2);
		column.setPhyName("StockQTPhy");
		columns.put("StockQT", column);

		column = new GColumnImpl();
		column.setName("BinaryVAL");
		column.setType(GColumnType.BINARY);
		column.setSize(3);
		column.setPhyName("BinaryVALPhy");
		columns.put("BinaryVAL", column);

		column = new GColumnImpl();
		column.setName("ExclusiveFG");
		column.setType(GColumnType.VARCHAR);
		column.setSize(10);
		column.setGenerateType("Exclusive");
		column.setExclusiveKey(true);
		column.setPhyName("ExclusiveFGPhy");
		columns.put("ExclusiveFG", column);

		column = new GColumnImpl();
		column.setName("BlobVAL");
		column.setType(GColumnType.BLOB);
		column.setSize(200);
		column.setPhyName("BlobVALPhy");
		columns.put("BlobVAL", column);

		column = new GColumnImpl();
		column.setName("BooleanVAL");
		column.setType(GColumnType.BOOLEAN);
		column.setSize(1);
		column.setPhyName("BooleanVALPhy");
		columns.put("BooleanVAL", column);

		column = new GColumnImpl();
		column.setName("ByteVAL");
		column.setType(GColumnType.BYTE);
		column.setSize(2);
		column.setPhyName("ByteVALPhy");
		columns.put("ByteVAL", column);

		column = new GColumnImpl();
		column.setName("floatVAL");
		column.setType(GColumnType.FLOAT);
		column.setSize(5);
		column.setScale(2);
		column.setPhyName("floatVALPhy");
		columns.put("floatVAL", column);

		column = new GColumnImpl();
		column.setName("IntegerBinaryVAL");
		column.setType(GColumnType.INTEGER);
		column.setSize(8);
		column.setPhyName("IntegerBinaryVALPhy");
		columns.put("IntegerBinaryVAL", column);

		column = new GColumnImpl();
		column.setName("LongVarVAL");
		column.setType(GColumnType.LONGVARCHAR);
		column.setSize(12);
		column.setPhyName("LongVarVALPhy");
		columns.put("LongVarVAL", column);

		column = new GColumnImpl();
		column.setName("ShortVAL");
		column.setType(GColumnType.SHORT);
		column.setSize(4);
		column.setPhyName("ShortVALPhy");
		columns.put("ShortVAL", column);

		column = new GColumnImpl();
		column.setName("resultSetVAL");
		column.setType(GColumnType.RESULTSET);
		column.setSize(100);
		column.setPhyName("resultSetVALPhy");
		columns.put("resultSetVAL", column);

		column = new GColumnImpl();
		column.setName("textVAL");
		column.setType(GColumnType.TEXT);
		column.setSize(50);
		column.setPhyName("textVALPhy");
		columns.put("textVAL", column);

		column = new GColumnImpl();
		column.setName("clobVAL");
		column.setType(GColumnType.CLOB);
		column.setSize(1000);
		column.setPhyName("clobVALPhy");
		columns.put("clobVAL", column);

		column = new GColumnImpl();
		column.setName("TimestampVAL");
		column.setType(GColumnType.TIMESTAMP);
		column.setSize(19);
		column.setPhyName("TimestampVALPhy");
		columns.put("TimestampVAL", column);

		entity.setColumns(columns);

		GDIContainer diContainer = GFrameworkUtils.getDIContainer();
		GDatabaseImpl database = (GDatabaseImpl) diContainer.getComponent("MainDataSource");
		entity.setDatabase(database);
		GPrimaryKey primaryKey = new GPrimaryKeyImpl();
		primaryKey.setReferenceColumns(refPrimaryColumns);
		entity.setPrimaryKey(primaryKey);

		GUniqueKey uniqueKey = new GUniqueKeyImpl();
		uniqueKey.setReferenceColumns(refUnikeyColumns);
		uniqueKey.setName("GEntityFileSerializerTestUniqueKey");
		uniqueKeyMap.put("GEntityFileSerializerTestUniqueKey", uniqueKey);

		GForeignKey foreignKey = new GForeignKeyImpl();
		foreignKey.setJoinColumns(refForeignColumns);
		foreignKey.setReferenceEntity(entityRef);
		foreignKeyMap.put("GEntityFileSerializerTestForeignKey", foreignKey);

		entity.setUniqueKeys(uniqueKeyMap);
		entity.setForeignKeys(foreignKeyMap);

		return entity;
	}
}
