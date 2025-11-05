package de.ostfalia.algodat.ws24.test;

import static org.junit.Assert.assertEquals;

import static org.junit.Assert.assertTrue;

import java.io.File;
import java.io.IOException;

import org.junit.Test;

import de.ostfalia.algodat.ws24.ArticleStore2;
import de.ostfalia.algodat.ws24.base.IArticleStore;
import de.ostfalia.algodat.ws24.base.ILinearStore;


/**
 * @author weimar
 *
 */
public class ArticleStore2Test  extends ArticleStoreTestCommon { 

    /**
     * Hilfsmethode zum Erzeugen des ArticleStore.
     * @param file datei unter "Materialien"
     * @return einen ArticleStore
     * @throws IOException wenn notwendig
     */	
   public IArticleStore localConstructor(String file) throws IOException {
	return new ArticleStore2("Materialien" + File.separator + file);
    }

    @Test
    public void sortiertTest1() throws IOException {
	ILinearStore articleStore = (ILinearStore) localConstructor("test100A.csv");
	assertEquals("size() incorrect:", 100, articleStore.size());

	String ean = "4029758697689";
	assertEquals("richtig sortiert? Erwarte " + ean + " an Position:", 41, articleStore.getStoragePositionOf(ean));
	assertEquals("richtig sortiert? Erwarte an Position 1 (zweite):", "3168430022065",
		articleStore.articleAtPosition(1).getEAN());
    }

    @Test
    public void sortiertTest2() throws IOException {
	ArticleStore2 articleStore = (ArticleStore2) localConstructor("test100A.csv");
	assertEquals("size() incorrect:", 100, articleStore.size());

	String ean = articleStore.articleAtPosition(0).getEAN();
	int max = articleStore.size();

	for (int i = 1; i < max; i++) {
	    String temp = articleStore.articleAtPosition(i).getEAN();
	    assertTrue("Not in order: " + ean + " vs " + temp, ean.compareTo(temp) < 0);
	    temp = ean;
	}
    }
}
