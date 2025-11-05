/**
 * 
 */
package de.ostfalia.algodat.ws24.test;

import static org.junit.Assert.assertEquals;

import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;

import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.DisableOnDebug;
import org.junit.rules.TestRule;
import org.junit.rules.Timeout;

import de.ostfalia.algodat.ws24.ArticleStore5;
import de.ostfalia.algodat.ws24.base.IArticle;
import de.ostfalia.algodat.ws24.base.IArticleStore;
import de.ostfalia.algodat.ws24.exceptions.ArticleNotFoundException;

/**
 * @author weimar
 *
 */
public class ArticleStore5LargeTest {

    public IArticleStore localConstructor(String file) throws IOException {
	return new ArticleStore5("Materialien" + File.separator + file);
    }
    @Rule
    public TestRule timeout = new DisableOnDebug(Timeout.millis(1500));

    /**
     * @throws java.lang.Exception
     */
    @BeforeClass
    public static void setUpBeforeClass() throws Exception {
    }

    /**
     * @throws java.lang.Exception
     */
    @AfterClass
    public static void tearDownAfterClass() throws Exception {
    }

    @Test
    public void testall() {
	long allStartTime = System.currentTimeMillis();
	ArticleStore5 shopData;
	int n = 100000;
	try {
	    shopData = (ArticleStore5) localConstructor("large100000.csv");
	    assertEquals("size() incorrect:", n, shopData.size());

	    long startTime = System.currentTimeMillis();
	    String gtin = "9999999999994";
	    int price = shopData.getArticle(gtin).getPrice();
	    assertEquals("getPrice(9999999999994) incorrect:", 99999, price);
	    long endTime = System.currentTimeMillis();
	    long time = endTime - startTime;
	    System.out.println(" time = " + time + " ms");
	    if (time > 3) {
		fail("getPrice braucht zu lange! Binärsuche verwenden!");
	    }
	    long startTime2 = System.currentTimeMillis();
	    String title = shopData.getArticle(gtin).getTitle();
	    assertEquals("getTitle(9999999999994) incorrect:", "Title von Artikel 99999!", title);
	    long endTime2 = System.currentTimeMillis();
	    long time2 = endTime2 - startTime2;
	    System.out.println(" time = " + time2 + " ms");
	    if (time > 3) {
		fail("getTitle braucht zu lange! Baum oder Hashtabelle verwenden!");
	    }
	} catch (IOException e) {
	    // TODO Auto-generated catch block
	    e.printStackTrace();
	    fail("Should not throw an exception when reading large100000.csv");
	}
	long allEndTime = System.currentTimeMillis();
	long allTime = allEndTime - allStartTime;
	System.out.println("testall() overall Time = " + allTime + " ms");
    }

    @Test
    public void checkToString1000() throws IOException {
	ArticleStore5 shopData = (ArticleStore5) localConstructor("test1000A.csv");
	String gtin = "4029758697689";

	long startTime = System.currentTimeMillis();
	String string = shopData.toString();
	long endTime = System.currentTimeMillis();
	long time = endTime - startTime;
	System.out.println(" time ToString = " + time + " ms");
	if (time > 96) {
	    fail("toString braucht zu lange! StringBuilder verwenden!");
	}
	if (!string.contains(gtin) ) {
	    fail("Wirklich alles in toString ausgegeben? Es fehlt "+gtin);
	}
	if (!string.contains("45") ) {
	    fail("Wirklich alles in toString ausgegeben? Es fehlt 45.");
	}
	if (string.length() < 6530) {
	    fail("Wirklich alles in toString ausgegeben? Der String scheint viel zu kurz.");
	}
	if (string.contains("12345")) {
	    fail("Was soll 12345 in toString? Sollt eeigentlich nicht vorkommen!");
	}
    }

    @Test
    public void removeAllArticleTestLong() throws IOException {
	long allStartTime = System.currentTimeMillis();
	ArticleStore5 shopData;
	int n = 100000;
	shopData = (ArticleStore5) localConstructor("large100000.csv");
	assertEquals("size() incorrect:", n, shopData.size());
	assertEquals("size() incorrect:", n, shopData.size());

	Iterator<IArticle> it = shopData.articlesOutOfStock2();
	ArrayList<String> al = new ArrayList<>();
	it.forEachRemaining(e -> al.add(e.getEAN()));

	try {
	    for (String gtin : al) {
		shopData.removeArticle(gtin);
	    }
	} catch (ArticleNotFoundException ex) {
	    fail("Should exist!");
	}
	String result = shopData.toString();
	assertTrue("Tree should be empty, why so long:\n" + result, result.length() < 100);
	assertEquals("Tree should be empty, why count!=0?\n", 0, shopData.size());

	Iterator<IArticle> it2 = shopData.articlesOutOfStock2();

	int count = 0;
	while (it2.hasNext()) {
	    count++;
	    String gtin3 = it2.next().getEAN();
	}
	assertEquals("OutOfStock Liste sollte nun null Element2 enthalten!", 0, count);
	long allEndTime = System.currentTimeMillis();
	long allTime = allEndTime - allStartTime;
	System.out.println("TestAddRemoveAll() overall Time = " + allTime + " ms");
    }
}
