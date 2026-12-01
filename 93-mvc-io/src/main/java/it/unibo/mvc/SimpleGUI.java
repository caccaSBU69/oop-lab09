package it.unibo.mvc;

import javax.swing.JFrame;
import javax.swing.JTextField;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.JButton;

import java.awt.Dimension;
import java.awt.Toolkit;
import java.awt.BorderLayout;

/**
 * A very simple program using a graphical interface.
 *
 */
public final class SimpleGUI {

    private static final String TITLE = "I/O GUI for files";
    private static final int PROPORTION = 5;
    private final JFrame frame = new JFrame(TITLE);
    private final SimpleController controller = new SimpleController();
 
    /**
     * Constructor that prepare the view.
     */
    public SimpleGUI() {
        final JPanel canvas = new JPanel();
        canvas.setLayout(new BorderLayout());
        frame.setContentPane(canvas);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        final JTextField header = new JTextField("Ciao bello");
        header.setEditable(false);
        canvas.add(header, BorderLayout.NORTH);
        final JTextArea textArea = new JTextArea();
        canvas.add(textArea, BorderLayout.CENTER);
        final JPanel canvasForButton = new JPanel();
        canvasForButton.setLayout(new BorderLayout());
        canvas.add(canvasForButton, BorderLayout.SOUTH);
        final JButton printButton = new JButton();
        canvasForButton.add(printButton, BorderLayout.WEST);
        final JButton printHystoryButton = new JButton();
        canvasForButton.add(printHystoryButton, BorderLayout.EAST);
    }

    /**
     * Create a new SimpleGUI and show it whit display.
     */
    public void main() {
        new SimpleGUI().display();
    }

    private void display() {
        /*
         * Make the frame one fifth the resolution of the screen. This very method is
         * enough for a single screen setup. In case of multiple monitors, the
         * primary is selected. In order to deal coherently with multimonitor
         * setups, other facilities exist (see the Java documentation about this
         * issue). It is MUCH better than manually specify the size of a window
         * in pixel: it takes into account the current resolution.
         */
        final Dimension screen = Toolkit.getDefaultToolkit().getScreenSize();
        final int sw = (int) screen.getWidth();
        final int sh = (int) screen.getHeight();
        frame.setSize(sw / PROPORTION, sh / PROPORTION);
        /*
         * Instead of appearing at (0,0), upper left corner of the screen, this
         * flag makes the OS window manager take care of the default positioning
         * on screen. Results may vary, but it is generally the best choice.
         */
        frame.setLocationByPlatform(true);
        /*
         * Resize the frame to minimum size
         */
        frame.pack();
        /*
         * OK, ready to push the frame onscreen
         */
        frame.setVisible(true);
    }
}
