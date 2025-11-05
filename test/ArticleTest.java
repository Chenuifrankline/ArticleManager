package de.ostfalia.algodat.ws24.test;

import static org.junit.Assert.*;

import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.DisableOnDebug;
import org.junit.rules.TestRule;
import org.junit.rules.Timeout;

import de.ostfalia.algodat.ws24.Article;

/**
 * @since WS 2024/25
 *
 */
public class ArticleTest {

    @Rule
    public TestRule timeout = new DisableOnDebug(Timeout.millis(300));
    
    private static final String SPLITZEICHEN = "\t";
    private static final byte INDEX_EAN = 0;
    private static final byte INDEX_PRICE = 1;
    private static final byte INDEX_TITEL = 2;
    private static final byte CENT = 100;
    private static final String KLASSE = Article.class.getSimpleName();
    
    /**
     * Datensatz mit 10 Eintraegen als Testdaten für die JUnit-Tests.
     */
    private static String[] data = { 
	    /* [0] */ "4007383123025	123.45	Wehncke Pool Quick Up 450x86cm mit Abdeckplane",
	    /* [1] */ "4000127162618	4.99	Anna-Lena - Das Muss Aus Gold Sein Dein Herz",
	    /* [2] */ "4006680030722	32.00	Hokuspokus oder: Wie lasse ich meinen Mann ver..",
	    /* [3] */ "4003646472459	1320.54	CD DVD Druckerei 6 mit Papier (PC- SW)",
	    /* [4] */ "403757132093	9.45	AdHoc Acacia manuelle Pfeffer-oder Salzmühle MP75",
	    /* [5] */ "4048139000146	349.00	Schaub Lorenz MO1000 Maxi.Ofen mit drei Herdplatten",
	    /* [6] */ "4006776046002	13.99	Karl Krüger GmbH KRÜGER Grill- Auflaufform mit ER-Griffen, 34x24x6,5",
	    /* [7] */ "5050466285621	0.45	Hildegard Knef - So oder so ist das Leben",
	    /* [8] */ "4016471059307	300.01	Ski Stepper mit Armtrainer",
	    /* [9] */ "5099113005250	0.90	Hähnel DigiPal Synergy AAA mit 2 NiMH 1,25V/800mA geladen sol. Vorrat reicht" };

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
    public void testKonstruktor() {
	byte indexdata = 0;
	Article a = new Article(data[indexdata]);
	assertNotNull("Das erzeugte Objekt darf nicht null sein", a);
    }
    
    @Test
    public void testNotStatic() {
	byte indexdata = 1;
	Article a1 = new Article(data[indexdata]);
	Article a2 = new Article(data[indexdata+1]);
	
	assertNotEquals("Zwei Objekte dürfen nicht identisch sein. Static?", a1.toString(), a2.toString());
    }
    
    @Test
    public void testGetEAN() {
	byte indexdata = 4;
	String expected = data[indexdata].split(SPLITZEICHEN)[INDEX_EAN]; 
	String got = new Article(data[indexdata]).getEAN();
	assertEquals("EAN inkorrekt", expected, got);
    }

    @Test
    public void testGetTitle() {
	byte indexdata = 3;
	String expected = data[indexdata].split(SPLITZEICHEN)[INDEX_TITEL]; 
	String got = new Article(data[indexdata]).getTitle();
	assertEquals("Titel inkorrekt", expected, got);
    }
    
    @Test
    public void testGetPrice1() {
	byte indexdata = 2;
	int expected = (int)(Double.parseDouble(data[indexdata].split(SPLITZEICHEN)[INDEX_PRICE].trim())*CENT); // Preis
	int got = new Article(data[indexdata]).getPrice();
	assertEquals("Preis inkorrekt", expected, got);
    }
    
    @Test
    public void testGetPrice2() {
	byte indexdata = 5;
	int expected = (int)(Double.parseDouble(data[indexdata].split(SPLITZEICHEN)[INDEX_PRICE].trim())*CENT); // Preis
	int got = new Article(data[indexdata]).getPrice();
	assertEquals("Preis inkorrekt", expected, got);
    }
    
    @Test
    public void testGetPrice3() {
	byte indexdata = 7;
	int expected = (int)(Double.parseDouble(data[indexdata].split(SPLITZEICHEN)[INDEX_PRICE].trim())*CENT); // Preis
	int got = new Article(data[indexdata]).getPrice();
	assertEquals("Preis inkorrekt", expected, got);
    }
    
    @Test
    public void testGetStock() {
	byte indexdata = 3;
	int expected = 0; 
	int got = new Article(data[indexdata]).getStock();
	assertEquals("Lagerbestand inkorrekt", expected, got);
    }
    
    @Test
    public void testCompareToGroesser() {
	byte indexdata = 7;
	Article a1 = new Article(data[indexdata]);
	Article a2 = new Article(data[indexdata+1]);
	int got = a1.compareTo(a2);
	assertTrue("Methode compareTo() liefert falsches Ergebnis", (got > 0));
    }
    
    @Test
    public void testCompareToKleiner() {
	byte indexdata = 1;
	Article a1 = new Article(data[indexdata]);
	Article a2 = new Article(data[indexdata+1]);
	int got = a1.compareTo(a2);
	assertTrue("Methode compareTo() liefert falsches Ergebnis", (got < 0));
    }
    
    @Test
    public void testCompareToGleich() {
	byte indexdata = 6;
	Article a1 = new Article(data[indexdata]);
	Article a2 = new Article(data[indexdata]);
	int expected = 0; 
	int got = a1.compareTo(a2);
	assertEquals("Methode compareTo() liefert falsches Ergebnis", expected, got);
    }
    
    @Test
    public void testEquals() {
	byte indexdata = 6;
	Article a1 = new Article(data[indexdata]);
	Article a2 = new Article(data[indexdata]);
	boolean got = a1.equals(a2);
	assertTrue("Methode equals() liefert falsches Ergebnis", got);
    }
    
    @Test
    public void testNotEquals() {
	byte indexdata = 9;
	Article a1 = new Article(data[indexdata]);
	Article a2 = new Article(data[indexdata-1]);
	boolean got = a1.equals(a2);
	assertFalse("Methode equals() liefert falsches Ergebnis. Ist sie in der Klasse " + KLASSE + " implementiert?", got);
    }

    @Test
    public void testToString() {
	byte indexdata = 9;
	String expected = "5099113005250	Hähnel DigiPal Synergy AAA mit 2 NiMH 1,25V/800mA geladen sol. Vorrat reicht	0	€ 0.90"; 
	String got = new Article(data[indexdata]).toString();
	if (got.contains("@")) {
	    fail("Methode toString() ist in der Klasse " + KLASSE + " nicht implementiert.");
	} else {
	    assertEquals("Methode toString() liefert nicht der erwartete Text", expected, got);
	}
    }
    
    @Test
    public void testIsEANCorrectTrue() {
	byte indexdata = 6;
	boolean got = new Article(data[indexdata]).isEANCorrect();
	assertTrue("Überprüfung der EAN-Nummer nicht korrekt.", got);
    }
    
    @Test
    public void testIsEANCorrectFalse() {
	byte indexdata = 8;
	boolean got = new Article(data[indexdata]).isEANCorrect();
	assertFalse("Überprüfung der EAN-Nummer nicht korrekt.", got);
    }
    
    @Test
    public void testIsEANCorrectFalseLength() {
	byte indexdata = 4;
	boolean got = new Article(data[indexdata]).isEANCorrect();
	assertFalse("Überprüfung der EAN-Nummer nicht korrekt.", got);
    }
}
