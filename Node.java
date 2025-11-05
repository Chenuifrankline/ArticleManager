package de.ostfalia.algodat.ws24;

import de.ostfalia.algodat.ws24.base.IArticle;

public class Node {

        IArticle article;
        Node next;

        Node(IArticle article) {
            this.article = article;
            this.next = null;
        }
    }
