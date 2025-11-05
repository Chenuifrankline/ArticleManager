package de.ostfalia.algodat.ws24.test;

import static org.junit.Assert.*;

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

import de.ostfalia.algodat.ws24.exceptions.ArticleNotFoundException;
import de.ostfalia.algodat.ws24.ArticleStore3;
import de.ostfalia.algodat.ws24.ArticleStore4;
import de.ostfalia.algodat.ws24.base.IArticle;
import de.ostfalia.algodat.ws24.base.IArticleStore;

/**
 * @author weimar
 *
 */
public class ArticleStore4LargeTest {
    
    public IArticleStore localConstructor(String file) throws IOException {
	return new ArticleStore4("Materialien" + File.separator + file);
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
	int n = 100000;
	try {
	    IArticleStore shopData = localConstructor("large100000.csv");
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
		fail("getTitle braucht zu lange! Binärsuche verwenden!");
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
	IArticleStore shopData = localConstructor("test1000A.csv");
	String gtin = "4029758697689";

	long startTime = System.currentTimeMillis();
	String string = shopData.toString();
	long endTime = System.currentTimeMillis();
	long time = endTime - startTime;
	System.out.println(" time ToString = " + time + " ms");
	if (time > 50) {
	    fail("toString braucht zu lange! StringBuilder verwenden!");
	}
	if (!string.contains(gtin) || !string.contains("45") || string.length() < 6530) {
	    System.out.println(string);
	    fail("Wirklich alles in toString ausgegeben?");
	}
	if (string.contains("12345")) {
	    System.out.println(string);
	    fail("Was soll 12345 in toString?");
	}
    }

    @Test
    public void removeAllArticleTestLong() throws IOException {
	long allStartTime = System.currentTimeMillis();
	int n = 100000;
	IArticleStore shopData = localConstructor("large100000.csv");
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
	assertTrue("Map should be empty, why so long:\n" + result, result.length() < 1000000);
	assertEquals("Map should be empty, why count!=0?\n", 0, shopData.size());

	Iterator<IArticle> it2 = shopData.articlesOutOfStock2();

	int count = 0;
	while (it2.hasNext()) {
	    count++;
	    IArticle gtin3 = it2.next();
	}

	assertEquals("OutOfStock Liste sollte nun null Element2 enthalten!", 0, count);
	long allEndTime = System.currentTimeMillis();
	long allTime = allEndTime - allStartTime;
	System.out.println("TestAddRemoveAll() overall Time = " + allTime + " ms");
    }
}
