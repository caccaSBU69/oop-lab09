package it.unibo.mvc;

import java.io.File;
/**
 * Application controller. Performs the I/O.
 */
public class Controller {
    
    private File currentFile;
    /*
    * Empty constructor
    */
    public Controller() {
        final String path = getPath();
        currentFile = new File(path);
    }

    public File getFile() {
        return currentFile;
    }
    /*
    * @return 
    */
    public String getPath() {
        return System.getProperty("user.home")
        + File.separator
        + File.class.getSimpleName() + ".txt";
    }
}
