package de.ostfalia.algodat.ws24.test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.junit.Test;

import de.ostfalia.algodat.ws24.ArticleStore5;
import de.ostfalia.algodat.ws24.base.IArticle;
import de.ostfalia.algodat.ws24.base.IArticleStore;
import de.ostfalia.algodat.ws24.exceptions.ArticleNotFoundException;
import de.ostfalia.algodat.ws24.exceptions.DuplicateArticleException;
import de.ostfalia.algodat.ws24.exceptions.NegativeException;

/**
 * @author weimar
 *
 */
public class ArticleStore5Test extends ArticleStoreTestCommon{

    public IArticleStore localConstructor(String file) throws IOException {
	return new ArticleStore5("Materialien" + File.separator + file);
    }

    @Test
    @Override
    public void constructor1() {
	IArticleStore shopData;
	try {
	    shopData = localConstructor("test1000A.csv");
	    assertTrue("size() incorrect:", shopData.size() == 1000 || shopData.size() == 975);
	} catch (IOException e) {
	    // TODO Auto-generated catch block
	    e.printStackTrace();
	    fail("Should not throw an exception when reading test1000A.csv");
	}
    }

    @Test
    public void listTest1() throws IOException {
	IArticleStore shopData = localConstructor("test100A.csv");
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

	    List<String> copy = new ArrayList<String>();

	    int count = 0;
	    while (it.hasNext()) {
		count++;
		IArticle art = it.next();
		copy.add(art.getEAN());
	    }
	    for (String ean : copy) {
		try {
		    shopData.changeStock(ean, 10);
		} catch (NegativeException | ArticleNotFoundException e) {
		    fail("This should never happen "+e);
		}
	    }
	    // test an example
	    IArticle art = shopData.getArticle("8016361722743");
	    assertEquals("Stock auf +10 geändert?:", 10, art.getStock());
	    
	}
	{
	    Iterator<IArticle> it = shopData.articlesOutOfStock2();

	    int count = 0;
	    while (it.hasNext()) {
		count++;
		String gtin = it.next().getEAN();
	    }

	    assertEquals("OutOfStock Liste sollte nun leer sein (alle +10)!", 0, count);
	}

	String gtin = "4029758697689";
	String gtin2 = "4029758697689";
	try {
	    shopData.changeStock(gtin, -10);
	    // test an example
	    IArticle art = shopData.getArticle(gtin);
	    assertEquals("Stock auf +10-10=0 geändert?:", 0, art.getStock());
	} catch (NegativeException | ArticleNotFoundException e) {
	    fail("This should never happen "+e);
	}

	{
	    Iterator<IArticle> it = shopData.articlesOutOfStock2();

	    int count = 0;
	    while (it.hasNext()) {
		count++;
		gtin2  = it.next().getEAN();
	    }

	    assertEquals("OutOfStock Liste sollte nun ein Element enthalten!", 1, count);
	    assertEquals("OutOfStock Liste sollte nun ein Element enthalten!", gtin, gtin2);
	}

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
    public void removeArticleTest1() throws IOException {
	IArticleStore shopData = localConstructor("test100A.csv");
	assertEquals("size() incorrect:", 100, shopData.size());
	String gtin = "4029758697689";

	try {
	    shopData.removeArticle(gtin);
	} catch (ArticleNotFoundException ex) {
	    fail("Should exist!");
	}
	assertEquals("size() incorrect, article not removed?", 99, shopData.size());

	try {
	    shopData.removeArticle(gtin);
	    fail("Does not throw ArticleNotFoundException!");
	} catch (ArticleNotFoundException ex) {
	}

	assertEquals("getArticle(" + gtin + ") incorrect:", null, shopData.getArticle(gtin));
    }

    @Test
    public void removeArticleTest2() throws IOException {
	IArticleStore shopData = localConstructor("empty.csv");
	assertEquals("size() incorrect:", 0, shopData.size());

	String gtin = "7101212055925";
	String titelAdded = "Titel von Artikel 42!";

	try {
	    shopData.addArticle(gtin, 42, titelAdded);
	} catch (DuplicateArticleException ex) {
	    fail("Should not yet exist! "+ex);
	}
	Iterator<IArticle> it2 = shopData.articlesOutOfStock2();
	int count = 0;
	while (it2.hasNext()) {
	    count++;
	    String gtin2 = it2.next().getEAN();
	}
	assertEquals("OutOfStock Liste sollte nun ein Element enthalten!", 1, count);

	try {
	    shopData.removeArticle(gtin);
	} catch (ArticleNotFoundException ex) {
	    fail("Should exist! "+ex);
	}

	assertEquals("size() incorrect, article not removed?", 0, shopData.size());

	Iterator<IArticle> it3 = shopData.articlesOutOfStock2();
	int count3 = 0;
	while (it3.hasNext()) {
	    String gtin3 = it3.next().getEAN();
	    count3++;
	}
	assertEquals("OutOfStock Liste sollte nun null Elemente enthalten!", 0, count3);
    }

    @Test
    public void removeAllArticleTest1() throws IOException {
	IArticleStore shopData = localConstructor("test100A.csv");
	assertEquals("size() incorrect:", 100, shopData.size());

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
    }
}
