package de.ostfalia.algodat.ws24;
import de.ostfalia.algodat.ws24.base.IArticle;

import java.util.Comparator;

/**
 * A comparator class for comparing articles based on their EAN.
 */
public class ArticleComparator {
 
    
	    public static int compareEAN(IArticle article1, IArticle article2) {
	        // Check for null values to avoid NullPointerException
	        if (article1 == null && article2 == null) {
	            return 0; // Both are null, considered equal
	        }
	        if (article1 == null) {
	            return -1; // Null is less than any non-null
	        }
	        if (article2 == null) {
	            return 1; // Any non-null is greater than null
	        }
	        
	        // Compare the EANs
	        String ean1 = article1.getEAN();
	        String ean2 = article2.getEAN();

	        // Using String's compareTo method to compare EANs
	        return ean1.compareTo(ean2);
	    }
	}


