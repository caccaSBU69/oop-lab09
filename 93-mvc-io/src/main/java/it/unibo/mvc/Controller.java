package it.unibo.mvc;

import java.util.List;

/**
 * This interface represents a controller in the MVC pattern,
 * responsible for managing the flow of data between the model and the view.
 */
public interface Controller {

    /**
     * Retrieves the current text managed by the controller.
     *
     * @return the current text
     */
    String getText();

    /**
     * Sets the text managed by the controller.
     *
     * @param text the new text
     */
    void setText(String text);

    /**
     * Retrieves the history of texts managed by the controller.
     *
     * @return a list of historical texts
     */
    List<String> getHistory();

    /**
     * Prints the current text to the console.
     *
     * @throws IllegalStateException if the current text is unset
     */
    void printCurrentText();
}
