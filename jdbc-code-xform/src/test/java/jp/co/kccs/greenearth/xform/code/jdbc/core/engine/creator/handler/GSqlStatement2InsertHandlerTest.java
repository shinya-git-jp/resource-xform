package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler;


import jp.co.kccs.greenearth.commons.GFrameworkUtils;
import jp.co.kccs.greenearth.framework.jdbc.GRecord;
import jp.co.kccs.greenearth.framework.jdbc.entity.GEntityInsert;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GEntity;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GEntityFactory;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GApiType;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GCompoundApiImpl;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GTerminatorApi;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GWhereApi;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GJSqlParserStatement;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GSqlStatement;
import jp.co.kccs.greenearth.xform.code.jdbc.core.metadata.GXFormScriptMetadata;
import jp.co.kccs.greenearth.xform.code.jdbc.core.metadata.GXFormScriptMetadataImpl;
import net.sf.jsqlparser.JSQLParserException;
import net.sf.jsqlparser.parser.CCJSqlParserUtil;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static jp.co.kccs.greenearth.framework.jdbc.GQueryAssistants.insert;

/**
 * {@link jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.GSqlStatement2InsertHandler}のテストケース.<br>
 *
 * @create GEF_NEXT_DATE
 * @author KCSS yangfeng
 * @since GEF_NEXT_VERSION
 */
public class GSqlStatement2InsertHandlerTest {

    @Before
    public void setup() {
        GEntityFactory entityFactory = GFrameworkUtils.getComponent(GEntityFactory.class.getName());
        entityFactory.clearCache();
    }

    /**
     * {@link GSqlStatement2InsertHandler#canHandle(GSqlStatement)} のテスト.<br>
     * <br>
     * INSERTのsql文で、canHandleの結果Trueが返却されること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testCanHandle()  throws JSQLParserException {

        String sql = "INSERT INTO geframe.TestInsertTable(objectID,ID,name,testText) VALUES(?, ?, ?, ?)";
        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));
        statement.setApiType(new GCompoundApiImpl(GTerminatorApi.EXECUTE_BATCH, GWhereApi.WHERE));

        GSqlStatement2InsertHandler gInsert2CodeHandler = GFrameworkUtils.getComponent(GSqlStatement2InsertHandler.class.getName());

        Assert.assertEquals(true, gInsert2CodeHandler.canHandle(statement));

    }

    /**
     * {@link GSqlStatement2InsertHandler#canHandle(GSqlStatement)} のテスト.<br>
     * <br>
     * INSERTのsql文で、ApiTypeが「EXECUTE_BATCH」で指定した場合、返却されるGEntityInsertに
     * targetRecordListを確認すること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandle()  throws JSQLParserException {

        GEntityInsert entityInsert = insert("TestInsertTable");

        String sql = "INSERT INTO geframe.TestInsertTable(objectID,ID,name,testText) VALUES(?, ?, ?, ?)";
        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));
        statement.setApiType(new GCompoundApiImpl(GTerminatorApi.EXECUTE_BATCH, GWhereApi.WHERE));

        GXFormScriptMetadata jdbcMetadata = new GXFormScriptMetadataImpl();
        Map<String, GEntity> entitys = new HashMap<>();
        entitys.put("TestInsertTable", entityInsert.getEntity());
        jdbcMetadata.setEntities(entitys);
        statement.setMetadata(jdbcMetadata);

        GSqlStatement2InsertHandler gInsert2CodeHandler = GFrameworkUtils.getComponent(GSqlStatement2InsertHandler.class.getName());
        GEntityInsert entityInsertReturn = gInsert2CodeHandler.handle(statement);

        List<GRecord> records = entityInsertReturn.getTargetRecordList();
        Assert.assertEquals(1, records.size());
        Assert.assertEquals(4, records.get(0).getVariants().size());
        Assert.assertTrue(records.get(0).getVariants().containsKey("objectID"));
        Assert.assertTrue(records.get(0).getVariants().containsKey("ID"));
        Assert.assertTrue(records.get(0).getVariants().containsKey("name"));
        Assert.assertTrue(records.get(0).getVariants().containsKey("testText"));

    }


}