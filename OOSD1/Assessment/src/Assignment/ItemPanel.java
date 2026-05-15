package Assignment;

/*
    Swing imports.

    These provide all the GUI components used here:
    - JPanel
    - JLabel
    - JButton
    etc.

    ItemPanel is one of the MOST important GUI classes
    because every inventory item displayed on screen
    is one ItemPanel object.
*/
import javax.swing.*;

/*
    AWT imports.

    Used for:
    - layouts
    - colours
    - fonts
    - dimensions
    etc.
*/
import java.awt.*;

/*
    Mouse event imports.

    These are used for hover effects and clicks.

    Example later:
    - mouseEntered
    - mouseExited
    - mouseClicked

    These allow ItemPanel to communicate
    with ShopGUI when the user hovers over items.
*/
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/*
    ItemPanel is a CUSTOM GUI COMPONENT.

    It extends JPanel which means:

    ItemPanel IS-A JPanel.

    Each ItemPanel visually represents ONE StockItem.

    Example:
    - one tyre panel
    - one battery panel
    - one bumper panel

    ShopGUI later creates MANY ItemPanels
    and places them inside the inventory grid.
*/
public class ItemPanel extends JPanel {

    /*
        Reference to the StockItem object
        this panel represents.

        Relationship:
        ItemPanel = GUI
        StockItem = data/business logic

        This connection allows the GUI
        to display item information.
    */
    private StockItem item;

    /*
        Reference to the parent ShopGUI.

        This allows ItemPanel to communicate BACK
        to the main GUI window.

        Example:
        parentGUI.updateInfoPanel(item);

        Without this reference,
        ItemPanel could not update
        the left-side information display.
    */
    private ShopGUI parentGUI;

    /*
        JLabel intended for item image display.

        Originally linked to image system.

        Could later display:
        tyre images,
        battery images,
        etc.
    */
    private JLabel imageLabel;

    /*
        Displays item name.

        Example:
        "Sport Tyre"

        Data comes from:
        item.getStockName()
    */
    private JLabel itemNameLabel;

    /*
        Displays current stock quantity.

        Example:
        "IN STOCK: 25"

        Data comes from:
        item.getQuantity()
    */
    private JLabel stockLabel;

    /*
        Displays temporary selected quantity.

        Example:
        "QTY: 4"

        This is NOT actual stock quantity.

        It only tracks what the user plans
        to buy/sell.
    */
    private JLabel selectedQuantityLabel;

    /*
        Button to increase selected quantity.
    */
    private JButton upButton;

    /*
        Button to decrease selected quantity.
    */
    private JButton downButton;

    /*
        Button that opens EditItemGUI.

        Relationship:
        ItemPanel → EditItemGUI
    */
    private JButton editButton;

    /*
        Temporary quantity selected by user.

        IMPORTANT:
        This is NOT actual inventory stock.

        Real inventory stock exists inside:
        StockItem.quantity

        This variable only stores temporary
        user selection before BUY/SELL is pressed.
    */
    private int selectedQuantity = 0;

    /*
        this constructor:

        Runs whenever ShopGUI creates
        a new ItemPanel.

        Example inside ShopGUI:

        new ItemPanel(item, this)

        Parameters:
        - StockItem object
        - parent ShopGUI reference
    */
    public ItemPanel(StockItem item, ShopGUI parentGUI) {

        /*
            Stores incoming StockItem reference.
        */
        this.item = item;

        /*
            Stores parent ShopGUI reference.
        */
        this.parentGUI = parentGUI;

        /*
            Configures main panel appearance.
        */
        setupPanel();

        /*
            Builds all GUI sections.
        */
        buildGUI();

        /*
            Registers hover/click mouse events.
        */
        registerHoverEvents();

        /*
            Updates displayed values.
        */
        refreshDisplay();
    }

    /*
        Configures the base ItemPanel itself.
    */
    private void setupPanel() {

        /*
            BorderLayout divides panel into:
            - NORTH
            - CENTER
            - SOUTH

            This structure is used later.
        */
        setLayout(new BorderLayout());

        /*
            Background colour.
        */
        setBackground(new Color(70, 50, 30));

        /*
            Creates visible border.

            Used later for hover highlight effects.
        */
        setBorder(BorderFactory.createLineBorder(
                new Color(20, 15, 10),
                3
        ));

        /*
            Preferred panel size.
        */
        setPreferredSize(new Dimension(220, 220));
    }

