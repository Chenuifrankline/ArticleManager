package de.ostfalia.algodat.ws24.test;
import static org.junit.Assert.*;

import java.io.IOException;

import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.DisableOnDebug;
import org.junit.rules.TestRule;
import org.junit.rules.Timeout;

import de.ostfalia.algodat.ws24.base.IArticleStore;

/**
 * @author weimar
 *
 */
public abstract class ArticleStoreTestCommon {
    public IArticleStore localConstructor(String file) throws IOException {
	throw new RuntimeException("Not Implemented");
    }

    @Rule
    public TestRule timeout = new DisableOnDebug(Timeout.millis(300));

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
    public void constructor1() {
	IArticleStore shopData;
	try {
	    shopData = localConstructor("test1000A.csv");
	    assertEquals("size() incorrect:", 1000, shopData.size());
	} catch (IOException e) {
	    // TODO Auto-generated catch block
	    e.printStackTrace();
	    fail("Should not throw an exception when reading test1000A.csv");
	}
    }

    @Test
    public void constructorNoFile() {
	try {
	    IArticleStore shopData = localConstructor("fileNotThere.csv");
	    fail("ArticleStore2 with nonexistent file did not throw an exception!");
	} catch (IOException expectedException) {
	}
    }
  
    @Test
    public void dataTest1() throws IOException {
	IArticleStore shopData = localConstructor("test100A.csv");
	assertEquals("size() incorrect:", 100, shopData.size());

	String expected = "Die Simpsons - Das Spiel";
	String gtin = "5030932059451";
	assertEquals("getTitle(" + gtin + ") incorrect:", expected, shopData.getArticle(gtin).getTitle());

    }

    @Test
    public void dataTest2() throws IOException {
	IArticleStore shopData = localConstructor("test100A.csv");
	assertEquals("size() incorrect:", 100, shopData.size());

	String expected = "Dietmar Baer - Der Hund Von Balard (Auslese)";
	String gtin = "4029758697689";
	assertEquals("letzte Zeile: getTitle(" + gtin + ") incorrect:", expected, shopData.getArticle(gtin).getTitle());

    }

    @Test
    public void checkToString() throws IOException {
	IArticleStore shopData = localConstructor("test100A.csv");
	String gtin = "4029758697689";

	String string = shopData.toString();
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
    public void emptyTest() throws IOException {
	IArticleStore shopData = localConstructor("empty.csv");
	assertEquals("size() incorrect:", 0, shopData.size());

	String expected = null;
	String gtin = "4029758697689";
	assertEquals("bei leerem Datenbestand: getArticle(" + gtin + ") incorrect:", expected, 
		shopData.getArticle(gtin));

    }

    @Test
    public void priceTest1() throws IOException {
	IArticleStore shopData = localConstructor("test100A.csv");
	assertEquals("size() incorrect:", 100, shopData.size());

	int expected = 499;
	String gtin = "4029758697689";
	assertEquals("letzte Zeile: getPrice(" + gtin + ") incorrect:", expected, shopData.getArticle(gtin).getPrice());

    }

    @Test
    public void testNotStatic() {
	try {
	    IArticleStore storeData1 = localConstructor("test100A.csv");
	    IArticleStore storeData2 = localConstructor("test1000A.csv");
	    assertNotEquals("Es wurden zwei Listen eingelesen. "
	    	+ "Die Anzahl Elemente in den zwei Listen darf nicht identisch sein. Static?",
		    storeData1.size(), storeData2.size());
	} catch (IOException e) {
	    e.printStackTrace();
	}
    }
}
