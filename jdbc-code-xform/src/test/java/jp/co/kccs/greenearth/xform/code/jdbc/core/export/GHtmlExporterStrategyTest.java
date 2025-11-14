package jp.co.kccs.greenearth.xform.code.jdbc.core.export;


import jp.co.kccs.greenearth.xform.code.jdbc.core.*;
import jp.co.kccs.greenearth.xform.code.jdbc.core.engine.creator.handler.parts.GCreatUtils;
import jp.co.kccs.greenearth.xform.code.jdbc.core.service.*;
import jp.co.kccs.greenearth.xform.jdbc.common.GCrudType;
import org.junit.Assert;
import org.junit.Test;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;


/**
 * {@link package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.GHtmlExporterStrategy}のテストケース.<br>
 *
 * @create GEF_NEXT_DATE
 * @author KCSS yangfeng
 * @since GEF_NEXT_VERSION
 */
public class GHtmlExporterStrategyTest {
    /**
     * {@link GHtmlExporterStrategy#canExport(GExporterForm<List<GXFormCodeResult>>)}のテスト.<br>
     * <br>
     * Exportできるかどうかの判断結果（true）を確認する。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testCanExport_true() {

        String sqlScript = "SELECT TestJoinTable.name FROM geframe.TestJoinTable TestJoinTable " +
                "INNER JOIN geframe.TestTable TestTable ON TestJoinTable.name=TestTable.name " +
                "WHERE TestJoinTable.updatedDT = ? GROUP BY TestJoinTable.name ORDER BY TestJoinTable.ID";

        GXFormCodeResult gxFormCodeResult = GCreatUtils.gxFormCodeResultCreat(sqlScript);

        List<GXFormCodeResult> gxFormCodeResults = new ArrayList<>();
        gxFormCodeResults.add(gxFormCodeResult);

        GExporterForm<List<GXFormCodeResult>> listGExporterForm = new GExporterFormImpl();
        listGExporterForm.setData(gxFormCodeResults);
        listGExporterForm.setMediaType("html");

        GHtmlExporterStrategy gHtmlExporterStrategy = new GHtmlExporterStrategy();

        Assert.assertTrue(gHtmlExporterStrategy.canExport(listGExporterForm));

    }

    /**
     * {@link GHtmlExporterStrategy#canExport(GExporterForm<List<GXFormCodeResult>>)}のテスト.<br>
     * <br>
     * Exportできるかどうかの判断結果（false）を確認する。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testCanExport_false() {

        String sqlScript = "SELECT TestJoinTable.name FROM geframe.TestJoinTable TestJoinTable " +
                "INNER JOIN geframe.TestTable TestTable ON TestJoinTable.name=TestTable.name " +
                "WHERE TestJoinTable.updatedDT = ? GROUP BY TestJoinTable.name ORDER BY TestJoinTable.ID";

        GXFormCodeResult gxFormCodeResult = GCreatUtils.gxFormCodeResultCreat(sqlScript);

        List<GXFormCodeResult> gxFormCodeResults = new ArrayList<>();
        gxFormCodeResults.add(gxFormCodeResult);

        GExporterForm<List<GXFormCodeResult>> listGExporterForm = new GExporterFormImpl();
        listGExporterForm.setData(gxFormCodeResults);
        listGExporterForm.setMediaType("pdf");

        GHtmlExporterStrategy gHtmlExporterStrategy = new GHtmlExporterStrategy();

        Assert.assertFalse(gHtmlExporterStrategy.canExport(listGExporterForm));

    }

    /**
     * {@link GHtmlExporterStrategy#export(GExporterForm<List<GXFormCodeResult>>)}のテスト.<br>
     * <br>
     * export結果を確認する。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testExport() {

        String sqlScript = "SELECT TestJoinTable.name FROM geframe.TestJoinTable TestJoinTable " +
                "INNER JOIN geframe.TestTable TestTable ON TestJoinTable.name=TestTable.name " +
                "WHERE TestJoinTable.updatedDT = ? GROUP BY TestJoinTable.name ORDER BY TestJoinTable.ID";

        GXFormCodeResult gxFormCodeResult = GCreatUtils.gxFormCodeResultCreat(sqlScript);

        List<GXFormCodeResult> gxFormCodeResults = new ArrayList<>();
        gxFormCodeResults.add(gxFormCodeResult);

        GExporterForm<List<GXFormCodeResult>> listGExporterForm = new GExporterFormImpl();
        listGExporterForm.setData(gxFormCodeResults);
        listGExporterForm.setMediaType("html");

        GHtmlExporterStrategy gHtmlExporterStrategy = new GHtmlExporterStrategy();

        GExporterResult<List<GXFormCodeResult>, byte[]>  gExporterResult = gHtmlExporterStrategy.export(listGExporterForm);
        List<GXFormCodeResult> data= gExporterResult.getData();

        Assert.assertEquals("html", gExporterResult.getMediaType());
        Assert.assertEquals(1, data.size());

        Assert.assertEquals(sqlScript, data.get(0).getSqlScript());
        Assert.assertEquals("description", data.get(0).getDescription());

        Assert.assertEquals(1, data.get(0).getApiCodes().size());

        Assert.assertEquals("Object[] whereParams = new Object[]{};\n" +
                "GRecordSet result = select(\"TestJoinTable\", \"TestJoinTable\")\n" +
                ".fields(colsAll())\n" +
                ".groupBy(col(\"TestJoinTable.name\"))\n" +
                ".innerJoin(\"TestTable\", \"TestTable\", exp($(\"TestJoinTable.name = TestTable.name\")))\n" +
                ".orderBy(asc(\"TestJoinTable.ID\"))\n" +
                ".where(exp($(\"$LTRIM(TestJoinTable.updatedDT) = $LTRIM([?])\"), whereParams))\n" +
                ".findRecordSet();", data.get(0).getApiCodes().get(new GCompoundApiImpl(GTerminatorApi.FIND_RECORD_SET, GWhereApi.WHERE)));

        Assert.assertEquals(GCrudType.SELECT, data.get(0).getType());

        Assert.assertEquals("<!DOCTYPE html>\n" +
                "<html lang=\"en\">\n" +
                "<head>\n" +
                "    <meta charset=\"UTF-8\">\n" +
                "    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\n" +
                "\t<link href=\"https://fonts.googleapis.com/css2?family=Poppins:wght@400;600;700&display=swap\" rel=\"stylesheet\">\n" +
                "\n" +
                "    <title>XForm Code Report</title>\n" +
                "    <style>\n" +
                "        body {\n" +
                "            font-family: 'Poppins', sans-serif;\n" +
                "            background-color: #f0f0f0;\n" +
                "            margin: 0;\n" +
                "            padding: 20px;\n" +
                "            display: flex;\n" +
                "            flex-direction: column;\n" +
                "            align-items: center;\n" +
                "            position: relative;\n" +
                "        }\n" +
                "        #header {\n" +
                "            position: fixed;\n" +
                "            top: 0;\n" +
                "            left: 0;\n" +
                "            width: 100%;\n" +
                "            background-color: #fff;\n" +
                "            box-shadow: 0 2px 5px rgba(0, 0, 0, 0.1);\n" +
                "            z-index: 1000;\n" +
                "            padding: 5px 0;\n" +
                "            display: flex;\n" +
                "            flex-direction: column;\n" +
                "            align-items: center;\n" +
                "        }\n" +
                "        h1 {\n" +
                "\t\t\tfont-size: 2.5rem; \n" +
                "            text-align: center;\n" +
                "            font-size: 22px;\n" +
                "            font-weight: 700; \n" +
                "            color: #2c3e50;\n" +
                "            margin-bottom: 20px;\n" +
                "            letter-spacing: 1px;\n" +
                "            text-transform: uppercase;\n" +
                "        }\n" +
                "\n" +
                "        #searchContainer {\n" +
                "            width: 100%;\n" +
                "            max-width: 600px;\n" +
                "            display: flex;\n" +
                "            gap: 15px;\n" +
                "            margin-bottom: 20px;\n" +
                "        }\n" +
                "        #searchByDescription, #searchByType, #paginationNumber {\n" +
                "            padding: 10px 15px;\n" +
                "            border: 1px solid #bdc3c7;\n" +
                "            border-radius: 5px;\n" +
                "            font-size: 1rem;\n" +
                "        }\n" +
                "\t\tselect[id^=\"filterByApi-\"] {\n" +
                "            padding: 10px 5px;\n" +
                "            border: 1px solid #bdc3c7;\n" +
                "            border-radius: 5px;\n" +
                "            font-size: 1rem;\n" +
                "\t\t}\n" +
                "\n" +
                "        #searchByDescription {\n" +
                "            flex: 2;\n" +
                "        }\n" +
                "\n" +
                "        #searchByType {\n" +
                "            flex: 1;\n" +
                "        }\n" +
                "\n" +
                "\t\t#container {\n" +
                "\t\t\tmargin-top:150px;\n" +
                "            max-width: 1200px;\n" +
                "            width: 100%;\n" +
                "\t\t}\n" +
                "        #jsonDisplay {\n" +
                "            max-width: 1200px;\n" +
                "            width: 100%;\n" +
                "        }\n" +
                "\n" +
                "        .json-container {\n" +
                "            background-color: #ffffff;\n" +
                "            border-radius: 8px;\n" +
                "            box-shadow: 0 1px 5px rgba(0, 0, 0, 0.1);\n" +
                "            margin: 15px 0;\n" +
                "            padding: 15px;\n" +
                "            transition: all 0.2s ease-in-out;\n" +
                "\t\t\tcursor:pointer;\n" +
                "        }\n" +
                "\n" +
                "        .json-container:hover {\n" +
                "            box-shadow: 0 3px 10px rgba(0, 0, 0, 0.15);\n" +
                "        }\n" +
                "\t\t\n" +
                "\t\t.json-header {\n" +
                "\t\t\tdisplay: flex;\n" +
                "\t\t\tjustify-content: space-between;\n" +
                "\t\t\talign-items: center;\n" +
                "\t\t}\n" +
                "\n" +
                "        .json-item {\n" +
                "            display: flex;\n" +
                "            padding: 10px 0;\n" +
                "            border-bottom: 1px solid #ecf0f1;\n" +
                "        }\n" +
                "\n" +
                "        .json-item:last-child {\n" +
                "            border-bottom: none;\n" +
                "        }\n" +
                "\n" +
                "        .json-label {\n" +
                "            font-weight: 500;\n" +
                "            color: #7f8c8d;\n" +
                "            flex-basis: 15%;\n" +
                "        }\n" +
                "\t\t\n" +
                "        .json-value {\n" +
                "            font-size: 1rem;\n" +
                "            color: #2c3e50;\n" +
                "\t\t\tflex-basis: 80%;\n" +
                "            justify-content: space-between;\n" +
                "            align-items: center;\n" +
                "\t\t\toverflow-wrap: break-word;\n" +
                "\t\t\toverflow-y: auto;\n" +
                "\t\t\tmin-height: 50px;\n" +
                "\t\t\twhite-space: pre-line;\n" +
                "\t\t\tbox-sizing: border-box; \n" +
                "\t\t\tresize: vertical;\n" +
                "        }\n" +
                "\t\t.api-code-container {\n" +
                "            font-size: 1rem;\n" +
                "            color: #2c3e50;\n" +
                "\t\t\tflex-basis: 85%;\n" +
                "            justify-content: space-between;\n" +
                "            align-items: center;\n" +
                "\t\t\toverflow-wrap: break-word;\n" +
                "\t\t\toverflow-y: auto;\n" +
                "\t\t\tmin-height: 50px;\n" +
                "\t\t}\n" +
                "\t\t.json-copy-button {\n" +
                "            flex-basis: 5%;\n" +
                "\t\t\t\n" +
                "\t\t}\n" +
                "\n" +
                "        .copy-btn {\n" +
                "            cursor: pointer;\n" +
                "            background-color: #DF0522;\n" +
                "            color: white;\n" +
                "            border: none;\n" +
                "            border-radius: 50px;\n" +
                "            padding: 5px 15px;\n" +
                "            font-size: 0.9rem;\n" +
                "            display: flex;\n" +
                "            align-items: center;\n" +
                "            transition: background-color 0.2s ease;\n" +
                "            margin-left: 10px;\n" +
                "        }\n" +
                "\n" +
                "        .copy-btn:hover {\n" +
                "            background-color: #c4041e;\n" +
                "        }\n" +
                "\n" +
                "        .copy-btn svg {\n" +
                "            margin-right: 6px;\n" +
                "            fill: white;\n" +
                "        }\n" +
                "\t\t.details-btn {\n" +
                "\t\t\tcursor: pointer;\n" +
                "\t\t\tbackground-color: #DF0522;\n" +
                "\t\t\tcolor: white;\n" +
                "\t\t\tborder: none;\n" +
                "\t\t\tborder-radius: 50px;\n" +
                "\t\t\tpadding: 5px 15px;\n" +
                "\t\t\tfont-size: 0.9rem;\n" +
                "\t\t\tdisplay: flex;\n" +
                "\t\t\talign-items: center;\n" +
                "\t\t\ttransition: background-color 0.2s ease;\n" +
                "\t\t}\n" +
                "\t\t.details-btn:hover {\n" +
                "\t\t\tbackground-color: #c4041e;\n" +
                "\t\t}\n" +
                "\n" +
                "\t\t.details-btn svg {\n" +
                "\t\t\tfill: white;\n" +
                "\t\t}\n" +
                "        .toggle-btn {\n" +
                "            cursor: pointer;\n" +
                "            color: #3498db;\n" +
                "            display: inline-block;\n" +
                "            font-size: 1.2rem; \n" +
                "            font-weight: 500;\n" +
                "            margin-bottom: 10px;\n" +
                "            padding: 5px; \n" +
                "            border-radius: 5px;\n" +
                "            transition: background-color 0.2s;\n" +
                "        }\n" +
                "\n" +
                "        .toggle-btn:hover {\n" +
                "            background-color: #e1e1e1; \n" +
                "        }\n" +
                "\n" +
                "        .json-details {\n" +
                "            margin-top: 10px;\n" +
                "        }\n" +
                "\n" +
                "        .hidden {\n" +
                "            display: none;\n" +
                "        }\n" +
                "\n" +
                "\n" +
                "        #pagination {\n" +
                "            margin-top: 20px;\n" +
                "            display: flex;\n" +
                "            justify-content: center;\n" +
                "            gap: 10px;\n" +
                "        }\n" +
                "\n" +
                "        .pagination-btn {\n" +
                "            padding: 8px 12px;\n" +
                "            background-color: #DF0522;\n" +
                "            color: white;\n" +
                "            border: none;\n" +
                "            border-radius: 5px;\n" +
                "            cursor: pointer;\n" +
                "            transition: background-color 0.2s ease;\n" +
                "        }\n" +
                "\n" +
                "        .pagination-btn:hover {\n" +
                "            background-color: #c4041e;\n" +
                "        }\n" +
                "\n" +
                "        .pagination-btn.disabled {\n" +
                "            background-color: #bdc3c7;\n" +
                "            cursor: default;\n" +
                "        }\n" +
                "\n" +
                "        #page-info {\n" +
                "            margin-bottom: 10px;\n" +
                "            font-size: 1rem;\n" +
                "            color: #7f8c8d;\n" +
                "        }\n" +
                "        #notification {\n" +
                "            position: fixed;\n" +
                "            bottom: 20px;\n" +
                "            left: 50%;\n" +
                "            transform: translateX(-50%);\n" +
                "            background-color: #3498db;\n" +
                "            color: white;\n" +
                "            padding: 12px 24px;\n" +
                "            border-radius: 50px;\n" +
                "            font-size: 1rem;\n" +
                "            opacity: 0;\n" +
                "            pointer-events: none;\n" +
                "            transition: opacity 0.5s ease-in-out;\n" +
                "\t\t\tz-index: 9999;\n" +
                "        }\n" +
                "\n" +
                "        #notification.show {\n" +
                "            opacity: 1;\n" +
                "            pointer-events: auto;\n" +
                "        }\n" +
                "\t\t#resultSize {\n" +
                "\t\t\tfont-weight: 600;\n" +
                "\t\t\tpadding-bottom: 5px;\t\n" +
                "\t\t}\n" +
                "\t\t.apiCode {\n" +
                "\t\t\tpadding-top: 15px;\n" +
                "\t\t\tpadding-bottom: 5px;\n" +
                "\t\t}\n" +
                "\t\t.subtitleLabel {\n" +
                "\t\t\tfont-size:8pt;\n" +
                "\t\t\tcolor: #888888;\n" +
                "\t\t\tfont-weight: 800;\n" +
                "\t\t}\n" +
                "\t\t.checkbox-wrapper-4 * {\n" +
                "\t\t\tbox-sizing: border-box;\n" +
                "\t\t}\n" +
                "\t\t.checkbox-wrapper-4 .cbx {\n" +
                "\t\t\t-webkit-user-select: none;\n" +
                "\t\t\tuser-select: none;\n" +
                "\t\t\tcursor: pointer;\n" +
                "\t\t\tpadding: 6px 8px;\n" +
                "\t\t\tborder-radius: 6px;\n" +
                "\t\t\toverflow: hidden;\n" +
                "\t\t\ttransition: all 0.2s ease;\n" +
                "\t\t\tdisplay: inline-block;\n" +
                "\t\t}\n" +
                "\t\t.checkbox-wrapper-4 .cbx:not(:last-child) {\n" +
                "\t\t\tmargin-right: 6px;\n" +
                "\t\t}\n" +
                "\t\t.checkbox-wrapper-4 .cbx:hover {\n" +
                "\t\t\tbackground: rgba(0,119,255,0.06);\n" +
                "\t\t}\n" +
                "\t\t.checkbox-wrapper-4 .cbx span {\n" +
                "\t\t\tfloat: left;\n" +
                "\t\t\tvertical-align: middle;\n" +
                "\t\t\ttransform: translate3d(0, 0, 0);\n" +
                "\t\t}\n" +
                "\t\t.checkbox-wrapper-4 .cbx span:first-child {\n" +
                "\t\t\tposition: relative;\n" +
                "\t\t\twidth: 18px;\n" +
                "\t\t\theight: 18px;\n" +
                "\t\t\tborder-radius: 4px;\n" +
                "\t\t\ttransform: scale(1);\n" +
                "\t\t\tborder: 1px solid #cccfdb;\n" +
                "\t\t\ttransition: all 0.2s ease;\n" +
                "\t\t\tbox-shadow: 0 1px 1px rgba(0,16,75,0.05);\n" +
                "\t\t}\n" +
                "\t\t.checkbox-wrapper-4 .cbx span:first-child svg {\n" +
                "\t\t\tposition: absolute;\n" +
                "\t\t\ttop: 3px;\n" +
                "\t\t\tleft: 2px;\n" +
                "\t\t\tfill: none;\n" +
                "\t\t\tstroke: #fff;\n" +
                "\t\t\tstroke-width: 2;\n" +
                "\t\t\tstroke-linecap: round;\n" +
                "\t\t\tstroke-linejoin: round;\n" +
                "\t\t\tstroke-dasharray: 16px;\n" +
                "\t\t\tstroke-dashoffset: 16px;\n" +
                "\t\t\ttransition: all 0.3s ease;\n" +
                "\t\t\ttransition-delay: 0.1s;\n" +
                "\t\t\ttransform: translate3d(0, 0, 0);\n" +
                "\t\t}\n" +
                "\t\t.checkbox-wrapper-4 .cbx span:last-child {\n" +
                "\t\t\tpadding-left: 8px;\n" +
                "\t\t\tline-height: 18px;\n" +
                "\t\t}\n" +
                "\t\t.checkbox-wrapper-4 .cbx:hover span:first-child {\n" +
                "\t\t\tborder-color: #07f;\n" +
                "\t\t}\n" +
                "\t\t.checkbox-wrapper-4 .inp-cbx {\n" +
                "\t\t\tposition: absolute;\n" +
                "\t\t\tvisibility: hidden;\n" +
                "\t\t}\n" +
                "\t\t.checkbox-wrapper-4 .inp-cbx:checked + .cbx span:first-child {\n" +
                "\t\t\tbackground: #07f;\n" +
                "\t\t\tborder-color: #07f;\n" +
                "\t\t\tanimation: wave-4 0.4s ease;\n" +
                "\t\t}\n" +
                "\t\t.checkbox-wrapper-4 .inp-cbx:checked + .cbx span:first-child svg {\n" +
                "\t\t\tstroke-dashoffset: 0;\n" +
                "\t\t}\n" +
                "\t\t.checkbox-wrapper-4 .inline-svg {\n" +
                "\t\t\tposition: absolute;\n" +
                "\t\t\twidth: 0;\n" +
                "\t\t\theight: 0;\n" +
                "\t\t\tpointer-events: none;\n" +
                "\t\t\tuser-select: none;\n" +
                "\t\t}\n" +
                "\t\t@media screen and (max-width: 640px) {\n" +
                "\t\t\t.checkbox-wrapper-4 .cbx {\n" +
                "\t\t\t\twidth: 100%;\n" +
                "\t\t\t\tdisplay: inline-block;\n" +
                "\t\t\t}\n" +
                "\t\t}\n" +
                "\t\t@-moz-keyframes wave-4 {\n" +
                "\t\t\t50% {\n" +
                "\t\t\t\ttransform: scale(0.9);\n" +
                "\t\t\t}\n" +
                "\t\t}\n" +
                "\t\t@-webkit-keyframes wave-4 {\n" +
                "\t\t\t50% {\n" +
                "\t\t\t\ttransform: scale(0.9);\n" +
                "\t\t\t}\n" +
                "\t\t}\n" +
                "\t\t@-o-keyframes wave-4 {\n" +
                "\t\t\t50% {\n" +
                "\t\t\t\ttransform: scale(0.9);\n" +
                "\t\t\t}\n" +
                "\t\t}\n" +
                "\t\t@keyframes wave-4 {\n" +
                "\t\t\t50% {\n" +
                "\t\t\t\ttransform: scale(0.9);\n" +
                "\t\t\t}\n" +
                "\t\t}\n" +
                "    </style>\n" +
                "</head>\n" +
                "<body>\n" +
                "\n" +
                "<div id=\"header\">\n" +
                "\t<h1>XForm Code Report</h1>\n" +
                "\n" +
                "\t<div id=\"searchContainer\">\n" +
                "\t\t<input type=\"text\" id=\"searchByDescription\" placeholder=\"Search by Description...\" onkeyup=\"searchJSON()\">\n" +
                "\n" +
                "\t\t<select id=\"searchByType\" onchange=\"searchJSON()\">\n" +
                "\t\t\t<option value=\"\">Filter by Type</option>\n" +
                "\t\t\t<option value=\"SELECT\">Select</option>\n" +
                "\t\t\t<option value=\"UPDATE\">Update</option>\n" +
                "\t\t\t<option value=\"INSERT\">Insert</option>\n" +
                "\t\t\t<option value=\"DELETE\">Delete</option>\n" +
                "\t\t</select>\n" +
                "\t\t<select id=\"paginationNumber\" onchange=\"changePaginationRange()\">\n" +
                "\t\t\t<option value=\"5\">Items Per Page</option>\n" +
                "\t\t\t<option value=\"5\">5 Items Per Page</option>\n" +
                "\t\t\t<option value=\"10\">10 Items Per Page</option>\n" +
                "\t\t\t<option value=\"50\">50 Items Per Page</option>\n" +
                "\t\t\t<option value=\"100\">100 Items Per Page</option>\n" +
                "\t\t\t<option value=\"200\">200 Items Per Page</option>\n" +
                "\t\t\t<option value=\"500\">500 Items Per Page</option>\n" +
                "\t\t\t<option value=\"1000\">1000 Items Per Page</option>\n" +
                "\t\t</select>\n" +
                "\t</div>\n" +
                "\t<div id=\"page-info\"></div>\n" +
                "\t</div>\n" +
                "\t\n" +
                "</div>\n" +
                "\n" +
                "<div id=\"container\">\n" +
                "\t<div id=\"pagination\"></div>\n" +
                "\t<div id=\"jsonDisplay\"></div>\n" +
                "</div>\n" +
                "\n" +
                "<div id=\"notification\">Copied to clipboard!</div>\n" +
                "\n" +
                "<script>\n" +
                "    const jsonArray = [{\"description\":\"description\",\"sqlScript\":\"SELECT TestJoinTable.name FROM geframe.TestJoinTable TestJoinTable INNER JOIN geframe.TestTable TestTable ON TestJoinTable.name=TestTable.name WHERE TestJoinTable.updatedDT = ? GROUP BY TestJoinTable.name ORDER BY TestJoinTable.ID\",\"apiCodes\":{\"FIND_RECORD_SET-WHERE\":\"Object[] whereParams = new Object[]{};\\nGRecordSet result = select(\\\"TestJoinTable\\\", \\\"TestJoinTable\\\")\\n.fields(colsAll())\\n.groupBy(col(\\\"TestJoinTable.name\\\"))\\n.innerJoin(\\\"TestTable\\\", \\\"TestTable\\\", exp($(\\\"TestJoinTable.name = TestTable.name\\\")))\\n.orderBy(asc(\\\"TestJoinTable.ID\\\"))\\n.where(exp($(\\\"$LTRIM(TestJoinTable.updatedDT) = $LTRIM([?])\\\"), whereParams))\\n.findRecordSet();\"},\"type\":\"SELECT\"}];\n" +
                "\tvar itemsPerPage = 10;\n" +
                "    let currentPage = 1;\n" +
                "    function displayJSON(jsonArray) {\n" +
                "        const displayElement = document.getElementById('jsonDisplay');\n" +
                "        displayElement.innerHTML = ''; \n" +
                "\n" +
                "        const start = (currentPage - 1) * itemsPerPage;\n" +
                "        const end = start + itemsPerPage;\n" +
                "        const paginatedArray = jsonArray.slice(start, end);\n" +
                "        paginatedArray.forEach((obj, index) => {\n" +
                "            const container = document.createElement('div');\n" +
                "            container.className = 'json-container';\n" +
                "            container.id = `json-${index}`;\n" +
                "\t\t\tcontainer.onclick = () => toggleDetails(index);\n" +
                "            let html = `\n" +
                "                <div class=\"json-header\">\n" +
                "                    <div class=\"Json-header-title\">\n" +
                "                        <span>▶</span>\n" +
                "                        ${obj.type} ・ ${obj.description}\n" +
                "                    </div>\n" +
                "                </div>\n" +
                "                <div id=\"details-${index}\" class=\"json-details hidden\" onclick=\"event.stopPropagation();\">\n" +
                "                <div class=\"apiCode\"> <b>SQL Script</b> <br> <span class='subtitleLabel'>変換前のSQLスクリプト</span></div>\n" +
                "\t\t\t\t\t<div class=\"json-item\">\n" +
                "                        <span class=\"json-label\">SQL Script:</span> \n" +
                "                        <span class=\"json-value\">\n" +
                "                            <span id=\"sqlScript-${index}\">${obj.sqlScript}</span>\n" +
                "                        </span>\n" +
                "\t\t\t\t\t\t<span class=\"json-copy-button\">\n" +
                "\t\t\t\t\t\t\t<button class=\"copy-btn\" onclick=\"copyToClipboard('sqlScript-${index}')\">\n" +
                "                                <svg xmlns=\"http://www.w3.org/2000/svg\" width=\"16\" height=\"16\" fill=\"currentColor\" class=\"bi bi-clipboard\" viewBox=\"0 0 16 16\">\n" +
                "                                    <path d=\"M10 1.5v-1h1a1 1 0 0 1 1 1v1h.5A1.5 1.5 0 0 1 14 3v10a1.5 1.5 0 0 1-1.5 1.5h-9A1.5 1.5 0 0 1 2 13V3A1.5 1.5 0 0 1 3.5 1.5H4v-1a1 1 0 0 1 1-1h1v1h1.5v1H5V2H4v1h8V2h-1v1h-2.5v-1H10z\"/>\n" +
                "                                    <path d=\"M5.5 1.5h-1v1h1v-1z\"/>\n" +
                "                                </svg>\n" +
                "                                Copy\n" +
                "                            </button>\n" +
                "\t\t\t\t\t\t</span>\n" +
                "                    </div>\n" +
                "\t\t\t\t\t<div class=\"apiCode\"> <b>API Code</b> <br> <span class='subtitleLabel'>返還後のgef-jdbc apiコード</span></div>\n" +
                "\t\t\t\t\t{item1}\n" +
                "\t\t\t\t\t{item2}\n" +
                "\t\t\t\t\t{item3}\n" +
                "                </div>\n" +
                "            `;\n" +
                "\t\t\tif (obj.type == \"SELECT\") {\n" +
                "\t\t\t\thtml = replaceApiCode(html, index, 1, 'FIND_LIST', paginatedArray, obj.type);\n" +
                "\t\t\t\thtml = replaceApiCode(html, index, 2, 'FIND_RECORD', paginatedArray, obj.type);\n" +
                "\t\t\t\thtml = replaceApiCode(html, index, 3, 'FIND_RECORD_SET', paginatedArray, obj.type);\n" +
                "\t\t\t} else {\n" +
                "\t\t\t\thtml = replaceApiCode(html, index, 1, 'EXECUTE', paginatedArray, obj.type);\n" +
                "\t\t\t\thtml = replaceApiCode(html, index, 2, 'EXECUTE_LIST', paginatedArray, obj.type);\n" +
                "\t\t\t\thtml = replaceApiCode(html, index, 3, 'EXECUTE_BATCH', paginatedArray, obj.type);\n" +
                "\t\t\t}\n" +
                "\t\t\tcontainer.innerHTML = html;\n" +
                "            displayElement.appendChild(container);\n" +
                "        });\n" +
                "\n" +
                "        displayPagination(jsonArray);\n" +
                "        displayPageInfo(jsonArray);\n" +
                "    }\n" +
                "\tfunction hideWhere(id) {\n" +
                "\t\tconst display = document.getElementById(id).style.display;\n" +
                "\t\tif (display == \"none\") {\n" +
                "\t\t\tdocument.getElementById(id).style.display=\"flex\";\n" +
                "\t\t} else {\n" +
                "\t\t\tdocument.getElementById(id).style.display=\"none\";\n" +
                "\t\t}\n" +
                "\t}\n" +
                "\tfunction replaceApiCode(html, objIndex, itemIndex, apiType, paginatedArray, crudType) {\n" +
                "\t\tlet codeWhere = paginatedArray[objIndex].apiCodes[apiType+\"_WHERE\"];\n" +
                "\t\tlet codeWherePK = paginatedArray[objIndex].apiCodes[apiType+\"_WHERE_PK\"];\n" +
                "\t\tlet codeWhereUK = paginatedArray[objIndex].apiCodes[apiType+\"_WHERE_UK\"];\n" +
                "\t\tif (codeWhere != \"\") {\n" +
                "\t\t\treturn html.replace('{item'+itemIndex+'}', `\n" +
                "\t\t\t\t<div class=\"json-item\" style=\"display: flex; flex-direction: row;\">\n" +
                "\t\t\t\t\t<span class=\"json-label\" >${replaceToCamelCase(apiType)}:  \n" +
                "\t\t\t\t\t\t<div class=\"checkbox-container\">\n" +
                "\t\t\t\t\t\t\t<div class=\"checkbox-wrapper-4\">\n" +
                "\t\t\t\t\t\t\t  <input class=\"inp-cbx\" id=\"where-${objIndex}-${crudType}-${itemIndex}-value-${replaceToCamelCase(apiType)}-checkbox\" type=\"checkbox\" checked  onchange=\"hideWhere('where-${objIndex}-${crudType}-${itemIndex}-value-${replaceToCamelCase(apiType)}')\"/>\n" +
                "\t\t\t\t\t\t\t  <label class=\"cbx\" for=\"where-${objIndex}-${crudType}-${itemIndex}-value-${replaceToCamelCase(apiType)}-checkbox\"><span>\n" +
                "\t\t\t\t\t\t\t  <svg width=\"12px\" height=\"10px\">\n" +
                "\t\t\t\t\t\t\t\t<use xlink:href=\"#check-4\"></use>\n" +
                "\t\t\t\t\t\t\t  </svg></span><span>Where</span></label>\n" +
                "\t\t\t\t\t\t\t  <svg class=\"inline-svg\">\n" +
                "\t\t\t\t\t\t\t\t<symbol id=\"check-4\" viewbox=\"0 0 12 10\">\n" +
                "\t\t\t\t\t\t\t\t  <polyline points=\"1.5 6 4.5 9 10.5 1\"></polyline>\n" +
                "\t\t\t\t\t\t\t\t</symbol>\n" +
                "\t\t\t\t\t\t\t  </svg>\n" +
                "\t\t\t\t\t\t\t</div>\n" +
                "\t\t\t\t\t\t  </div>\n" +
                "\t\t\t\t\t\t<div class=\"checkbox-container\">\n" +
                "\t\t\t\t\t\t\t<div class=\"checkbox-wrapper-4\">\n" +
                "\t\t\t\t\t\t\t  <input class=\"inp-cbx\" id=\"wherePK-${objIndex}-${crudType}-${itemIndex}-value-${replaceToCamelCase(apiType)}-checkbox\" type=\"checkbox\" checked onchange=\"hideWhere('wherePK-${objIndex}-${crudType}-${itemIndex}-value-${replaceToCamelCase(apiType)}')\"/>\n" +
                "\t\t\t\t\t\t\t  <label class=\"cbx\" for=\"wherePK-${objIndex}-${crudType}-${itemIndex}-value-${replaceToCamelCase(apiType)}-checkbox\"><span>\n" +
                "\t\t\t\t\t\t\t  <svg width=\"12px\" height=\"10px\">\n" +
                "\t\t\t\t\t\t\t\t<use xlink:href=\"#check-5\"></use>\n" +
                "\t\t\t\t\t\t\t  </svg></span><span>WherePK</span></label>\n" +
                "\t\t\t\t\t\t\t  <svg class=\"inline-svg\">\n" +
                "\t\t\t\t\t\t\t\t<symbol id=\"check-5\" viewbox=\"0 0 12 10\">\n" +
                "\t\t\t\t\t\t\t\t  <polyline points=\"1.5 6 4.5 9 10.5 1\"></polyline>\n" +
                "\t\t\t\t\t\t\t\t</symbol>\n" +
                "\t\t\t\t\t\t\t  </svg>\n" +
                "\t\t\t\t\t\t\t</div>\n" +
                "\t\t\t\t\t\t  </div>\n" +
                "\t\t\t\t\t\t<div class=\"checkbox-container\">\n" +
                "\t\t\t\t\t\t\t<div class=\"checkbox-wrapper-4\">\n" +
                "\t\t\t\t\t\t\t  <input class=\"inp-cbx\" id=\"whereUK-${objIndex}-${crudType}-${itemIndex}-value-${replaceToCamelCase(apiType)}-checkbox\" type=\"checkbox\" checked  onchange=\"hideWhere('whereUK-${objIndex}-${crudType}-${itemIndex}-value-${replaceToCamelCase(apiType)}')\"/>\n" +
                "\t\t\t\t\t\t\t  <label class=\"cbx\" for=\"whereUK-${objIndex}-${crudType}-${itemIndex}-value-${replaceToCamelCase(apiType)}-checkbox\"><span>\n" +
                "\t\t\t\t\t\t\t  <svg width=\"12px\" height=\"10px\">\n" +
                "\t\t\t\t\t\t\t\t<use xlink:href=\"#check-6\"></use>\n" +
                "\t\t\t\t\t\t\t  </svg></span><span>WhereUK</span></label>\n" +
                "\t\t\t\t\t\t\t  <svg class=\"inline-svg\">\n" +
                "\t\t\t\t\t\t\t\t<symbol id=\"check-6\" viewbox=\"0 0 12 10\">\n" +
                "\t\t\t\t\t\t\t\t  <polyline points=\"1.5 6 4.5 9 10.5 1\"></polyline>\n" +
                "\t\t\t\t\t\t\t\t</symbol>\n" +
                "\t\t\t\t\t\t\t  </svg>\n" +
                "\t\t\t\t\t\t\t</div>\n" +
                "\t\t\t\t\t\t  </div>\n" +
                "\t\t\t\t\t</span>\n" +
                "\t\t\t\t\t\n" +
                "\t\t\t\t\t<div class=\"api-code-container\" >\n" +
                "\t\t\t\t\t\t<div style=\"display: flex; flex-direction: row; padding: 10px 0px;\" id=\"where-${objIndex}-${crudType}-${itemIndex}-value-${replaceToCamelCase(apiType)}\">\n" +
                "\t\t\t\t\t\t\t<div class=\"json-label\" >Where: </div>\n" +
                "\t\t\t\t\t\t\t<span class=\"json-value\" >\n" +
                "\t\t\t\t\t\t\t\t<span id=\"apiCode-${objIndex}-${itemIndex}\">${codeWhere}</span>\n" +
                "\t\t\t\t\t\t\t</span>\n" +
                "\t\t\t\t\t\t\t<div class=\"json-copy-button\">\n" +
                "\t\t\t\t\t\t\t\t<button class=\"copy-btn\" onclick=\"copyToClipboard('apiCode-${objIndex}-${itemIndex}')\">\n" +
                "\t\t\t\t\t\t\t\t\t<svg xmlns=\"http://www.w3.org/2000/svg\" width=\"16\" height=\"16\" fill=\"currentColor\" class=\"bi bi-clipboard\" viewBox=\"0 0 16 16\">\n" +
                "\t\t\t\t\t\t\t\t\t\t<path d=\"M10 1.5v-1h1a1 1 0 0 1 1 1v1h.5A1.5 1.5 0 0 1 14 3v10a1.5 1.5 0 0 1-1.5 1.5h-9A1.5 1.5 0 0 1 2 13V3A1.5 1.5 0 0 1 3.5 1.5H4v-1a1 1 0 0 1 1-1h1v1h1.5v1H5V2H4v1h8V2h-1v1h-2.5v-1H10z\"/>\n" +
                "\t\t\t\t\t\t\t\t\t\t<path d=\"M5.5 1.5h-1v1h1v-1z\"/>\n" +
                "\t\t\t\t\t\t\t\t\t</svg>\n" +
                "\t\t\t\t\t\t\t\t\tCopy\n" +
                "\t\t\t\t\t\t\t\t</button>\n" +
                "\t\t\t\t\t\t\t</div>\n" +
                "\t\t\t\t\t\t</div>\n" +
                "\t\t\t\t\t\t<div style=\"display: flex; flex-direction: row; padding: 10px 0px;\" id=\"wherePK-${objIndex}-${crudType}-${itemIndex}-value-${replaceToCamelCase(apiType)}\">\n" +
                "\t\t\t\t\t\t\t<div class=\"json-label\" >WherePK: </div>\n" +
                "\t\t\t\t\t\t\t<span class=\"json-value\">\n" +
                "\t\t\t\t\t\t\t\t<span id=\"apiCode-${objIndex}-${itemIndex}\">${codeWherePK}</span>\n" +
                "\t\t\t\t\t\t\t</span>\n" +
                "\t\t\t\t\t\t\t<div class=\"json-copy-button\">\n" +
                "\t\t\t\t\t\t\t\t<button class=\"copy-btn\" onclick=\"copyToClipboard('apiCode-${objIndex}-${itemIndex}')\">\n" +
                "\t\t\t\t\t\t\t\t\t<svg xmlns=\"http://www.w3.org/2000/svg\" width=\"16\" height=\"16\" fill=\"currentColor\" class=\"bi bi-clipboard\" viewBox=\"0 0 16 16\">\n" +
                "\t\t\t\t\t\t\t\t\t\t<path d=\"M10 1.5v-1h1a1 1 0 0 1 1 1v1h.5A1.5 1.5 0 0 1 14 3v10a1.5 1.5 0 0 1-1.5 1.5h-9A1.5 1.5 0 0 1 2 13V3A1.5 1.5 0 0 1 3.5 1.5H4v-1a1 1 0 0 1 1-1h1v1h1.5v1H5V2H4v1h8V2h-1v1h-2.5v-1H10z\"/>\n" +
                "\t\t\t\t\t\t\t\t\t\t<path d=\"M5.5 1.5h-1v1h1v-1z\"/>\n" +
                "\t\t\t\t\t\t\t\t\t</svg>\n" +
                "\t\t\t\t\t\t\t\t\tCopy\n" +
                "\t\t\t\t\t\t\t\t</button>\n" +
                "\t\t\t\t\t\t\t</div>\n" +
                "\t\t\t\t\t\t</div>\n" +
                "\t\t\t\t\t\t<div style=\"display: flex; flex-direction: row; padding: 10px 0px;\" id=\"whereUK-${objIndex}-${crudType}-${itemIndex}-value-${replaceToCamelCase(apiType)}\">\n" +
                "\t\t\t\t\t\t\t<div class=\"json-label\" >WhereUK: </div>\n" +
                "\t\t\t\t\t\t\t<span class=\"json-value\">\n" +
                "\t\t\t\t\t\t\t\t<span id=\"apiCode-${objIndex}-${itemIndex}\">${codeWhereUK}</span>\n" +
                "\t\t\t\t\t\t\t</span>\n" +
                "\t\t\t\t\t\t\t<div class=\"json-copy-button\"\t>\n" +
                "\t\t\t\t\t\t\t\t<button class=\"copy-btn\" onclick=\"copyToClipboard('apiCode-${objIndex}-${itemIndex}')\">\n" +
                "\t\t\t\t\t\t\t\t\t<svg xmlns=\"http://www.w3.org/2000/svg\" width=\"16\" height=\"16\" fill=\"currentColor\" class=\"bi bi-clipboard\" viewBox=\"0 0 16 16\">\n" +
                "\t\t\t\t\t\t\t\t\t\t<path d=\"M10 1.5v-1h1a1 1 0 0 1 1 1v1h.5A1.5 1.5 0 0 1 14 3v10a1.5 1.5 0 0 1-1.5 1.5h-9A1.5 1.5 0 0 1 2 13V3A1.5 1.5 0 0 1 3.5 1.5H4v-1a1 1 0 0 1 1-1h1v1h1.5v1H5V2H4v1h8V2h-1v1h-2.5v-1H10z\"/>\n" +
                "\t\t\t\t\t\t\t\t\t\t<path d=\"M5.5 1.5h-1v1h1v-1z\"/>\n" +
                "\t\t\t\t\t\t\t\t\t</svg>\n" +
                "\t\t\t\t\t\t\t\t\tCopy\n" +
                "\t\t\t\t\t\t\t\t</button>\n" +
                "\t\t\t\t\t\t\t</div>\n" +
                "\t\t\t\t\t\t</div>\n" +
                "\t\t\t\t\t</div>\n" +
                "\n" +
                "\t\t\t\t</div>\n" +
                "\t\t\t`)\n" +
                "\t\t}\n" +
                "\t\treturn html.replace('{item'+itemIndex+'}', \"\");\n" +
                "\t}\n" +
                "\t\n" +
                "\tfunction replaceToCamelCase(str) {\n" +
                "\t\treturn str.toLowerCase().replace(/_./g, match => match.charAt(1).toUpperCase());;\n" +
                "\t}\n" +
                "\n" +
                "    function toggleDetails(index) {\n" +
                "        const container = document.getElementById(`json-${index}`);\n" +
                "        const toggleBtn = container.firstElementChild.firstElementChild.firstElementChild;\n" +
                "        const details = document.getElementById(`details-${index}`);\n" +
                "        if (details.classList.contains('hidden')) {\n" +
                "            details.classList.remove('hidden');\n" +
                "            toggleBtn.innerHTML = '▼';\n" +
                "        } else {\n" +
                "            details.classList.add('hidden');\n" +
                "            toggleBtn.innerHTML = '▶';\n" +
                "        }\n" +
                "    }\n" +
                "\t\n" +
                "    function copyToClipboard(elementId) {\n" +
                "        const textToCopy = document.getElementById(elementId).textContent;\n" +
                "        navigator.clipboard.writeText(textToCopy).then(() => {\n" +
                "            showNotification('Copied to clipboard!');\n" +
                "        }).catch(err => {\n" +
                "            console.error('Could not copy text: ', err);\n" +
                "        });\n" +
                "\t\tevent.stopPropagation();\n" +
                "    }\n" +
                "\n" +
                "    function showNotification(message) {\n" +
                "        const notification = document.getElementById('notification');\n" +
                "        notification.textContent = message;\n" +
                "        notification.classList.add('show');\n" +
                "        \n" +
                "        // Hide notification after 2 seconds\n" +
                "        setTimeout(() => {\n" +
                "            notification.classList.remove('show');\n" +
                "        }, 2000);\n" +
                "    }\n" +
                "    function searchJSON() {\n" +
                "        const searchTerm = document.getElementById('searchByDescription').value.toLowerCase();\n" +
                "        const typeFilter = document.getElementById('searchByType').value;\n" +
                "  \t \t currentPage = 1;\n" +
                "        const filteredArray = jsonArray.filter(obj => {\n" +
                "            const descriptionMatch = obj.description.toLowerCase().includes(searchTerm);\n" +
                "            const typeMatch = typeFilter === \"\" || obj.type === typeFilter;\n" +
                "            return descriptionMatch && typeMatch;\n" +
                "        });\n" +
                "        displayJSON(filteredArray);\n" +
                "    }\n" +
                "\t\n" +
                "\n" +
                "    function displayPagination(filteredArray) {\n" +
                "        const paginationElement = document.getElementById('pagination');\n" +
                "        paginationElement.innerHTML = ''; \n" +
                "\n" +
                "        const totalPages = Math.ceil(filteredArray.length / itemsPerPage);\n" +
                "\n" +
                "        const prevBtn = document.createElement('button');\n" +
                "        prevBtn.className = `pagination-btn ${currentPage === 1 ? 'disabled' : ''}`;\n" +
                "        prevBtn.textContent = 'Previous';\n" +
                "        prevBtn.onclick = () => changePage(currentPage - 1, filteredArray);\n" +
                "        paginationElement.appendChild(prevBtn);\n" +
                "\n" +
                "        const nextBtn = document.createElement('button');\n" +
                "        nextBtn.className = `pagination-btn ${currentPage === totalPages ? 'disabled' : ''}`;\n" +
                "        nextBtn.textContent = 'Next';\n" +
                "        nextBtn.onclick = () => changePage(currentPage + 1, filteredArray);\n" +
                "        paginationElement.appendChild(nextBtn);\n" +
                "    }\n" +
                "\n" +
                "    function displayPageInfo(filteredArray) {\n" +
                "        const pageInfoElement = document.getElementById('page-info');\n" +
                "        const totalItems = filteredArray.length;\n" +
                "        const start = (currentPage - 1) * itemsPerPage + 1;\n" +
                "        const end = Math.min(currentPage * itemsPerPage, totalItems);\n" +
                "\t\tif (start <= end) {\n" +
                "\t\t\tpageInfoElement.textContent = `Showing ${start}-${end} of ${totalItems} items. Page ${currentPage} of ${Math.ceil(totalItems / itemsPerPage)}.`;\n" +
                "\t\t} else {\n" +
                "\t\t\tpageInfoElement.textContent = `Showing 0-${end} of ${totalItems} items. Page 0 of ${Math.ceil(totalItems / itemsPerPage)}.`;\n" +
                "\t\t}\n" +
                "    }\n" +
                "\tfunction filterApiCodes(index) {\n" +
                "\t\tconsole.log(document.getElementById('filterByApi-' + index).value)\n" +
                "\t\tdocument.getElementById('apiCode-' + index).innerHTML = jsonArray[index]['apiCodes'][document.getElementById('filterByApi-' + index).value];\n" +
                "\t\tevent.stopPropagation();\n" +
                "\t}\n" +
                "\n" +
                "    function changePage(newPage, filteredArray) {\n" +
                "        if (newPage < 1 || newPage > Math.ceil(filteredArray.length / itemsPerPage)) return;\n" +
                "        currentPage = newPage;\n" +
                "        displayJSON(filteredArray);\n" +
                "    }\n" +
                "\tfunction changePaginationRange() {\n" +
                "\t\titemsPerPage = document.getElementById('paginationNumber').value;\n" +
                "\t\tcurrentPage=1;\n" +
                "\t\tsearchJSON();\n" +
                "\t}\n" +
                "    displayJSON(jsonArray);\n" +
                "\t\n" +
                "</script>\n" +
                "\n" +
                "</body>\n" +
                "</html>\n",new String(gExporterResult.getResult(), StandardCharsets.UTF_8));

    }
}