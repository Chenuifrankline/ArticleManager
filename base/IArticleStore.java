package de.ostfalia.algodat.ws24.base;

import java.util.Collection;
import java.util.Iterator;

import de.ostfalia.algodat.ws24.exceptions.ArticleNotFoundException;
import de.ostfalia.algodat.ws24.exceptions.DuplicateArticleException;
import de.ostfalia.algodat.ws24.exceptions.NegativeException;

/**
 * Labor zu Algorithmen und Datenstrukturen WS 2024/25
 * 
 * Das Interface stellt die Mindestanforderungen für die Implementierung der
 * Klasse ArticleStoreX, die die Verwaltung eines Webshops repräsentiert. Die
 * Implementierung folgt die Voraussetzungen der Laboraufgabe.
 * 
 * Das Interface darf von Ihnen nicht verändert werden.
 * 
 * @since WS 2024/25
 *
 */
public interface IArticleStore {

    /**
     * Implementieren Sie in der entsprechenden Klasse den Konstruktor, der den
     * Namen einer Datei bekommt, von der die einzelnen Einträge für die
     * Datensammlung gelesen werden.
     */
//    public ArticleStoreX(String dateiname) throws IOException {}

    /**
     * Methode liefert die Anzahl der Elementen in der Sammlung bzw. im Webshop.
     * 
     * @return Anzahl der Datensätze
     */
    public int size();

    /**
     * Liefert den Artikel mit der gegebenen EAN zurück, oder null, falls kein
     * Artikel mit dieser ean vorkommt.
     * 
     * @param ean die EAN des gesuchten Artikels
     * @return Der entsprechende Artikel oder null
     */
    public IArticle getArticle(String ean);


    /**
     * Ändert die vorrätige Anzahl des Artikels, sofern sie nicht negativ wird. In
     * diesem Fall wird eine Exception geworfen. Der Lagerbestand kann mit der
     * Methode reduziert oder erhört werden
     * 
     * @param ean die EAN des gesuchten Artikels
     * @param by  um welche Anzahl sich der Lagerbestand erhören oder reduzieren
     *            soll
     * @throws NegativeException
     */
    public default void changeStock(String ean, int by) throws NegativeException, ArticleNotFoundException{
	throw new RuntimeException("Not Implemented");
    }

    /**
     * Liefert ein Array von allen Artikel in der Datenbank mit Bestand 0.
     * 
     * @return eine Liste (Array) mit allen Artikeln deren Lagerbestand 0
     *         ist.
     */
    public default IArticle[] articlesOutOfStock1(){
	throw new RuntimeException("Not Implemented");
    }
    /**
     * Aufgabe 5: Liefert einen Iterator, der durch alle Artikel in der Datenbank mit Bestand 0
     * geht. 
     * 
     * @return eine Auflistung (Iterator) mit allen Artikeln deren Lagerbestand 0
     *         ist.
     */
    public default Iterator<IArticle> articlesOutOfStock2(){
	throw new RuntimeException("Not Implemented");
    }

    /**
     * Fügt einen weiteren Artikel ein. Wenn die entsprechende EAN bereits vorhanden
     * ist, wird eine Exception geworfen und die Datenbank nicht geändert.
     * 
     * @param ean
     * @param price
     * @param titel
     * @throws DuplicateArticleException
     */
    public default void addArticle(String ean, int price, String titel) throws DuplicateArticleException{
	throw new RuntimeException("Not Implemented");
    }

    /**
     * löscht den Artikel, falls vorhanden.
     * 
     * @param ean
     */
    public default void removeArticle(String ean) throws ArticleNotFoundException{
	throw new RuntimeException("Not Implemented");
    }

    /**
     * Aufgabe: A5 Liefert alle EANs von Artikeln, in deren Titel die Zeichenkette
     * search vorkommt.
     *
     * @param search
     * @return A collection of EANs, usually a list.
     */
    public default Collection<String> searchArticlesWith(String search){
	throw new RuntimeException("Not Implemented");
    }

    @Override
    public String toString();
}
