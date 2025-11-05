package de.ostfalia.algodat.ws24;

import de.ostfalia.algodat.ws24.base.IArticle;
import de.ostfalia.algodat.ws24.exceptions.DuplicateArticleException;

//Die Hashtabelle für Artikel
public class HashTable {
    private Node[] table;  // Die Hashtabelle mit verketteten Listen
    private int size;      // Anzahl der Artikel in der Tabelle
    private int capacity;  // Kapazität der Hashtabelle
    private double loadFactor = 0.75;  // Füllgrad-Schwelle zur Vergrößerung der Tabelle
    private Node stockListHead;  // Verkettete Liste für Artikel mit Bestand 0

    // Konstruktor der Hashtabelle
    public HashTable(int initialCapacity) {
        this.capacity = initialCapacity;
        this.size = 0;
        this.table = new Node[capacity];  // Array von verketteten Listen (Buckets)
        this.stockListHead = null;  // Anfangs keine Artikel mit Bestand 0
    }
    
    public boolean contains(Article article) {
        return get(article.getEAN()) != null;
    }

    // Hash-Funktion zur Berechnung des Indexes für einen Artikel (basierend auf der EAN)
    int hashcode(String ean) {  
        return Math.abs(ean.hashCode()) % capacity;
    }
    

    // Vergrößert die Tabelle und verteilt die Artikel erneut
    private void resize() {
        capacity *= 2;  // Verdoppeln der Kapazität 
        Node[] newTable = new Node[capacity];

        // Übertragen aller Artikel in die neue Hashtabelle
        for (Node node : table) {
            while (node != null) {
                int index = hashcode(node.article.getEAN());
                Node newNode = new Node(node.article);
                newNode.next = newTable[index];
                newTable[index] = newNode;
                node = node.next;
            }
        }
        table = newTable;  // Setze die neue Tabelle als die aktive Tabelle
    }

    // Fügt einen Artikel zur Hashtabelle hinzu
    public void add(Article article) throws DuplicateArticleException {
        // Wenn der Füllgrad zu hoch ist, vergrößere die Tabelle
        if ((double) size / capacity >= loadFactor) {
            resize();
        }

        int index = hashcode(article.getEAN());
        int originalIndex = index;  // Merke dir den ursprünglichen Index

        // Wenn der Slot bereits besetzt ist, gehe zum nächsten Slot
        while (table[index] != null) {
            if (table[index].article.getEAN().equals(article.getEAN())) {
                // Duplicate gefunden, Artikel bereits vorhanden
                throw new DuplicateArticleException("Artikel mit dieser EAN existiert bereits.");
            }
            
            // Gehe zum nächsten Slot (lineares Sondieren)
            index = (index + 1) % capacity;

            // Wenn wir wieder am ursprünglichen Index angekommen sind, bedeutet das, dass die Tabelle voll ist
            if (index == originalIndex) {
                throw new IllegalStateException("Tabelle ist voll.");
            }
        }

        // Erstelle einen neuen Node mit dem Artikel
        Node newNode = new Node(article);
        table[index] = newNode;  // Füge den Node in die Tabelle ein
        size++;

        // Falls der Artikel einen Bestand von 0 hat, füge ihn der Liste hinzu
        if (article.getStock() == 0) {
            addToStockList(article);
        }
    }


    // Sucht einen Artikel in der Hashtabelle anhand der EAN
    public Article get(String ean) {
        int index = hashcode(ean);
        Node current = table[index];

        while (current != null) {
            if (current.article.getEAN().equals(ean)) {
                return current.article;
            }
            current = current.next;
        }
        return null;  // Artikel nicht gefunden
    }

    // Entfernt einen Artikel aus der Hashtabelle
    public Article remove(String ean) {
        int index = hashcode(ean);
        Node current = table[index];
        Node previous = null;

        while (current != null) {
            if (current.article.getEAN().equals(ean)) {
                if (previous == null) {
                    table[index] = current.next;  // Kopf der Liste entfernen
                } else {
                    previous.next = current.next; // Artikel innerhalb der Liste entfernen
                }
                size--;
                return current.article;
            }
            previous = current;
            current = current.next;
        }
        return null;  // Artikel nicht gefunden
    }
   

    // Fügt einen Artikel der Liste für Artikel mit Bestand 0 hinzu
     void addToStockList(Article article) {
        Node newNode = new Node(article);
        newNode.next = stockListHead;
        stockListHead = newNode;
    }

   
    public IArticle getAtHashPosition(int i) {
        if (i >= 0 && i < capacity) {
            return (table[i] != null) ? table[i].article : null;
        }
        return null;
    }

    // Gibt die Anzahl der Artikel in der Hashtabelle zurück
    public int size() {
        return size;
    }

	public int getCapacity() {
		return capacity;
	}
	



	
}