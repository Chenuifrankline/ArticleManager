package de.ostfalia.algodat.ws24;

import de.ostfalia.algodat.ws24.base.IArticle;

public class Sort {


	    // Die quickSort-Methode für eine Liste von Articles
	    public static void quickSort(Article[] articles, int low, int high) {
	        if (low < high) {
	            int pi = partition(articles, low, high);  // Finde den Pivot
	            quickSort(articles, low, pi - 1);  // Rekursion auf die linke Seite
	            quickSort(articles, pi + 1, high); // Rekursion auf die rechte Seite
	        }
	    }

	    // Die Partition-Methode, die ein Array von Articles anhand der EAN sortiert
	    private static int partition(Article[] articles, int low, int high) {
	        String pivot = articles[high].getEAN();  // EAN des letzten Artikels
	        int i = low - 1;

	        for (int j = low; j < high; j++) {
	            if (articles[j].getEAN().compareTo(pivot) <= 0) {  // Vergleich der EANs
	                i++;
	                // Tausche articles[i] und articles[j]
	                Article temp = articles[i];
	                articles[i] = articles[j];
	                articles[j] = temp;
	            }
	        }

	        // Tausche articles[i + 1] mit dem Pivot-Element (articles[high])
	        Article temp = articles[i + 1];
	        articles[i + 1] = articles[high];
	        articles[high] = temp;

	        return i + 1; // Rückgabe des Pivots
	    }
	}