    /*
     BUILD GUI
         Divides ItemPanel into:
        - top section
        - center section
        - bottom section
    */
    private void buildGUI() {

        /*
            TOP:
            item name
        */
        JPanel topPanel = buildTopPanel();

        /*
            CENTER:
            image area
        */
        JPanel centerPanel = buildCenterPanel();

        /*
            BOTTOM:
            stock controls + edit button
        */
        JPanel bottomPanel = buildBottomPanel();

        /*
            Adds sections into BorderLayout positions.
        */
        add(topPanel, BorderLayout.NORTH);

        add(centerPanel, BorderLayout.CENTER);

        add(bottomPanel, BorderLayout.SOUTH);
    }

    /*
        TOP PANEL
        Displays item name.
    */
    private JPanel buildTopPanel() {

        JPanel topPanel = new JPanel();

        topPanel.setBackground(new Color(90, 65, 40));

        topPanel.setLayout(new BorderLayout());

        topPanel.setBorder(
                BorderFactory.createEmptyBorder(3, 5, 3, 5)
        );

        /*
            Creates label using StockItem data.

            Relationship:
            GUI pulls information from StockItem.
        */
        itemNameLabel = new JLabel(item.getStockName());

        itemNameLabel.setForeground(new Color(240, 220, 180));

        itemNameLabel.setFont(new Font(
                "Monospaced",
                Font.BOLD,
                14
        ));

        /*
            Centers text horizontally.
        */
        itemNameLabel.setHorizontalAlignment(SwingConstants.CENTER);

        /*
            Adds label into panel.
        */
        topPanel.add(itemNameLabel, BorderLayout.CENTER);

        return topPanel;
    }

    /*
        This was Intended to be an image display section.
    */
    private JPanel buildCenterPanel() {

        JPanel centerPanel = new JPanel();

        centerPanel.setBackground(new Color(70, 50, 30));

        /*
            GridBagLayout allows centered positioning.
        */
        centerPanel.setLayout(new GridBagLayout());

        /*
            Image label where item images could appear.
        */
        imageLabel = new JLabel();

        imageLabel.setHorizontalAlignment(SwingConstants.CENTER);

        /*
            Adds image label into center panel.
        */
        centerPanel.add(imageLabel);

        return centerPanel;
    }

    /*
        BOTTOM PANEL

        Contains:
        - stock display
        - quantity controls
        - edit button
    */
    private JPanel buildBottomPanel() {

        JPanel bottomPanel = new JPanel();

        bottomPanel.setBackground(new Color(90, 65, 40));

        /*
            GridLayout:
            3 rows
            1 column

            Divides bottom area vertically.
        */
        bottomPanel.setLayout(new GridLayout(3, 1));

        /*
            STOCK LABEL

            Displays actual stock quantity.
        */

        stockLabel = new JLabel();

        stockLabel.setForeground(Color.WHITE);

        stockLabel.setFont(new Font(
                "Monospaced",
                Font.BOLD,
                12
        ));

        stockLabel.setHorizontalAlignment(SwingConstants.CENTER);

        /*
           QUANTITY CONTROLS

          Allows user to choose temporary
            buy/sell quantity.
        */

        JPanel quantityPanel = new JPanel();

        quantityPanel.setBackground(new Color(90, 65, 40));

        /*
            Label showing selected quantity.
        */
        selectedQuantityLabel = new JLabel();

        selectedQuantityLabel.setForeground(
                new Color(255, 240, 180)
        );

        selectedQuantityLabel.setFont(new Font(
                "Monospaced",
                Font.BOLD,
                12
        ));

        /*
            Arrow buttons.
        */
        upButton = new JButton("↑");

        downButton = new JButton("↓");

        /*
            Helper styling method.
        */
        styleArrowButton(upButton);

        styleArrowButton(downButton);

        /*
            ACTION LISTENERS

            Connect button presses to methods.
        */

        upButton.addActionListener(e -> increaseQuantity());

        downButton.addActionListener(e -> decreaseQuantity());

        /*
            Adding components into quantity panel.
        */
        quantityPanel.add(selectedQuantityLabel);

        quantityPanel.add(upButton);

        quantityPanel.add(downButton);

        /*
            EDIT BUTTON SECTION

            Opens second GUI page.
        */

        JPanel editPanel = new JPanel();

        editPanel.setBackground(new Color(90, 65, 40));

        editButton = new JButton("EDIT");

        editButton.setFont(new Font(
                "Monospaced",
                Font.BOLD,
                11
        ));

        editButton.setFocusPainted(false);

        editButton.setMargin(new Insets(2, 8, 2, 8));

        editButton.setBackground(new Color(130, 90, 50));

        editButton.setForeground(Color.WHITE);

        /*
            Opens EditItemGUI.

            Relationship:
            ItemPanel → EditItemGUI

            Passes:
            - current StockItem
            - parent ShopGUI reference

            This allows EditItemGUI to:
            - edit item data
            - refresh ShopGUI afterwards
        */
        editButton.addActionListener(e ->
                new EditItemGUI(item, parentGUI)
        );

        editPanel.add(editButton);

        /*
            Adding sections into bottom panel.
        */
        bottomPanel.add(stockLabel);

        bottomPanel.add(quantityPanel);

        bottomPanel.add(editPanel);

        return bottomPanel;
    }

