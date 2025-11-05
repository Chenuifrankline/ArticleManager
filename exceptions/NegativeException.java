package de.ostfalia.algodat.ws24.exceptions;

/**
 * @author J. Weimar
 * @since WS 2024/25
 *
 */
public class NegativeException extends Exception {
    private static final long serialVersionUID = 1L;

    /**
     * Konstruktor für den Fall, dass die standard Exception-Nachricht ausgegeben
     * werden soll.
     *
     */
    public NegativeException() { 
	super();
    }

    /**
     * Kontructor mit einer individuellen Exception-Nachricht
     *
     * @param message die Nachricht
     */
    public NegativeException(String message) {
	super(message);
    }
}
