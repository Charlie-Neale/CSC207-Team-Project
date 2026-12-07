package view;

import java.awt.Color;
import java.awt.Component;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;

/**
 * Abstract base view using the Template Method pattern to standardize
 * layout, background color, and header setup across screens.
 */
public abstract class BaseView extends JPanel {

    protected static final Color BG_BLUE = Color.decode("#111B7C");
    protected static final Color FIELD_BLUE = Color.decode("#3048B6");
    protected static final Color TEXT_WHITE = Color.decode("#F9EFE7");

    /**
     * Template method to initialize a view
     */
    protected final void setUpDisplay() {
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        this.setBackground(BG_BLUE);
        this.addHeader();
        this.addContent();
    }

    /**
     * Adding the default logo header, subclasses may override this if they need a custom layout.
     */
    protected void addHeader() {
        final ImageIcon familyFeudLogo = new ImageIcon("src/assets/logo.png");
        final JLabel title = new JLabel(familyFeudLogo);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        this.add(Box.createVerticalStrut(20));
        this.add(title);
        this.add(Box.createVerticalStrut(20));
    }

    /**
     * Primitive step implemented by each subclass to add its specific UI components.
     */
    protected abstract void addContent();
}