    /*  HOVER EVENTS

        Handles mouse interaction effects.

        VERY important for user experience.
    */
    private void registerHoverEvents() {

        /*
            MouseAdapter is used so we only override
            the mouse events we actually need.
        */
        MouseAdapter hoverListener = new MouseAdapter() {

            /*
                Triggered when mouse enters panel.
            */
            @Override
            public void mouseEntered(MouseEvent e) {

                /*
                    Changes border colour to highlight item.
                */
                setBorder(BorderFactory.createLineBorder(
                        new Color(255, 220, 120),
                        4
                ));

                /*
                    Updates LEFT information panel.

                    Relationship:
                    ItemPanel → ShopGUI
                */
                parentGUI.updateInfoPanel(item);
            }

            /*
                Triggered when mouse leaves panel.
            */
            @Override
            public void mouseExited(MouseEvent e) {

                /*
                    Restores original border.
                */
                setBorder(BorderFactory.createLineBorder(
                        new Color(20, 15, 10),
                        3
                ));
            }

            /*
                Triggered when panel is clicked.
            */
            @Override
            public void mouseClicked(MouseEvent e) {

                /*
                    Also updates info panel on click.
                */
                parentGUI.updateInfoPanel(item);
            }
        };

        /*
            Registering same hover listener
            onto multiple components.

            This makes entire ItemPanel interactive,
            not just one small area.
        */
        addMouseListener(hoverListener);

        imageLabel.addMouseListener(hoverListener);

        itemNameLabel.addMouseListener(hoverListener);

        stockLabel.addMouseListener(hoverListener);

        selectedQuantityLabel.addMouseListener(hoverListener);
    }

    /*
        INCREASE QUANTITY

        Increases temporary selected quantity.
    */
    private void increaseQuantity() {

        /*
            Prevents quantity exceeding 100.
        */
        if (selectedQuantity < 100) {

            selectedQuantity++;

            /*
                Refreshes displayed values.
            */
            refreshDisplay();
        }
    }

    /*
        DECREASE QUANTITY

        Decreases temporary selected quantity.
    */
    private void decreaseQuantity() {

        /*
            Prevents negative quantity.
        */
        if (selectedQuantity > 0) {

            selectedQuantity--;

            refreshDisplay();
        }
    }

    /*
        REFRESH DISPLAY

        Updates all visual text labels.

        This method synchronizes GUI visuals
        with underlying data.
    */
    private void refreshDisplay() {

        /*
            Updates stock label using StockItem data.
        */
        stockLabel.setText(
                "IN STOCK: " + item.getQuantity()
        );

        /*
            Updates selected quantity label.
        */
        selectedQuantityLabel.setText(
                "QTY: " + selectedQuantity
        );

        /*
            Updates item name.
        */
        itemNameLabel.setText(item.getStockName());

        /*
            Forces GUI repaint/update.
        */
        repaint();

        revalidate();
    }

    /*
        RESET QUANTITY

        Resets temporary selected quantity to 0.

        Called after:
        - buying
        - selling
    */
    public void resetQuantity() {

        selectedQuantity = 0;

        refreshDisplay();
    }

    /*GETTERS

        These allow other classes to safely
        access ItemPanel data.
    */

    /*
        Used mainly by ShopGUI.

        Example:
        panel.getSelectedQuantity()
    */
    public int getSelectedQuantity() {

        return selectedQuantity;
    }

    /*
        Returns connected StockItem object.

        Used heavily by ShopGUI.
    */
    public StockItem getItem() {

        return item;
    }

    /*
        BUTTON STYLING HELPER

        Reusable styling method.

        Prevents duplicated button styling code.
    */
    private void styleArrowButton(JButton button) {

        button.setPreferredSize(new Dimension(32, 24));

        button.setFont(new Font(
                "Monospaced",
                Font.BOLD,
                10
        ));

        button.setMargin(new Insets(0, 0, 0, 0));

        button.setFocusPainted(false);

        button.setBackground(new Color(140, 100, 60));

        button.setForeground(Color.WHITE);
    }
}