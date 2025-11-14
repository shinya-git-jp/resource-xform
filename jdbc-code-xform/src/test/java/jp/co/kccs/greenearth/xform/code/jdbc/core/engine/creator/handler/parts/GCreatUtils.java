package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts;

import jp.co.kccs.greenearth.framework.jdbc.GRecord;
import jp.co.kccs.greenearth.framework.jdbc.GRecordImpl;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GCompoundApi;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GCompoundApiImpl;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GTerminatorApi;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GWhereApi;
import jp.co.kccs.greenearth.xform.code.jdbc.core.service.*;
import jp.co.kccs.greenearth.xform.jdbc.common.*;

import java.util.*;


public class GCreatUtils {

	public static GRecord GRecordCreat() {

		GRecord record = new GRecordImpl();
		record.setObject("objectID", "testObjectID");
		record.setObject("ID", "testID");
		record.setObject("name", "testName");
		record.setObject("registeredDT", "2024-12-18");
		record.setObject("updatedDT", "2024-12-24 14:47:35.0");
		record.setObject("exclusiveFG", "RTQYUWIUKKUH8899");
		record.setObject("testChar", "C");
		record.setObject("testBoolean", 1);
		record.setObject("testNumeric", 23);
		record.setObject("testShort", 24);
		record.setObject("testInteger", 123);
		record.setObject("testLong", 1222);
		record.setObject("testFloat", 3.5);
		record.setObject("testDouble", 123.5);
		record.setObject("testText", "testText");
		return record;
	}
	public static GXFormEntity gxFormEntityCreat() {
		GXFormEntityBuilder builder = new GXFormEntityBuilderImpl();
		GXFormEntity xFormEntity = builder.name("TestJoinTable")
			.phyName("TestJoinTable")
			.databaseName("MainDataSource")
			.addPrimaryKeyColumn()
			.name("objectID")
			.phyName("objectID")
			.type(GColumnType.VARCHAR)
			.size(36)
			.finish()
			.addPrimaryKeyColumn()
			.name("ID")
			.phyName("ID")
			.type(GColumnType.VARCHAR)
			.size(10)
			.finish()
			.addColumn()
			.name("name")
			.phyName("name")
			.type(GColumnType.VARCHAR)
			.size(20)
			.generateType(GGenerateType.RANDOM_ID)
			.finish()
			.addUniqueKey()
			.name("itemNAKey")
			.addColumn()
			.name("objectID")
			.phyName("objectID")
			.size(36)
			.type(GColumnType.VARCHAR)
			.finish()
			.addColumn()
			.name("registeredDT")
			.phyName("registeredDT")
			.type(GColumnType.DATE)
			.finish()
			.addColumn()
			.name("updatedDT")
			.phyName("updatedDT")
			.type(GColumnType.TIMESTAMP)
			.finish()
			.finish()
			.addForeignKey()
			.name("testJoinForeignKey")
			.refEntity("TestTable")
			.addColumn()
			.srcColumn("ID")
			.refColumn("ID")
			.finish()
			.addColumn()
			.srcColumn("name")
			.refColumn("name")
			.finish()
			.finish()
			.build();
		return xFormEntity;
	}

	public static GXFormCodeResult gxFormCodeResultCreat(String sqlScript) {

		GXFormCodeResult result = new GXFormCodeResultImpl();
		result.setDescription("description");
		result.setType(GCrudType.SELECT);
		result.setSqlScript(sqlScript);

		Map<GCompoundApi, String> apiCodes = new HashMap<>();
		apiCodes.put(new GCompoundApiImpl(GTerminatorApi.FIND_RECORD_SET, GWhereApi.WHERE), "Object[] whereParams = new Object[]{};\n" +
				"GRecordSet result = select(\"TestJoinTable\", \"TestJoinTable\")\n" +
				".fields(colsAll())\n" +
				".groupBy(col(\"TestJoinTable.name\"))\n" +
				".innerJoin(\"TestTable\", \"TestTable\", exp($(\"TestJoinTable.name = TestTable.name\")))\n" +
				".orderBy(asc(\"TestJoinTable.ID\"))\n" +
				".where(exp($(\"$LTRIM(TestJoinTable.updatedDT) = $LTRIM([?])\"), whereParams))\n" +
				".findRecordSet();");

		result.setApiCodes(apiCodes);

		return result;
	}
}
