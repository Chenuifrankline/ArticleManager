package de.ostfalia.algodat.ws24.test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;

import org.junit.Test;

import de.ostfalia.algodat.ws24.ArticleStore3;
import de.ostfalia.algodat.ws24.base.IArticle;
import de.ostfalia.algodat.ws24.base.IArticleStore;
import de.ostfalia.algodat.ws24.exceptions.ArticleNotFoundException;
import de.ostfalia.algodat.ws24.exceptions.DuplicateArticleException;
import de.ostfalia.algodat.ws24.exceptions.NegativeException;

/**
 * @author weimar
 *
 */
public class ArticleStore3Test  extends ArticleStoreTestCommon{

    public IArticleStore localConstructor(String file) throws IOException {
	return new ArticleStore3("Materialien" + File.separator + file);
    }

    @Test
    public void listTest1() throws IOException {
	ArticleStore3 shopData = (ArticleStore3) localConstructor("test100A.csv");
	assertEquals("size() incorrect:", 100, shopData.size());

	Iterator<IArticle> it = shopData.articlesOutOfStock2();

	int count = 0;
	while (it.hasNext()) {
	    count++;
	    it.next();
	}
	assertEquals("Alle in der OutOfStock Liste?", 100, count);
    }

    @Test
    public void listTest2() throws IOException {
	IArticleStore shopData = localConstructor("test100A.csv");
	assertEquals("size() incorrect:", 100, shopData.size());
	{
	    Iterator<IArticle> it = shopData.articlesOutOfStock2();

	    // int count = 0;
	    while (it.hasNext()) {
		// count++;
		IArticle art = it.next();
		try {
		    shopData.changeStock(art.getEAN(), 10);
		} catch (NegativeException | ArticleNotFoundException e) {
		    fail("This should never happen: "+e);
		}
	    }
	}
	{
	    Iterator<IArticle> it = shopData.articlesOutOfStock2();

	    int count = 0;
	    while (it.hasNext()) {
		count++;
		IArticle art = it.next();
	    }

	    assertEquals("OutOfStock Liste sollte nun leer sein!", 0, count);
	}

	String gtin = "4029758697689";
	String gtin2 = "4029758697689";
	try {
	    shopData.changeStock(gtin, -10);
	} catch (NegativeException | ArticleNotFoundException e) {
	    fail("This should never happen: "+e);
	}

	{
	    IArticle art = null;
	    Iterator<IArticle> it = shopData.articlesOutOfStock2();

	    int count = 0;
	    while (it.hasNext()) {
		count++;
		 art = it.next();
	    }

	    assertEquals("OutOfStock Liste sollte nun ein Element enthalten!", 1, count);
	    assertEquals("OutOfStock Liste sollte nun ein Element enthalten!", gtin, art.getEAN());
	}

    }


    @Test
    public void checkMaxDepth() throws IOException {
	ArticleStore3 shopData = (ArticleStore3) localConstructor("test100A.csv");
	int depth = shopData.getMaxDepth();
	assertTrue("Max Depth is " + depth + ", should not be larger than 17", depth <= 17);
    }

    @Test
    public void emptyTest() throws IOException {
	ArticleStore3 shopData = (ArticleStore3) localConstructor("empty.csv");
	assertEquals("size() incorrect:", 0, shopData.size());

	String expected = null;
	String gtin = "4029758697689";
	assertEquals("bei leerem Datenbestand: getTitle(" + gtin + ") incorrect:", expected, shopData.getTitle(gtin));

	int depth = shopData.getMaxDepth();
	assertEquals("Max depth of empty map wrong. ", 0, depth);

    }

    @Test
    public void treeTest1() throws IOException {
	ArticleStore3 shopData = (ArticleStore3) localConstructor("tinytree.csv");
	assertEquals("size() incorrect:", 4, shopData.size());

	String expected = "Right-Left Node";
	String gtin = "6000000000004";
	assertEquals("bei tinytree: getTitle(" + gtin + ") incorrect:", expected, shopData.getTitle(gtin));

	String string = shopData.toString();
	System.out.println(string);

	int depth = shopData.getMaxDepth();
	assertEquals("Max Depth of tiny map with 4 nodes wrong. ", 2, depth);

    }

    @Test
    public void addArticleTest1() throws IOException {
	IArticleStore shopData = localConstructor("test100A.csv");
	assertEquals("size() incorrect:", 100, shopData.size());
	String gtinadded = "7101212055925";
	String titelAdded = "Titel von Artikel 42!";

	try {
	    shopData.addArticle(gtinadded, 42, titelAdded);
	} catch (DuplicateArticleException ex) {
	    fail("Should not yet exist!");
	}
	assertEquals("size() incorrect, article not added?", 101, shopData.size());

	try {
	    shopData.addArticle(gtinadded, 42, titelAdded);
	    fail("Does not throw DuplicateArticleException!");
	} catch (DuplicateArticleException ex) {
	}
	assertEquals("getTitle(" + gtinadded + ") incorrect:", titelAdded, shopData.getArticle(gtinadded).getTitle());

    }

