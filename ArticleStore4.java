package de.ostfalia.algodat.ws24;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException; 

import de.ostfalia.algodat.ws24.base.IArticle;
import de.ostfalia.algodat.ws24.base.IArticleStore;
import de.ostfalia.algodat.ws24.exceptions.ArticleNotFoundException;
import de.ostfalia.algodat.ws24.exceptions.DuplicateArticleException;
import de.ostfalia.algodat.ws24.exceptions.NegativeException;

public class ArticleStore4 implements IArticleStore {
	private HashTable table;
	private VerketedList outOfStockList;
	private int size;

	public ArticleStore4(String string) throws IOException {
		this.table = new HashTable(16); // Anfangskapazität
		this.outOfStockList = new VerketedList();
		this.size = 0;
		fileReader(string);
	}

	public void fileReader(String filename) throws IOException {
		File file = new File(filename);
		if (!file.exists()) {
			throw new IOException("Fichier introuvable : " + filename);
		}
		try (BufferedReader br = new BufferedReader(new FileReader(file))) {
			String line;
			while ((line = br.readLine()) != null) {
				String[] parts = line.split("\t"); // Korrigiert von 'filename' zu 'line'
				if (parts.length != 3) {
					throw new IllegalArgumentException(
							"Die Zeile muss genau drei durch Tab getrennte Felder enthalten.");
				}
				String ean = parts[0].trim();
				int price = (int) (Double.parseDouble(parts[1].trim()) * 100);
				String title = parts[2].trim();
				try { 
					addArticle(ean, price, title);

				} catch (DuplicateArticleException e) {
					
					e.printStackTrace();

				}
			}
		}
	}

	public void addArticle(String ean, int price, String titel) throws DuplicateArticleException {
		String articleDescription = ean + "\t" + price / 100.0 + "\t" + titel; // Preis wird auf Euro umgerechnet

		Article article = new Article(articleDescription); 
		size++;
		table.add(article);
		
		if (article.getStock() == 0) {
			outOfStockList.add(article); // Hinzufügen zur Liste der Artikel mit Bestand 0
		}
	}

	public void removeArticle(String ean) throws ArticleNotFoundException {
		Article article = table.remove(ean);
		if (article == null) {
			throw new ArticleNotFoundException("Artikel mit EAN " + ean + " nicht gefunden.");
		}
		size--;
		if (article.getStock() == 0) {
			outOfStockList.remove(article); // Entfernen aus der Liste der Artikel mit Bestand 0
		}
	}
	
	public void updateStock(Article article, int newStock) throws DuplicateArticleException {
	    if (table.contains(article)) {
	        table.remove(article.getEAN());
	    }
	    article.setBestand(newStock);
	    table.add(article);  // Artikel erneut einfügen

	    // Verwaltung der Out-of-Stock-Liste
	    if (newStock == 0) {
	    	outOfStockList.add(article);
	    	} else {
	    		outOfStockList.remove(article);
	    }
	}


	public void changeStock(String ean, int by) throws NegativeException, ArticleNotFoundException {
	    Article article = table.get(ean);  // Artikel suchen
	    if (article == null) {
	        throw new ArticleNotFoundException("Artikel mit EAN " + ean + " nicht gefunden.");
	    }

	    int newStock = article.getStock() + by;
	    if (newStock < 0) {
	        throw new NegativeException("Bestand kann nicht negativ werden.");
	    }

	    try {
	        updateStock(article, newStock);
	    } catch (DuplicateArticleException e) {
	        e.printStackTrace();
	    }
	}



	@Override
	public IArticle getArticle(String ean) {
		return table.get(ean);
	}

	@Override
	public int size() {
		return size;
	}

	@Override
	public java.util.Iterator<IArticle> articlesOutOfStock2() {
		return outOfStockList.iterator();
	}

	public IArticle getArticleAtHashPosition(int i) {
		return table.getAtHashPosition(i);
	}

	public String getTitle(String gtin) {
		Article article = table.get(gtin);
		return (article != null) ? article.getTitle() : null;
	}

	@Override
	public String toString() {
	    StringBuilder sb = new StringBuilder();
	    sb.append("HashTable Representation:\n");

	    for (int i = 0; i < table.size(); i++) {
	        IArticle article = table.getAtHashPosition(i); // Annahme: Methode `getAtHashPosition` existiert.
	        if (article == null) {
	            sb.append("[").append(i).append("]: Leer\n");
	        } else {
	            String ean = article.getEAN();
	            int hashedIndex = table.hashcode(ean); // Annahme: `hash()` ist die Hash-Funktion der Tabelle.
	            if (hashedIndex == i) {
	                sb.append("[").append(i).append("]: ").append(article).append(")\n");
	            } else {
	                sb.append("[").append(i).append("]: ").append(article).append(hashedIndex).append(")\n");
	            }
	        }
	    }
	    return sb.toString();
	}















}