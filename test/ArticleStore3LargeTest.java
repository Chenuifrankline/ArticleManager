package de.ostfalia.algodat.ws24.test;

import static org.junit.Assert.*;

import java.io.File;
import java.io.IOException;

import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.DisableOnDebug;
import org.junit.rules.TestRule;
import org.junit.rules.Timeout;

import de.ostfalia.algodat.ws24.ArticleStore3;
import de.ostfalia.algodat.ws24.base.IArticleStore;

/**
 * @author weimar
 *
 */
public class ArticleStore3LargeTest {

    public IArticleStore localConstructor(String file) throws IOException {
	return new ArticleStore3("Materialien" + File.separator + file);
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
}
