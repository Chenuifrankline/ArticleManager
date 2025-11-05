package de.ostfalia.algodat.ws24.test;

// import static org.junit.Assert.*;

import java.io.File;
import java.io.IOException;

import org.junit.Rule;
import org.junit.rules.DisableOnDebug;
import org.junit.rules.TestRule;
import org.junit.rules.Timeout;

import de.ostfalia.algodat.ws24.ArticleStore1;
import de.ostfalia.algodat.ws24.base.IArticleStore;

/**
 * @author weimar
 *
 */
public class ArticleStore1Test1 extends ArticleStoreTestCommon{

    /**
     * Hilfsmethode zum Erzeugen des ArticleStore.
     * @param file Datei unter "Materialien"
     * @return einen ArticleStore
     * @throws IOException wenn notwendig
     */	
    public IArticleStore localConstructor(String file) throws IOException {
	return new ArticleStore1("Materialien" + File.separator + file);
    }
    @Rule
    public TestRule timeout = new DisableOnDebug(Timeout.millis(300));

}
