package de.ostfalia.algodat.ws24.base;

/**
 * Interface for Article Stores with linear storage
 * 
 * @author J. Weimar
 * @since WS 2024/25
 */
public interface ILinearStore extends IArticleStore {
    /**
     * liefert die Position, an der (in dem nach EANs sortierten Feld) der Artikel
     * mit EAN gespeichert ist.
     * 
     * @param ean
     * @return position in the array
     */
    public int getStoragePositionOf(String ean);

    /**
     * liefert den Artikel, der an der Position i gespeichert ist, oder null, wenn
     * es keinen solchen Artikel an dieser Position gibt.
     * 
     * @param i Position (0...size-1)
     * @return Article stored there
     */
    public IArticle articleAtPosition(int i);
}
