package it.unibo.mvc;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JTextArea;
import javax.swing.JPanel;

import java.awt.Toolkit;
import java.io.IOException;
import java.awt.Dimension;
import java.awt.BorderLayout;

/**
 * A very simple program using a graphical interface.
 */
public final class SimpleGUI {

    private static final String TITLE = "I/O GUI for files";
    private static final int PROPORTION = 5;
    private final JFrame frame = new JFrame(TITLE);
    private final Controller controller = new Controller();

    /**
     * Builds a new graphical interface.
     */
    public SimpleGUI() {
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        final JPanel canvas = new JPanel();
        final JTextArea readBox = new JTextArea();
        canvas.setLayout(new BorderLayout());
        canvas.add(readBox, BorderLayout.CENTER);
        final JButton writeButton = new JButton("Save");
        writeButton.addActionListener(e -> {
            try {
                controller.write(readBox.getText());
            } catch (final IOException ex) {
                JOptionPane.showMessageDialog(frame, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        canvas.add(writeButton, BorderLayout.SOUTH);
        frame.add(canvas, BorderLayout.CENTER);
    }

    /**
     * Starts the graphical interface.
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
