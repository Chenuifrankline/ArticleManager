package de.ostfalia.algodat.ws24;


import java.io.BufferedReader;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;

import de.ostfalia.algodat.ws24.base.IArticle;
import de.ostfalia.algodat.ws24.base.IArticleStore;

public class ArticleStore1 implements IArticleStore {
	private Node head; 
	private int size; 
public ArticleStore1(String string) throws IOException {
	//string = "D:\\Programmieren\\"+string; 
		head = null; // Liste ist zunächst leer
		size = 0; // Keine Artikel anfangs 
		readFile(string );
	}
	

	  public void readFile(String filePath) throws IOException {
	        File file = new File(filePath);
	        if (!file.exists()) {
	            throw new IOException("Die Datei existiert nicht: " + filePath); // File does not exist
	        }

	        BufferedReader br = new BufferedReader(new FileReader(file)); 
	        String line;
	        //size = 0; // Initialize the size

	        while ((line = br.readLine()) != null) {
	            if (!line.trim().isEmpty()) {
	            	
	                IArticle article = new Article(line); // Convert the line to an IArticle
	                addArticleToList(article); // Add the article to the list
	            }
	        }
	        System.out.println("Anzahl der Artikel: " + size); // Debugging output
	    }
	 
	private void addArticleToList(IArticle article) {
		Node newNode = new Node(article);

		// Wenn die Liste leer ist, wird der neue Knoten der Kopf
		if (head == null) {
			head = newNode;
		} else {
			// Durchlaufe die Liste bis zum letzten Knoten
			Node current = head;
			while (current.next != null) {
				current = current.next;
			}
			// Setze den neuen Knoten als nächsten Knoten des letzten Elements
			current.next = newNode;
		} 
	 // Größe der Liste erhöhen
        size++; // Increase size 

	}

	@Override
	public int size() {
		// TODO Auto-generated method stub
		return size;
	}

	@Override 
	public IArticle getArticle(String ean) {
		Node current = head;
		while (current != null) {
			if (current.article.getEAN().equals(ean)) {
				return current.article;
			}
			current = current.next;

		}

		return null;

	}

	public String toString() {
		StringBuilder sb = new StringBuilder();
		Node current = head;
		while (current != null) {
			sb.append(current.article).append("\n");
			current = current.next;
		}

		return sb.toString();

	}

}
