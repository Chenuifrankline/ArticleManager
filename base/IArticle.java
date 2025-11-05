package de.ostfalia.algodat.ws24.base;

/**
 * Interface IArticle für das Labor zu Algorithmen und Datenstrukturen. Das
 * Interface darf nicht geändert werden.
 * 
 * @since WS 2024/25
 *
 */
public interface IArticle extends Comparable<IArticle> {

    /**
     * Liefert die eindeutige Artikelnummer (EAN) zurück.
     *
     * @return die EAN-Nummer
     */
    public String getEAN();

    /**
     * Liefert die Information, ob die EAN-Nummer korrekt ist. Die Nummer muss zum
     * einem 13-stellig sein und zum anderen muss die Berechnung der Prüfsumme 0
     * ergeben. Die Prüfziffer der EAN-Nummern berechnet sich, indem die ersten
     * zwölf Ziffern abwechselnd mit 1 und 3 multipliziert (links mit 1 anfangen)
     * und diese Produkte summiert. Die Prüfziffer ist die Differenz der Summe zum
     * nächsten Vielfachen von 10. Falls die Summe durch 10 teilbar ist, ist die
     * Prüfziffer die 0.
     * 
     * @return true, wenn die EAN korrekt ist; ansonsten false
     */
    public boolean isEANCorrect();

    /**
     * Liefert den Titel bzw. Namen des Artikels zurück.
     *
     * @return der Titel
     */
    public String getTitle();

    /**
     * Liefert den Preis (in Cent) des Artikels zurück.
     *
     * @return der Preis
     */
    public int getPrice();

    /**
     * Liefert den Bestand, die Anzahl der vorrätigen Artikel im Lager, zurück.
     *
     * @return die Anzahl der vorrätigen Artikel
     */
    public int getStock();

    /**
     * Vergleicht anhand der Artikelnummer (EAN) den aktuellen Artikel mit einem
     * anderen.
     * 
     * @param o der zu vergleichende Artikel
     * @return einen negativen Wert, 0 oder einen positiven Wert, wenn die
     *         EAN-Nummer des aktuellen Artikels kleiner, gleich oder größer ist als
     *         die vom Parameter-Artikel.
     * 
     */
    @Override
    public int compareTo(IArticle o);

    /**
     * Vergleicht anhand der Artikelnummer (EAN) den aktuellen Artikel auf
     * Gleichheit mit einem anderen.
     * 
     * @param other der zu vergleichende Artikel
     * @return true, wenn die EAN-Nummer von den zwei zu vergleichenden Artikeln
     *         gleich ist; ansonsten false.
     * 
     */
    @Override
    public boolean equals(Object other);

    /**
     * Liefert den Datensatz als String zurück. Die einzelnen Elemente sind dabei
     * durch Tabulator (\t) getrennt. Der Preis wird in Euro, stets mit
     * 2-Nachkommastellen ausgegeben. Beispiel: 
     * 4037571320721	AdHoc Pfeffer- oder Salzmühle Classic	0	€ 123.45
     * 
     * @return Ein String mit den einzelnen Informationen des Artikels. Die Werte
     *         sind dabei durch Tabulator (\t) getrennt.
     */
    @Override
    public String toString();
}