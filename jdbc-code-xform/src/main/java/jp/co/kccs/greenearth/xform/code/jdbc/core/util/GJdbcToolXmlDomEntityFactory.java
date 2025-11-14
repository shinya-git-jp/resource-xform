package jp.co.kccs.greenearth.xform.code.jdbc.core.util;

import jp.co.kccs.greenearth.commons.utils.GFileUtils;
import jp.co.kccs.greenearth.commons.utils.GURIScheme;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GRepositoryException;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GXmlDomEntityFactory;
import org.w3c.dom.Document;
import org.xml.sax.SAXException;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.net.URL;
import java.util.Objects;

public class GJdbcToolXmlDomEntityFactory extends GXmlDomEntityFactory {
	
	/** エンティティ定義ファイルのルートディレクトリのパス */
	private String entityRootDirectoryPath = null;
	/** エンティティ定義ファイルの拡張子 */
	private final static String ENTITY_EXTENSION = "entity";
	
	/**
	 * ルートパス配下にある全てのEntityファイルをキャッシュします。<br/></br>
	 * 
	 * @throws GRepositoryException 定義ファイルの読み込みに失敗した時
	 * @author KCCS K.Fujita
	 * @create 2012/10/22
	 * @since 3.12.0
	 */
	@Override
	public void cacheAllEntities() throws GRepositoryException {
		URI uri = GFileUtils.createURI(entityRootDirectoryPath);
		if (GURIScheme.FILE.getValue().equals(uri.getScheme())) {
			File rootDir = new File(uri);
			readDirectory(rootDir, "");
		} else {
			super.cacheAllEntities();
		}
	}
	
	@Override
	public void setEntityRootDirectoryPath(String entityRootDirectoryPath) {
		this.entityRootDirectoryPath = entityRootDirectoryPath;
		super.setEntityRootDirectoryPath(entityRootDirectoryPath);
	}
	
	/**
	 * 指定されたディレクトリの内部を読み込み、配置されているエンティティ定義ファイルから エンティティオブジェクトを取得してプールに配置します.
	 * 
	 * @param dir ルートディレクトリ
	 * @param path 相対パス
	 * @throws GRepositoryException 定義ファイルの読み込みに失敗した時
	 * @author KCCS K.Fujita
	 * @create 2012/10/22
	 * @since 3.12.0
	 */
	protected void readDirectory(File dir, String path) throws GRepositoryException {
		File[] files = dir.listFiles();
		if (Objects.nonNull(files)) {
			for (File file : files) {
				if (!file.exists()) {
					continue;
				} else if (file.isDirectory()) {
					String p = path + file.getName() + "/";
					readDirectory(file, p);
				} else if (file.isFile()) {
					String fileName = file.getName();
					if (ENTITY_EXTENSION.equals(GFileUtils.getExtension(fileName))) {
						String entityName = fileName.substring(0, fileName.length() - (ENTITY_EXTENSION.length() + 1));
						getEntity0(path + entityName);
					}
				}
			}
		}
	}
	
	/**
	 * 指定されたリソースを読み込み、{@link Document}型のオブジェクトを返します。
	 * 
	 * @param resourceName リソース名
	 * @return {@link Document}型のインスタンス
	 * @throws GRepositoryException リソースの読み込みに失敗した時
	 * @author KCCS K.Fujita
	 * @create 2012/10/22
	 * @since 3.12.0
	 */
	public Document createDocument(String resourceName) throws GRepositoryException {
		Document dom = null;
		try {
			URL url = GFileUtils.createURL(resourceName);
			if (url == null) {
				throw new GRepositoryException("This entity file does not exist. : " + resourceName);
			}
			DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
			DocumentBuilder db = dbf.newDocumentBuilder();
			dom = db.parse(url.toString());
		} catch (ParserConfigurationException e) {
			throw new GRepositoryException("A serious configuration error occured.", e);
		} catch (SAXException e) {
			throw new GRepositoryException(
				"A DocumentBuilder could not be created which satisfies the configuration requested.", e);
		} catch (IOException e) {
			throw new GRepositoryException("Any I/O error has occured.", e);
		}
		return dom;
	}
}
