package de.ostfalia.algodat.ws24;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

import de.ostfalia.algodat.ws24.base.ILinearStore;
import de.ostfalia.algodat.ws24.exceptions.NegativeException;

public class ArticleStore2 implements ILinearStore {
	private Article[] articles;
	private int size;

	public ArticleStore2(String filePath) throws IOException {
		articles = new Article[100];
		readFile(filePath);
		Sort s = new Sort();
		s.quickSort(articles, 0, size - 1); // Sort articles by EAN after loading
	}

	private void readFile(String filePath) throws IOException {
		// Vor der Schleife
		System.out.println("Starting to read file: " + filePath);

		try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
			String line;
			while ((line = br.readLine()) != null) {
				System.out.println("Read line: " + line); // Debugging-Ausgabe
				if (!line.trim().isEmpty()) {
					Article article = new Article(line);
					addArticle(article);
				}
			}
		}
		System.out.println("Number of articles loaded: " + size);
	}

	private void addArticle(Article article) {
		if (size >= articles.length * 0.9) {
			expandArray();
		}
		int i = 0;
		while (articles[i] != null) {
			i++;
		}
		articles[i] = article;
		size++;
	}

	public void expandArray() {
		Article[] newArticles = new Article[2 * articles.length];
		int i = 0;
		while (articles[i] != null) {
			newArticles[i] = articles[i];
			i++;
		}

		this.articles = newArticles;
	}

	private int binarySearch(String ean) {
		int left = 0;
		int right = size - 1;
		while (left <= right) {
			int mid = (right + left) / 2;
			int cmp = compareEAN(articles[mid].getEAN(), ean);
			if (cmp == 0) {
				return mid;
			} else if (cmp < 0) {
				left = mid + 1;
			} else {
				right = mid - 1;
			}
		}
		return -1;
	}

	@Override
	public int size() {
		return size;
	}

	@Override
	public Article getArticle(String ean) {
		int pos = binarySearch(ean);
		return pos >= 0 ? articles[pos] : null;
	}

	@Override
	public int getStoragePositionOf(String ean) {
		return binarySearch(ean);
	}

	@Override
	public Article articleAtPosition(int i) {
		if (i >= 0 && i < size) {
			return articles[i];
		}
		return null;
	}

	public int compareEAN(String string, String ean) {
		// Check for null values to avoid NullPointerException
		if (string == null && ean == null) {
			return 0; // Both are null, considered equal
		}
		if (string == null) {
			return -1; // Null is less than any non-null
		}
		if (ean == null) {
			return 1; // Any non-null is greater than null
		}

		// Compare the EANs
		String ean1 = string;
		String ean2 = ean;

		// Using String's compareTo method to compare EANs
		return ean1.compareTo(ean2);

	}

	public int getStock(String ean) {
		Article article = getArticle(ean);
		if (article != null) {
			return article.getStock();
		} else {
			return 0; // or handle as appropriate (e.g., throw an exception if item is not found)
		}
	}

	public void changeStock(String ean, int by) throws NegativeException {
		Article article = getArticle(ean);
		if (article != null) {
			int newStock = article.getStock() + by;
			if (newStock < 0) {
				throw new NegativeException("Stock change results in negative quantity for EAN: " + ean);
			}
			article.setBestand(newStock);
		} else {
			System.out.println("Article not found for EAN: " + ean);
		}

	}

	public String eanAtPosition(int i) {
		if (i >= 0 && i < size) {
			return articles[i].getEAN();
		} else {
			return null; // Or throw an exception if position is out of range
		}

	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		for (Article article : articles) {
			sb.append(article.toString()).append("\n");
		}
		return sb.toString();
	}
}