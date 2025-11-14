package jp.co.kccs.greenearth.xform.code.jdbc.core.util;

import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GEntity;
import org.junit.Assert;
import org.junit.Test;

import java.lang.reflect.Field;
import java.util.Map;

/**
 * {@link jp.co.kccs.greenearth.xform.code.jdbc.core.util.GJdbcToolXmlDomEntityFactory}のテストケース.<br>
 *
 * @create GEF_NEXT_DATE
 * @author KCSS yangfeng
 * @since GEF_NEXT_VERSION
 */
public class GJdbcToolXmlDomEntityFactoryTest {
    /**
     * {@link GJdbcToolXmlDomEntityFactory#cacheAllEntities} のテスト.<br>
     * <br>
     * 指定したパースにあるエンティティ、cacheAllEntities()の結果を確認すること。<br>
     *
     * @create GEF_NEXT_DATE
     * @author KCSS yangfeng
     * @since GEF_NEXT_VERSION
     */
    @Test
    public void testCacheAllEntities() throws NoSuchFieldException, IllegalAccessException {

        GJdbcToolXmlDomEntityFactory gJdbcToolXmlDomEntityFactory = new GJdbcToolXmlDomEntityFactory();
        gJdbcToolXmlDomEntityFactory.setEntityRootDirectoryPath("testEntity");

        gJdbcToolXmlDomEntityFactory.cacheAllEntities();
        gJdbcToolXmlDomEntityFactory.getEntityRootDirectoryPath();

        Field field = gJdbcToolXmlDomEntityFactory.getClass().getSuperclass().getDeclaredField("entityPool");
        field.setAccessible(true);
        Map<String, GEntity> pool = (Map<String, GEntity>) field.get(gJdbcToolXmlDomEntityFactory);

        Assert.assertEquals(2, pool.size());
        Assert.assertTrue(pool.containsKey("TestOrderBy"));
        Assert.assertTrue(pool.containsKey("TestHaving"));

    }

}