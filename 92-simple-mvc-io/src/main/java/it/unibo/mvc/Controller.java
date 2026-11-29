package it.unibo.mvc;

import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;

/**
 * Application controller. Performs the I/O.
 */
public final class Controller {

    private File currentFile;

    /**
     * Empty constructor.
     */
    public Controller() {
        setFile(new File(getPath()));
    }

    /**
     * Gets the current file.
     *
     * @return the file to be used for I/O operations
     */
    public File getFile() {
        return currentFile;
    }

    /**
     * Sets the current file.
     *
     * @param file the file to be used for I/O operations
     */
    public void setFile(final File file) {
        this.currentFile = file;
    }

    /**
     * Gets the path of the file.
     *
     * @return path of the file to be used for I/O operations
     */
    public String getPath() {
        return System.getProperty("user.home")
            + File.separator
            + "output.txt";
    }

    /**
     * Writes the given text to the current file.
     *
     * @param text the text to be written to the file
     * @throws IOException if an I/O error occurs
     */
    public void write(final String text) throws IOException {
        try (OutputStream out = new BufferedOutputStream(new FileOutputStream(getFile()))) {
            out.write(text.getBytes(StandardCharsets.UTF_8));
        }
    }
}
