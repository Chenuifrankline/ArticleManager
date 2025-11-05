package de.ostfalia.algodat.ws24.test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;

import org.junit.Test;

import de.ostfalia.algodat.ws24.ArticleStore4;
import de.ostfalia.algodat.ws24.base.IArticle;
import de.ostfalia.algodat.ws24.base.IArticleStore;
import de.ostfalia.algodat.ws24.exceptions.ArticleNotFoundException;
import de.ostfalia.algodat.ws24.exceptions.DuplicateArticleException;
import de.ostfalia.algodat.ws24.exceptions.NegativeException;

/**
 * @author weimar
 *
 */
public class ArticleStore4Test  extends ArticleStoreTestCommon{

    public IArticleStore localConstructor(String file) throws IOException {
	return new ArticleStore4("Materialien" + File.separator + file);
    }

    @Test
    public void listTest1() throws IOException {
	ArticleStore4 shopData = (ArticleStore4) localConstructor("test100A.csv");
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
    public void emptyTest() throws IOException {
	ArticleStore4 shopData = (ArticleStore4) localConstructor("empty.csv");
	assertEquals("size() incorrect:", 0, shopData.size());

	String expected = null;
	String gtin = "4029758697689";
	assertEquals("bei leerem Datenbestand: getTitle(" + gtin + ") incorrect:", expected, shopData.getTitle(gtin));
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
	String expected = "Dietmar Baer - Der Hund Von Balard (Auslese)";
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

	assertEquals("getTitle(" + gtin + ") incorrect:", null, shopData.getArticle(gtin));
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
	    fail("Should not yet exist!");
	}
	Iterator<IArticle> it2 = shopData.articlesOutOfStock2();
	int count = 0;
	while (it2.hasNext()) {
	    count++;
	    IArticle gtin2 = it2.next();
	}

	assertEquals("OutOfStock Liste sollte nun ein Element enthalten!", 1, count);

	try {
	    shopData.removeArticle(gtin);
	} catch (ArticleNotFoundException ex) {
	    fail("Should exist!");
	}

	assertEquals("size() incorrect, article not removed?", 0, shopData.size());

	Iterator<IArticle> it3 = shopData.articlesOutOfStock2();
	int count3 = 0;
	while (it3.hasNext()) {
	    IArticle gtin3 = it3.next();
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
	assertFalse("Map should be empty, why so long:\n" + result, result.contains("Monoblock"));
	assertEquals("Map should be empty, why count!=0?\n", 0, shopData.size());

	Iterator<IArticle> it2 = shopData.articlesOutOfStock2();

	int count = 0;
	while (it2.hasNext()) {
	    count++;
	    IArticle gtin3 = it2.next();
	}

	assertEquals("OutOfStock Liste sollte nun null Element2 enthalten!", 0, count);
    }

}
