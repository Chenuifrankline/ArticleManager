package de.ostfalia.algodat.ws24;

import de.ostfalia.algodat.ws24.base.IArticle;
import java.util.NoSuchElementException;

// Hauptklasse für die verkettete Liste
public class VerketedList implements Iterable<IArticle> {
    private Node head;

    // Innere Klasse für die Knoten
    private class Node {
        Article article;
        Node next;

        public Node(Article article) {
            this.article = article;
            this.next = null;
        }
    }

    // Methode zum Hinzufügen eines Artikels zur Liste
    public void add(Article article) {
        Node newNode = new Node(article);
        newNode.next = head;
        head = newNode;
    }

    // Methode zum Entfernen eines Artikels aus der Liste
    public void remove(IArticle article) {
        if (head == null) {
            throw new UnsupportedOperationException("Liste ist leer.");
        }

        if (head.article.equals(article)) {
            head = head.next;
            return;
        }

        Node current = head;
        while (current.next != null) {
            if (current.next.article.equals(article)) {
                current.next = current.next.next;
                return;
            }
            current = current.next;
        }
    }

    // Methode, die den Iterator bereitstellt
    @Override
    public java.util.Iterator<IArticle> iterator() {
        return new VerketedListIterator();
    }

    private class VerketedListIterator implements java.util.Iterator<IArticle> {
        private Node current = head;

        @Override
        public boolean hasNext() {
            return current != null;
        }

        @Override
        public IArticle next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            IArticle article = current.article;
            current = current.next;
            return article;
        }
    }
}
