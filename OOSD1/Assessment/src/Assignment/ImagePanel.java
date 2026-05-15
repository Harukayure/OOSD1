package Assignment;

/*
    Swing imports.

    Needed because this class extends JPanel.

    JPanel is the base GUI container used throughout
    the entire project.

    Relationship:
    ImagePanel IS-A JPanel.
*/
import javax.swing.*;

/*
    AWT imports.

    Needed for:
    - Graphics
    - Image
    - BorderLayout

    Graphics is especially important here because
    this class manually draws an image onto the panel.
*/
import java.awt.*;

/*
    ImagePanel is a CUSTOM GUI COMPONENT.

    It extends JPanel which means:

    ImagePanel IS-A JPanel.

    The purpose of this class is to create a panel
    capable of displaying a background image.

    Normal JPanel cannot automatically display
    scalable background images.

    So this custom class was created.

    Relationship to other classes:
    This class is later used inside ShopGUI.java.

    Specifically:
    buildLeftPanel()

    where the information panel background image
    is displayed.
*/
public class ImagePanel extends JPanel {

    /*
        Stores the actual background image object.

        Type:
        Image

        This image later gets drawn manually
        using paintComponent().

        Example image path:
        assets/backgrounds/infoBackground.png
    */
    private Image backgroundImage;

    /*
        CONSTRUCTOR

        Runs whenever a new ImagePanel is created.

        Example later inside ShopGUI:

        new ImagePanel(
            "assets/backgrounds/infoBackground.png"
        )

        The constructor receives the image file path.
    */
    public ImagePanel(String imagePath) {

        /*
            ImageIcon is being used to load the image file.

            .getImage()

            extracts the actual Image object from ImageIcon.

            This image is then stored into:
            backgroundImage

            Relationship:
            ShopGUI passes image path →
            ImagePanel loads image.
        */
        backgroundImage = new ImageIcon(imagePath).getImage();

        /*
            BorderLayout allows components to later be added
            on TOP of the background image.

            This is important because ShopGUI later adds:
            - JTextArea
            - JScrollPane

            onto this ImagePanel.

            Without a layout manager,
            component positioning would be difficult.
        */
        setLayout(new BorderLayout());
    }

    /*
        paintComponent()

        This is one of the MOST important methods
        in custom Swing drawing.

        paintComponent() is automatically called whenever:
        - the panel appears
        - the window refreshes
        - repaint() happens
        - resizing happens

        Its purpose here:
        draw the background image manually.
    */
    @Override
    protected void paintComponent(Graphics g) {

        /*
            VERY IMPORTANT:

            Calls the original JPanel paintComponent() first.

            This clears old drawings properly
            before drawing new graphics.

            Without this:
            graphical glitches can happen.
        */
        super.paintComponent(g);

        /*
            drawImage() manually draws the image.

            Parameters:
            - image object
            - x position
            - y position
            - width
            - height
            - observer

            getWidth() and getHeight() make the image
            automatically scale to fit panel size.

            This allows responsive resizing.

            "this" acts as the image observer.

            Result:
            background image fills entire panel.
        */
        g.drawImage(
                backgroundImage,
                0,
                0,
                getWidth(),
                getHeight(),
                this
        );
    }
}