package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts;

import jp.co.kccs.greenearth.framework.jdbc.GRecord;
import jp.co.kccs.greenearth.framework.jdbc.entity.GEntityDelete;
import jp.co.kccs.greenearth.framework.jdbc.entity.GEntityDeleteImpl;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.*;
import jp.co.kccs.greenearth.xform.code.jdbc.core.GApiType;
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

import static jp.co.kccs.greenearth.framework.jdbc.GQueryAssistants.*;

/**
 * {@link jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts.GDelete2CodeWhereParamsHandler}のテストケース.<br>
 *
 * @create GEF_NEXT_DATE
 * @author KCSS yangfeng
 * @since GEF_NEXT_VERSION
 */
public class GDelete2CodeWhereParamsHandlerTest {
    /**
     * {@link GDelete2CodeWhereParamsHandler#handle(GEntityDelete, GSqlStatement)} のテスト.<br>
     * <br>
     * エンティティに検索条件が未指定の場合、ハンドル結果を確認する。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleNoWhere() throws JSQLParserException {

        GEntityDelete entityDelete = new GEntityDeleteImpl();
        entityDelete.init(new GEntityImpl("deleteEntity"), "");

        String sql = "delete from table where col1 = col2";
        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));
        statement.setApiType(new GCompoundApiImpl(GTerminatorApi.EXECUTE, GWhereApi.WHERE));

        GDelete2CodeWhereParamsHandler handle = new GDelete2CodeWhereParamsHandler();
        Assert.assertEquals("", handle.handle(entityDelete, statement).getApiCode());
    }

    /**
     * {@link GDelete2CodeWhereParamsHandler#handle(GEntityDelete, GSqlStatement)} のテスト.<br>
     * <br>
     * エンティティに任意の検索条件を指定して、GApiTypeを「EXECUTE」設定した場合、ハンドル結果を確認する。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleWhere_execute() throws JSQLParserException {

        GEntityDelete entityDelete = delete("TestTable");
        entityDelete.where(exp($("#ID = [?]"), new Object[]{"ID"}));

        String sql = "delete from table where col1 = col2";
        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));
        statement.setApiType(new GCompoundApiImpl(GTerminatorApi.EXECUTE, GWhereApi.WHERE));

        GDelete2CodeWhereParamsHandler handle = new GDelete2CodeWhereParamsHandler();
        Assert.assertEquals("Object[] whereParams = new Object[]{};" + System.lineSeparator(), handle.handle(entityDelete, statement).getApiCode());
    }

    /**
     * {@link GDelete2CodeWhereParamsHandler#handle(GEntityDelete, GSqlStatement)} のテスト.<br>
     * <br>
     * エンティティに任意の検索条件を指定して、GApiTypeを「EXECUTE_LIST」設定した場合、ハンドル結果を確認する。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleWhere_executeList() throws JSQLParserException {

        GEntityDelete entityDelete = delete("TestTable");

        entityDelete.init(new GEntityImpl("deleteEntity"), "");
        entityDelete.where(exp($("#TypeCD = [?]"), new Object[]{"TypeCD"}));

        String sql = "delete from table where col1 = col2";
        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));
        statement.setApiType(new GCompoundApiImpl(GTerminatorApi.EXECUTE_LIST, GWhereApi.WHERE));

        GDelete2CodeWhereParamsHandler handle = new GDelete2CodeWhereParamsHandler();
        Assert.assertEquals("Object[] whereParam = new Object[]{};" + System.lineSeparator() +
                "List<Object[]> whereParams = new ArrayList<>();" + System.lineSeparator() +
                "whereParams.add(whereParam);" + System.lineSeparator(), handle.handle(entityDelete, statement).getApiCode());
    }

    /**
     * {@link GDelete2CodeWhereParamsHandler#handle(GEntityDelete, GSqlStatement)} のテスト.<br>
     * <br>
     * エンティティに主キーを検索条件として指定した場合(Params:record – 1行レコード)、ハンドル結果を確認する。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleWherePK_record() throws JSQLParserException {

        GEntityDelete entityDelete = delete("TestTable");
        entityDelete.wherePK(GCreatUtils.GRecordCreat());

        String sql = "delete from table where col1 = col2";
        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));
        statement.setApiType(new GCompoundApiImpl(GTerminatorApi.EXECUTE, GWhereApi.WHERE));

        GDelete2CodeWhereParamsHandler handle = new GDelete2CodeWhereParamsHandler();
        Assert.assertEquals("GRecord whereParams = createRecord();" + System.lineSeparator() +
                "whereParams.setObject(\"objectID\",);" + System.lineSeparator() +
                "whereParams.setObject(\"ID\",);" + System.lineSeparator(), handle.handle(entityDelete, statement).getApiCode());
    }

    /**
     * {@link GDelete2CodeWhereParamsHandler#handle(GEntityDelete, GSqlStatement)} のテスト.<br>
     * <br>
     * エンティティに主キーを検索条件として指定した場合(Params:recordList – 複数行レコード)、ハンドル結果を確認する。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleGPKWhereList() throws JSQLParserException {

        GEntityDelete entityDelete = delete("TestTable");
        List<GRecord> recordList =  new ArrayList<>();
        recordList.add(GCreatUtils.GRecordCreat());

        entityDelete.wherePK(recordList);

        String sql = "delete from table where col1 = col2";
        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));
        statement.setApiType(new GCompoundApiImpl(GTerminatorApi.EXECUTE, GWhereApi.WHERE));

        GDelete2CodeWhereParamsHandler handle = new GDelete2CodeWhereParamsHandler();
        Assert.assertEquals("GRecord whereParams = createRecord();" + System.lineSeparator() +
                "whereParams.setObject(\"objectID\",);" + System.lineSeparator() +
                "whereParams.setObject(\"ID\",);" + System.lineSeparator() +
                "List<GRecord> whereParamsList = new ArrayList<>();" + System.lineSeparator() +
                "whereParamsList.add(whereParams);" + System.lineSeparator(), handle.handle(entityDelete, statement).getApiCode());
    }

    /**
     * {@link GDelete2CodeWhereParamsHandler#handle(GEntityDelete, GSqlStatement)} のテスト.<br>
     * <br>
     * エンティティにユニークキーを検索条件として指定した場合(Params:record – 1行レコード)、ハンドル結果を確認する。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleWhereUK_record() throws JSQLParserException {

        GEntityDelete entityDelete = delete("TestTable");
        entityDelete.whereUK("itemNAKey",GCreatUtils.GRecordCreat());

        String sql = "delete from table where col1 = col2";
        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));
        statement.setApiType(new GCompoundApiImpl(GTerminatorApi.EXECUTE, GWhereApi.WHERE));

        GDelete2CodeWhereParamsHandler handle = new GDelete2CodeWhereParamsHandler();
        Assert.assertEquals("GRecord whereParams = createRecord();" + System.lineSeparator() +
                "whereParams.setObject(\"objectID\",);" + System.lineSeparator() +
				"//ユーニックキー「itemNAKey2」用のカラム" + System.lineSeparator() +
				"/*whereParams.setObject(\"objectID\",);" + System.lineSeparator() +
				"whereParams.setObject(\"name\",);" + System.lineSeparator() +
				"*/" + System.lineSeparator(), handle.handle(entityDelete, statement).getApiCode());;
    }

    /**
     * {@link GDelete2CodeWhereParamsHandler#handle(GEntityDelete, GSqlStatement)} のテスト.<br>
     * <br>
     * エンティティにユニークキーを検索条件として指定した場合(Params:recordList – 複数行レコード)、ハンドル結果を確認する。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testHandleWhereUK_recordList() throws JSQLParserException {

        GEntityDelete entityDelete = delete("TestTable");

        List<GRecord> recordList =  new ArrayList<>();
        recordList.add(GCreatUtils.GRecordCreat());

        entityDelete.whereUK("itemNAKey",recordList);

        String sql = "delete from table where col1 = col2";
        GSqlStatement statement = new GJSqlParserStatement(CCJSqlParserUtil.parse(sql));
        statement.setApiType(new GCompoundApiImpl(GTerminatorApi.EXECUTE, GWhereApi.WHERE));

        GDelete2CodeWhereParamsHandler handle = new GDelete2CodeWhereParamsHandler();
        Assert.assertEquals("GRecord whereParams = createRecord();" + System.lineSeparator() +
                "whereParams.setObject(\"objectID\",);" + System.lineSeparator() +
				"//ユーニックキー「itemNAKey2」用のカラム" + System.lineSeparator() +
				"/*whereParams.setObject(\"objectID\",);" + System.lineSeparator() +
				"whereParams.setObject(\"name\",);" + System.lineSeparator() +
				"*/" + System.lineSeparator() +
                "List<GRecord> whereParamsList = new ArrayList<>();" + System.lineSeparator() +
                "whereParamsList.add(whereParams);" + System.lineSeparator(), handle.handle(entityDelete, statement).getApiCode());
    }
}