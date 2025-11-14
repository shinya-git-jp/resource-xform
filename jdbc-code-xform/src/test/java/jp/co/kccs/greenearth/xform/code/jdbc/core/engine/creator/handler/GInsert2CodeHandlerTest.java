package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler;

import jp.co.kccs.greenearth.commons.GFrameworkUtils;
import jp.co.kccs.greenearth.framework.jdbc.GQuery;
import jp.co.kccs.greenearth.framework.jdbc.GRecord;
import jp.co.kccs.greenearth.framework.jdbc.GRecordImpl;
import jp.co.kccs.greenearth.framework.jdbc.entity.GEntityInsert;
import jp.co.kccs.greenearth.framework.jdbc.entity.GEntityInsertImpl;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GEntityImpl;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GCompoundApiImpl;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GTerminatorApi;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GWhereApi;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GJSqlParserStatement;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.GSqlStatement;
import net.sf.jsqlparser.JSQLParserException;
import net.sf.jsqlparser.parser.CCJSqlParserUtil;
import org.junit.Assert;
import org.junit.Test;

/**
 * {@link jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.GInsert2CodeHandler}のテストケース.<br>
 *
 * @create GEF_NEXT_DATE
 * @author KCSS yangfeng
 * @since GEF_NEXT_VERSION
 */
public class GInsert2CodeHandlerTest {
    /**
     * {@link GInsert2CodeHandler#canHandle(GQuery, GSqlStatement)} のテスト.<br>
     * <br>
     * エンティティ―を利用するcanHandleの結果Trueが返却されること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testCanHandle()  throws JSQLParserException {

        GEntityInsert entityInsert = new GEntityInsertImpl();
        entityInsert.init(new GEntityImpl("insertEntity"), "");

        String sql = "insert into table (objectID, VERSION) values ('0048CCCFDED341328E6599BBCD6697AD',2)";
        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));

        statement.setApiType(new GCompoundApiImpl(GTerminatorApi.FIND_LIST, GWhereApi.WHERE));
        GInsert2CodeHandler gInsert2CodeHandler = GFrameworkUtils.getComponent(GInsert2CodeHandler.class.getName());

        Assert.assertEquals(true, gInsert2CodeHandler.canHandle(entityInsert, statement));

    }

    /**
     * {@link GInsert2CodeHandler#canHandle(GQuery, GSqlStatement)} のテスト.<br>
     * <br>
     * エンティティ―を利用するinsertのハンドルが返却されること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandle()  throws JSQLParserException {

        GEntityInsert entityInsert = new GEntityInsertImpl();
        entityInsert.init(new GEntityImpl("insertEntity"), "");

        GRecord record = new GRecordImpl();
        record.setObject("CompanyCode", "15");
        record.setObject("ItemCD", "101");
        entityInsert.values(record);

        String sql ="INSERT INTO geframe.TestInsertTable(objectID,ID,name,testText) VALUES(?, ?, ?, ?)";
        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));

        statement.setApiType(new GCompoundApiImpl(GTerminatorApi.FIND_LIST, GWhereApi.WHERE));

        GInsert2CodeHandler gInsert2CodeHandler = GFrameworkUtils.getComponent(GInsert2CodeHandler.class.getName());

        Assert.assertEquals("GRecord record = createRecord();" + System.lineSeparator() +
                "record.setObject(\"CompanyCode\",);" + System.lineSeparator() +
                "record.setObject(\"ItemCD\",);" + System.lineSeparator() +
                "" + System.lineSeparator() +
                "int count = insert(\"insertEntity\")" + System.lineSeparator() +
                ".values(record)" + System.lineSeparator() +
                ".execute();", gInsert2CodeHandler.handle(entityInsert, statement).getApiCode());

    }

}