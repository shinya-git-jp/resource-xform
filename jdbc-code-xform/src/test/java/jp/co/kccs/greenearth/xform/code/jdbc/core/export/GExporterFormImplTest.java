package jp.co.kccs.greenearth.xform.code.jdbc.core.export;

import jp.co.kccs.greenearth.xform.code.jdbc.core.service.*;
import org.junit.Assert;
import org.junit.Test;

import java.lang.reflect.ParameterizedType;
import java.util.ArrayList;
import java.util.List;

/**
 * {@link package jp.co.kccs.greenearth.xform.code.jdbc.core.engine.GExporterFormImpl}のテストケース.<br>
 *
 * @create GEF_NEXT_DATE
 * @author KCSS yangfeng
 * @since GEF_NEXT_VERSION
 */
public class GExporterFormImplTest {

    /**
     * {@link GExporterFormImpl#getDataType()}のテスト.<br>
     * <br>
     * 返却される結果を確認する。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testGetDataType() {

        GExporterFormImpl gExporterForm = new GExporterFormImpl();
        List<GXFormCodeResult> data = new ArrayList<>();
        gExporterForm.setMediaType("html");
        gExporterForm.setData(data);

        ParameterizedType parameterizedType = (ParameterizedType) gExporterForm.getDataType();
        Assert.assertEquals(List.class, parameterizedType.getRawType());
        Assert.assertEquals(GXFormCodeResult.class, parameterizedType.getActualTypeArguments()[0]);

    }

}