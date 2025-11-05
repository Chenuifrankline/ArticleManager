package de.ostfalia.algodat.ws24.test;

import static org.junit.Assert.*;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.LineNumberReader;

import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.DisableOnDebug;
import org.junit.rules.TestRule;
import org.junit.rules.Timeout;

import de.ostfalia.algodat.ws24.ArticleStore1;
import de.ostfalia.algodat.ws24.base.IArticle;
import de.ostfalia.algodat.ws24.base.IArticleStore;

/**
 * @author weimar
 *
 */
public class ArticleStore1LargeTest {

    @Rule
    public TestRule timeout = new DisableOnDebug(Timeout.millis(5000));
    
    /**
     * Hilfsmethode zum Erzeugen des ArticleStore.
     * @param file datei unter "Materialien"
     * @return einen ArticleStore
     * @throws IOException wenn notwendig
     */	
    public IArticleStore localConstructor(String file) throws IOException {
	return new ArticleStore1("Materialien" + File.separator + file);
    }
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

    static final int N_TO_SEARCH = 500;
    @Test
    public void testall() {
	IArticleStore shopData;
	int n = 100000;
	try {
	    long startTime = System.currentTimeMillis();
	    shopData = localConstructor("large100000.csv");
	    long endTime = System.currentTimeMillis();
	    long time = endTime - startTime;
	    System.out.println("Reading-time = " + time + " ms");
	    assertEquals("size() incorrect:", n, shopData.size());

	    int found = 0;
	    int notfound = 0;

	    startTime = System.currentTimeMillis();
	    LineNumberReader lr = new LineNumberReader(new FileReader(new File("Materialien/large_keys.csv")));
	    int count = 0;
	    String line = lr.readLine();
	    while (count < 500 && line != null && !line.isEmpty()) {
		if (shopData.getArticle(line) != null) {
		    found++;
		} else {
		    notfound++;
		}
		count++;
		line = lr.readLine();
	    }
	    endTime = System.currentTimeMillis();
	    time = endTime - startTime;
	    System.out.println("Searching-time ("+N_TO_SEARCH+" searches) = " + time + " ms");
	    assertEquals("found incorrect:", 382, found);
	    startTime = System.currentTimeMillis();
	    String ean = "9999999999994";
	    IArticle art = shopData.getArticle(ean);
	    endTime = System.currentTimeMillis();
	    time = endTime - startTime;
	    assertEquals("getPrice(9999999999994) incorrect:", 99999, art.getPrice());
	    assertEquals("getTitle(9999999999994) incorrect:", "Title von Artikel 99999!", art.getTitle());
	    if (time > 50) {
		fail("getPrice oder getTitle brauchen zu lange!");
	    }
	    lr.close();

	} catch ( IOException e) {
	    // TODO Auto-generated catch block
	    e.printStackTrace();
	    fail("Should not throw an exception when reading large100000.csv");
	}
    }
    
    @Test
    public void testString() {
	IArticleStore shopData;
	int n = 100000;
	try {
	    long startTime = System.currentTimeMillis();
	    shopData = localConstructor("large100000.csv");
	    long endTime = System.currentTimeMillis();
	    long time = endTime - startTime;
	    System.out.println("Reading-time = " + time + " ms");
	    assertEquals("size() incorrect:", n, shopData.size());

	    startTime = System.currentTimeMillis();
	    String res = shopData.toString();
	    endTime = System.currentTimeMillis();
	    time = endTime - startTime;
	    System.out.println("toString time = " + time + " ms; Length = "+res.length());
	    
	} catch ( IOException e) {
	    // TODO Auto-generated catch block
	    e.printStackTrace();
	    fail("Should not throw an exception when reading large100000.csv");
	}
    }
}
