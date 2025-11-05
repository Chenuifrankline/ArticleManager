package de.ostfalia.algodat.ws24;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;

import de.ostfalia.algodat.ws24.base.IArticle;
import de.ostfalia.algodat.ws24.base.IArticleStore;
import de.ostfalia.algodat.ws24.exceptions.ArticleNotFoundException;
import de.ostfalia.algodat.ws24.exceptions.DuplicateArticleException;

public class ArticleStore5 implements IArticleStore {

    private final Map<String, Article> articlesTabel;
    private final TreeSet<String> outOfStockArticles;
    private int size;

    public ArticleStore5(String filePath) throws IOException {
        articlesTabel = new HashMap<>();
        outOfStockArticles = new TreeSet<>();
        size = 0;
        fileReader(filePath);
    }

    private void fileReader(String filePath) throws IOException {
        File file = new File(filePath);
        if (!file.exists()) {
            throw new IOException("File not found: " + filePath);
        }
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split("\t");
                if (parts.length != 3) {
                    throw new IllegalArgumentException("Each line must have exactly three tab-separated fields.");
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

 

    @Override
    public Article getArticle(String ean) {
        return  articlesTabel.get(ean);

    }
    @Override
    public int size() {
        return size;
    }

    @Override
    public void addArticle(String ean, int price, String titel) throws DuplicateArticleException {
		String articleDescription = ean + "\t" + price / 100.0 + "\t" + titel; // Preis wird auf Euro umgerechnet

        if (articlesTabel.containsKey(ean)) {
            throw new DuplicateArticleException("Article with EAN " + ean + " already exists.");
        }
        Article article = new Article(articleDescription);
        size++;
        articlesTabel.put(ean, article);
        if (article.getStock() == 0) {
        outOfStockArticles.add(ean);
        }
    }

    @Override
    public void removeArticle(String ean) throws ArticleNotFoundException {
        Article article = articlesTabel.remove(ean);
        if (article == null) {
            throw new ArticleNotFoundException("Article with EAN " + ean + " not found.");
        }
        size--;
        if (article.getStock() == 0) {
        outOfStockArticles.remove(article);
       
    }
    }

    public void updateStock(Article article, int newStock) {
    	 if (articlesTabel.containsValue(article)) {
    		 articlesTabel.remove(article.getEAN());
    	 }
    	 article.setBestand(newStock);
    	 articlesTabel.put(null, article);
    	 if (newStock == 0) {
            outOfStockArticles.add(article.getEAN());
    	 } else {
            outOfStockArticles.remove(article.getEAN());
        }
        
    }

    @Override
    public void changeStock(String ean, int by) {
        Article article = articlesTabel.get(ean);
        if (article == null) {
            throw new IllegalArgumentException("Article with EAN " + ean + " not found.");
        }
        int newStock = article.getStock() + by;
        if (newStock < 0) {
            throw new IllegalArgumentException("Stock cannot be negative.");
        }
        updateStock(article, newStock);
    }

//    @Override
//    public java.util.Iterator<IArticle> articlesOutOfStock2() {
//        return outOfStockArticles.iterator();
//    }

    @Override
    public List<String> searchArticlesWith(String search) {
        List<String> matchingEans = new ArrayList<>();
        for (Article article : articlesTabel.values()) {
            if (article.getTitle().contains(search)) {
                matchingEans.add(article.getEAN());
            }
        }
        return matchingEans;
    }

    public String getTitle(String ean) {
        Article article = articlesTabel.get(ean);
        return (article != null) ? article.getTitle() : null;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Articles in the store:\n");
        for (Map.Entry<String, Article> entry : articlesTabel.entrySet()) {
            sb.append("EAN: ").append(entry.getKey()).append(", Title: ").append(entry.getValue().getTitle()).append(", Stock: ").append(entry.getValue().getStock()).append("\n");
        }
        return sb.toString();
    }
}