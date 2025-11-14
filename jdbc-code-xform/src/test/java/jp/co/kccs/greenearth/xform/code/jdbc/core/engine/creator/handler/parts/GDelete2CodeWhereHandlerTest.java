package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts;

import jp.co.kccs.greenearth.framework.jdbc.GRecord;
import jp.co.kccs.greenearth.framework.jdbc.GRecordImpl;
import jp.co.kccs.greenearth.framework.jdbc.entity.GEntityDelete;
import jp.co.kccs.greenearth.framework.jdbc.entity.GEntityDeleteImpl;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GEntity;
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

import java.util.ArrayList;
import java.util.List;

import static jp.co.kccs.greenearth.framework.jdbc.GQueryAssistants.$;
import static jp.co.kccs.greenearth.framework.jdbc.GQueryAssistants.delete;
import static jp.co.kccs.greenearth.framework.jdbc.GQueryAssistants.exp;

/**
 * {@link jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts.GDelete2CodeWhereHandler}のテストケース.<br>
 *
 * @create GEF_NEXT_DATE
 * @author KCSS yangfeng
 * @since GEF_NEXT_VERSION
 */
public class GDelete2CodeWhereHandlerTest{
    /**
     * {@link GDelete2CodeWhereHandler#handle(GEntityDelete, GSqlStatement)} のテスト.<br>
     * <br>
     * エンティティに検索条件が未指定の場合、ハンドル結果を確認する。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleNoWhere() {

        GEntityDelete entityDelete = new GEntityDeleteImpl();
        entityDelete.init(new GEntityImpl("deleteEntity"), "");

        GDelete2CodeWhereHandler handle = new GDelete2CodeWhereHandler();
        Assert.assertEquals("", handle.handle(entityDelete, null).getApiCode());
    }

    /**
     * {@link GDelete2CodeWhereHandler#handle(GEntityDelete, GSqlStatement)} のテスト.<br>
     * <br>
     * エンティティに任意の検索条件を指定した場合、ハンドル結果を確認する。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleWhere() {

        GEntityDelete entityDelete = new GEntityDeleteImpl();

        entityDelete.init(new GEntityImpl("deleteEntity"), "");
        entityDelete.where(exp($("#CompanyCode = [?]"), new Object[]{"companyCode"}));

        GDelete2CodeWhereHandler handle = new GDelete2CodeWhereHandler();
        Assert.assertEquals(".where(exp($(\"#CompanyCode = [?]\"), whereParams))", handle.handle(entityDelete, null).getApiCode());
    }

    /**
     * {@link GDelete2CodeWhereHandler#handle(GEntityDelete, GSqlStatement)} のテスト.<br>
     * <br>
     * エンティティに主キーを検索条件として指定した場合(Params:record – 1行レコード)、ハンドル結果を確認する。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleWherePK_record() {

        GEntityDelete entityDelete = new GEntityDeleteImpl();
        GRecord record = new GRecordImpl();
        record.setObject("testColumn", new Object());

        entityDelete.init(new GEntityImpl("deleteEntity"), "");
        entityDelete.wherePK(GCreatUtils.GRecordCreat());

        GDelete2CodeWhereHandler handle = new GDelete2CodeWhereHandler();
        Assert.assertEquals(".wherePK(whereParams)", handle.handle(entityDelete, null).getApiCode());
    }

    /**
     * {@link GDelete2CodeWhereHandler#handle(GEntityDelete, GSqlStatement)} のテスト.<br>
     * <br>
     * エンティティに主キーを検索条件として指定した場合(Params:recordList – 複数行レコード)、ハンドル結果を確認する。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleWherePK_recordList() {

        GEntityDelete entityDelete = new GEntityDeleteImpl();
        GRecord record = new GRecordImpl();
        record.setObject("testColumn", new Object());
        List<GRecord> recordList =  new ArrayList<>();
        recordList.add(record);

        entityDelete.init(new GEntityImpl("deleteEntity"), "");
        entityDelete.wherePK(recordList);

        GDelete2CodeWhereHandler handle = new GDelete2CodeWhereHandler();
        Assert.assertEquals(".wherePK(whereParamsList)", handle.handle(entityDelete, null).getApiCode());
    }

    /**
     * {@link GDelete2CodeWhereHandler#handle(GEntityDelete, GSqlStatement)} のテスト.<br>
     * <br>
     * エンティティにユニークキーを検索条件として指定した場合(Params:record – 1行レコード)、ハンドル結果を確認する。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleWhereUK_record() throws JSQLParserException {

        GRecord record = new GRecordImpl();
        record.setObject("objectID", new Object());

		GEntityDelete entityDelete = delete("TestJoinTable");
        String sql = "delete from TestJoinTable where objectID = ?";
        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));
		statement.getMetadata().getEntities().put("TestJoinTable", entityDelete.getEntity());
		
        entityDelete.whereUK("itemNAKey", record);

        GDelete2CodeWhereHandler handle = new GDelete2CodeWhereHandler();
        Assert.assertEquals(".whereUK(\"itemNAKey\", whereParams)", handle.handle(entityDelete, statement).getApiCode());
    }
	
    @Test
    public void testHandleWhereUK_multipleUK_record() throws JSQLParserException {

        GRecord record = new GRecordImpl();
        record.setObject("objectID", new Object());

		GEntityDelete entityDelete = delete("TestTable");
        String sql = "delete from TestTable where objectID = ?";
        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));
		statement.getMetadata().getEntities().put("TestTable", entityDelete.getEntity());
		
        entityDelete.whereUK("itemNAKey", record);

        GDelete2CodeWhereHandler handle = new GDelete2CodeWhereHandler();
        Assert.assertEquals(".whereUK(\"itemNAKey\", whereParams)" + System.lineSeparator() + "//.whereUK(\"itemNAKey2\", whereParams)", handle.handle(entityDelete, statement).getApiCode());
    }

    /**
     * {@link GDelete2CodeWhereHandler#handle(GEntityDelete, GSqlStatement)} のテスト.<br>
     * <br>
     * エンティティにユニークキーを検索条件として指定した場合(Params:recordList – 複数行レコード)、ハンドル結果を確認する。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleWhereUK_recordList() throws JSQLParserException {

        GRecord record = new GRecordImpl();
        record.setObject("testColumn", new Object());
        List<GRecord> recordList =  new ArrayList<>();
        recordList.add(record);
		

		GEntityDelete entityDelete = delete("TestJoinTable");
        String sql = "delete from TestJoinTable where objectID = ?";
        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));
		statement.getMetadata().getEntities().put("TestJoinTable", entityDelete.getEntity());
		
        entityDelete.whereUK("itemNAKey",recordList);

        GDelete2CodeWhereHandler handle = new GDelete2CodeWhereHandler();
        Assert.assertEquals(".whereUK(\"itemNAKey\", whereParamsList)", handle.handle(entityDelete, statement).getApiCode());
    }
	
    @Test
    public void testHandleWhereUK_multipleUK_recordList() throws JSQLParserException {

        GRecord record = new GRecordImpl();
        record.setObject("testColumn", new Object());
        List<GRecord> recordList =  new ArrayList<>();
        recordList.add(record);

		GEntityDelete entityDelete = delete("TestTable");
        String sql = "delete from TestTable where objectID = ?";
        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));
		statement.getMetadata().getEntities().put("TestTable", entityDelete.getEntity());
		
        entityDelete.whereUK("itemNAKey",recordList);

        GDelete2CodeWhereHandler handle = new GDelete2CodeWhereHandler();
        Assert.assertEquals(".whereUK(\"itemNAKey\", whereParamsList)" + System.lineSeparator() + "//.whereUK(\"itemNAKey2\", whereParamsList)", handle.handle(entityDelete, statement).getApiCode());
    }

}