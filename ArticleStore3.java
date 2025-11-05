package de.ostfalia.algodat.ws24;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException; 
import java.util.Iterator;

import de.ostfalia.algodat.ws24.base.IArticle;
import de.ostfalia.algodat.ws24.base.IArticleStore;
import de.ostfalia.algodat.ws24.exceptions.ArticleNotFoundException;
import de.ostfalia.algodat.ws24.exceptions.DuplicateArticleException;
import de.ostfalia.algodat.ws24.exceptions.NegativeException;

public class ArticleStore3 implements IArticleStore {
	private TreeNode root;
	private VerketedList stock;
	int size;

	public ArticleStore3(String string) throws IOException {
		root = null;
		stock = new VerketedList();
		size = 0;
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

		Article newArticle = new Article(articleDescription);
		if (findArticleInTree(ean) != null) {
			size++;

			throw new DuplicateArticleException("Artikel mit dieser EAN existiert bereits.");

		}
		root = addRecursive(root, newArticle);
		size++;

	}

	private TreeNode addRecursive(TreeNode current, Article aticle) {
		if (current == null) {
			return new TreeNode(aticle);
		}

		if (aticle.getEAN().compareTo(current.article.getEAN()) < 0) {
			current.left = addRecursive(current.left, aticle);

		} else if (aticle.getEAN().compareTo(current.article.getEAN()) > 0) {
			current.right = addRecursive(current.right, aticle);
		} else {
			// value already exists
			return current;
		}

		return current;
	}

	public Article findArticleInTree(String ean) {

		return findArticleInTreeRecusive(root, ean);

	}

	public Article findArticleInTreeRecusive(TreeNode current, String ean) {

		if (current == null) {
			return null;
		}
		if (ean.equals(current.article.getEAN())) {
			return current.article;
		} else {
			if (ean.compareTo(current.article.getEAN()) < 0) {
				return findArticleInTreeRecusive(current.left, ean);
			} else {
				return findArticleInTreeRecusive(current.right, ean);

			}
		}

	}

	public void updateStock(Article article, int newStock) {
		if (article != null) {
			if (article.getStock() == 0 && newStock > 0) {
				stock.remove(article);
			} else if (article.getStock() > 0 && newStock == 0) {
				stock.add(article);
			}
			article.setBestand(newStock);
		}

	}

	public void changeStock(String ean, int by) throws NegativeException, ArticleNotFoundException {
		Article article = findArticleInTree(ean); // Suchen des Artikels
		if (article == null) {
			throw new ArticleNotFoundException("Artikel mit EAN " + ean + " nicht gefunden.");
		}

		// Berechnung des neuen Bestands
		int newStock = article.getStock() + by;

		// Überprüfung, ob der neue Bestand negativ ist
		if (newStock < 0) {
			throw new NegativeException("Bestand kann nicht negativ werden.");
		}

		// Wenn alles in Ordnung ist, den neuen Bestand setzen
		updateStock(article, newStock);
	}

	public int maxDepth(TreeNode node) {
		if (node == null) {
			return 0;
		} else {
			int left = maxDepth(node.left);
			int right = maxDepth(node.right);
			return Math.max(left, right) + 1;

		}
	}

	public int getMaxDepth() {
		return maxDepth(root);
	}


	public Iterator<IArticle> articlesOutOfStock2() {
		return stock.iterator();

	}
	public String getTitle(String gtin) {
		Article article = findArticleInTree(gtin);
		return (article != null) ? article.getTitle() : null; // Den Titel zurückgeben oder null, wenn nicht vorhanden
	}

	@Override
	public IArticle getArticle(String ean) {
		return findArticleInTree(ean); // Den Artikel im Baum suchen und zurückgeben (oder null, wenn nicht vorhanden)
	}

	@Override
	public int size() {
		// TODO Auto-generated method stub
		return size;
	}

	public String toString() {
	    StringBuilder sb = new StringBuilder();
	    appendArticles(sb, root);  // Methode zum Rekursiven Durchlaufen des Baumes
	    return sb.toString();
	}

	private void appendArticles(StringBuilder sb, TreeNode node) {
	    if (node == null) {
	        return;
	    }
	    // Artikel in den StringBuilder anhängen
	    sb.append(node.article.toString()).append("\n");

	    // Rekursiv für linke und rechte Teilbäume
	    appendArticles(sb, node.left);
	    appendArticles(sb, node.right);
	}
}