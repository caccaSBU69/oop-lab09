package it.unibo.mvc;

import java.util.List;
import java.util.ArrayList;
import java.util.Objects;

/**
 * A simple implementation of the {@link Controller} interface.
 */
public final class SimpleController implements Controller {

    private String currentText;
    private final List<String> history;

    /**
     * Constructs a new SimpleController with an empty history.
     */
    public SimpleController() {
        this.history = new ArrayList<>();
    }

    @Override
    public void setText(final String text) {
        currentText = Objects.requireNonNull(text);
    }

    @Override
    public String getText() {
        return currentText;
    }

    @Override
    public List<String> getHistory() {
        return List.copyOf(history);
    }

    @Override
    public void printCurrentText() {
        if (currentText == null) {
            throw new IllegalStateException();
        }
        history.add(currentText);
        IO.println(currentText);
    }
}
