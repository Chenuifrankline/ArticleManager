package de.ostfalia.algodat.ws24;

import java.util.Locale;
import java.util.Objects;
import de.ostfalia.algodat.ws24.base.IArticle;

public class Article implements IArticle {
	private String artikelnummer; // Global Trade Identification Number (EAN-13)
	private String title; // Artikelbezeichnung
	private int price; // Preis in Cent
	private int bestand; // Bestand (anfangs 0)

	// Konstruktor, der eine Zeile bekommt und die Werte setzt 
	public Article(String aBeschriebung) {    
		// Die Zeile wird basierend auf dem Tab-Symbol getrennt
		String[] parts = aBeschriebung.split("\t");
		if (parts.length != 3) {
			throw new IllegalArgumentException("Die Zeile muss genau drei durch Tab getrennte Felder enthalten.");
		}
		this.artikelnummer = parts[0].trim();
		this.price = (int)(Double.parseDouble(parts[1].trim()) * 100);
		this.title = parts[2].trim();
		this.bestand = 0;
	}
	

	public int getBe6stand() {
		return bestand;
	}


	// Rückgabe der EAN
	@Override
	public String getEAN() {
		return this.artikelnummer;
	}

	// Prüfung der Korrektheit der EAN
	@Override
	public boolean isEANCorrect() {
		artikelnummer ="7373504282108";
		if (this.artikelnummer == null || this.artikelnummer.length() != 13) {
			return false;
		}

		int checkDigit = Character.getNumericValue(artikelnummer.charAt(12));

		// Berechnung der Prüfziffer basierend auf den ersten 12 Ziffern
		int sum = 0;
		for (int i = 0; i < 12; i++) {
			int digit = Character.getNumericValue(artikelnummer.charAt(i));
			if (i % 2 == 0) {
				sum += digit * 1; // Ziffern an ungeraden Positionen
			} else {
				sum += digit * 3; // Ziffern an geraden Positionen
			}
		}

		// Berechnung der erwarteten Prüfziffer ..Prüfziffer auf den Bereich 0–9
		int calculatedCheckDigit = 10 - (sum % 10);
		if (calculatedCheckDigit == 10) {
			calculatedCheckDigit = 0;
		}

		// Rückgabe, ob die Prüfziffer korrekt ist
		return checkDigit == calculatedCheckDigit;
	}

	// Rückgabe des Artikeltitels
	@Override
	public String getTitle() {
		return this.title;
	}

	// Rückgabe des Preises in Cent
	@Override
	public int getPrice() {
		return this.price;
	}

	// Rückgabe des Bestands
	@Override
	public int getStock() {
		return this.bestand;
	}
	
	

	

	public void setBestand(int bestand) {
		this.bestand = bestand;
	}

	// Vergleich der Artikel basierend auf der EAN
	@Override
	public int compareTo(IArticle o) {
		return this.artikelnummer.compareTo(o.getEAN());
	}
 
	// Vergleich von zwei Artikeln auf Gleichheit basierend auf der EAN
	@Override
	public boolean equals(Object obj) {
		if(obj instanceof Article) {
			Article article = (Article) obj;
			return article.getEAN().equals(this.getEAN());
		}
		return false;
	}

	@Override
	public int hashCode() {
		return Objects.hash(artikelnummer);
	}

	// Ausgabe des Artikels als String
	@Override
	public String toString() {
		return String.format(Locale.ENGLISH, "%s\t%s\t%d\t€ %.2f", this.artikelnummer, this.title, this.bestand, this.price/100.0);
	}
}