    @Test
    public void countTest1() throws IOException, ArticleNotFoundException {
	IArticleStore shopData = localConstructor("test100A.csv");
	assertEquals("size() incorrect:", 100, shopData.size());

	String ean = "4029758697689";

	assertEquals("erwarte Anfangs Count=0", 0, shopData.getArticle(ean).getStock());
	try {
	    shopData.changeStock(ean, 42);
	    assertEquals("erwarte nach changeCount(..,42)", 42, shopData.getArticle(ean).getStock());
	    shopData.changeStock(ean, -40);
	    assertEquals("erwarte nach changeCount(..,-40)", 2, shopData.getArticle(ean).getStock());
	} catch (NegativeException e) {
	    fail("Should not throw negativeException");
	}
    }

    @Test
    public void countTest2() throws IOException {
	IArticleStore shopData = localConstructor("test100A.csv");
	assertEquals("size() incorrect:", 100, shopData.size());

	String ean = "4029758697689";

	assertEquals("erwarte Anfangs Stock=0", 0, shopData.getArticle(ean).getStock());
	try {
	    shopData.changeStock(ean, -5);
	    fail("erwarte Exception bei Bestand 0 und changeStock(..,-5)");
	} catch (Exception e) {
	    // Das ist OK.
	}
	assertEquals("erwarte nach Exception weiterhin Stockt=0", 0, shopData.getArticle(ean).getStock());
    }

//    @Test
//    public void removeArticleTest1() throws IOException {
//	IArticleStore shopData = localConstructor("test100A.csv");
//	assertEquals("size() incorrect:", 100, shopData.size());
//	String expected = "Dietmar Baer - Der Hund Von Balard (Auslese)";
//	String gtin = "4029758697689";
//
//	try {
//	    shopData.removeArticle(gtin);
//	} catch (ArticleNotFoundException ex) {
//	    fail("Should exist!");
//	}
//	assertEquals("size() incorrect, article not removed?", 99, shopData.size());
//
//	try {
//	    shopData.removeArticle(gtin);
//	    fail("Does not throw ArticleNotFoundException!");
//	} catch (ArticleNotFoundException ex) {
//	}
//
//	assertEquals("getTitle(" + gtin + ") incorrect:", null, shopData.getArticle(gtin));
//    }
//
//    @Test
//    public void removeArticleTest2() throws IOException {
//	IArticleStore shopData = localConstructor("empty.csv");
//	assertEquals("size() incorrect:", 0, shopData.size());
//
//	String gtin = "7101212055925";
//	String titelAdded = "Titel von Artikel 42!";
//
//	try {
//	    shopData.addArticle(gtin, 42, titelAdded);
//	} catch (DuplicateArticleException ex) {
//	    fail("Should not yet exist!");
//	}
//	Iterator<IArticle> it2 = shopData.articlesOutOfStock2();
//	int count = 0;
//	while (it2.hasNext()) {
//	    count++;
//	    IArticle gtin2 = it2.next();
//	}
//
//	assertEquals("OutOfStock Liste sollte nun ein Element enthalten!", 1, count);
//
//	try {
//	    shopData.removeArticle(gtin);
//	} catch (ArticleNotFoundException ex) {
//	    fail("Should exist!");
//	}
//
//	assertEquals("size() incorrect, article not removed?", 0, shopData.size());
//
//	Iterator<IArticle> it3 = shopData.articlesOutOfStock2();
//	int count3 = 0;
//	while (it3.hasNext()) {
//	    IArticle gtin3 = it3.next();
//	    count3++;
//	}
//
//	assertEquals("OutOfStock Liste sollte nun null Elemente enthalten!", 0, count3);
//    }

//    @Test
//    public void removeAllArticleTest1() throws IOException {
//	IArticleStore shopData = localConstructor("test100A.csv");
//	assertEquals("size() incorrect:", 100, shopData.size());
//
//	Iterator<IArticle> it = shopData.articlesOutOfStock2();
//	ArrayList<String> al = new ArrayList<>();
//	it.forEachRemaining(e -> al.add(e.getEAN()));
//
//	try {
//	    for (String gtin : al) {
//		shopData.removeArticle(gtin);
//	    }
//	} catch (ArticleNotFoundException ex) {
//	    fail("Should exist!");
//	}
//	String result = shopData.toString();
//	assertTrue("Tree should be empty, why so long:\n" + result, result.length() < 100);
//	assertEquals("Tree should be empty, why count!=0?\n", 0, shopData.size());
//
//	Iterator<IArticle> it2 = shopData.articlesOutOfStock2();
//
//	int count = 0;
//	while (it2.hasNext()) {
//	    count++;
//	    IArticle gtin3 = it2.next();
//	}
//
//	assertEquals("OutOfStock Liste sollte nun null Element2 enthalten!", 0, count);
//    }

}
