package Assignment;
// Swing is the main GUI library that we learned about that is used to make GUI based projects
import javax.swing.*;
// AWT is needed for dimensions, colours etc
import java.awt.*;
//This ArrayList is used to store objects dynamically, as all StockItem objects are stored inside on list
//Even the ItemPanel GUI objects are stored inside a list
//it's just a better way to handel/store multiple objects dynamically instead of hardcoding
import java.util.ArrayList;

/* ShopGUI is the main GUI window of this project, and is in an inharitance relationship with JFrame.
* Meaning, ShopGUI IS-A JFrame
* Literally the whole main GUI are done with this class, like building the inventory interface, shwoing items, handeling buy/sell actions,
* updating displays and connecting GUI with StockItem logic methods and etc.
* Making this, THE "main system" the users interact with*/
public class ShopGUI extends JFrame {

    /*This ArrayList stores ALL inventory items but more importantly,
    * as classes like "Tyre", "Battery, "NavSys" or "Bumper" all inherit from StockItem.java, they are all stored together
    * inside ONE list which can be used to call different classes for different tasks
    * this is made like this to cover and include Polymorphism */

    private ArrayList<StockItem> items;

    /* This stores all the ItemPanel GUI objects. Each ItemPanel visually represents
            one StockItem on screen.*/

    private ArrayList<ItemPanel> itemPanels;

    /*The JTextArea is used on the Left side of the main GUI, where on-hover the inventory item data is displayed like,
    * name, price, VAT, Stock Type
    * This is done by Updating the panels by UpdateInfoPanel()
    * And as mentioned before, the Text displayed in the Main item data display is from item.toString(), from StockItem.java*/

    private JTextArea infoArea;
    /*This is used as the main inventory grid system, where the panel stores all the ItemPanels*/
    private JPanel inventoryPanel;
    /* This is the main "BUY" button as it later connects to buyItems()*/
    private JButton buyButton;
    /* This is the main "SELL" button as it later connects to sellItems()*/
    private JButton sellButton;

    //Everytime "new ShopGUI()" is run in Main.java, this constructor build the Entire GUI
    public ShopGUI() {
        //This creates inventory list.
        items = new ArrayList<>();
        //This creates the ItemPanel tracking list
        itemPanels = new ArrayList<>();
        /*This creates all sample inventory objects. this method creates the subclasses of StockItem.java and store
        it inside Item List.* */
        createSampleItems();
        /*Configures the main JFrame Settings*/
        setupWindow();
        /*Builds all GUI sections*/
        buildGUI();
        /*makes la application window visible*/
        setVisible(true);
    }

    /*the baseline layout of the JFrame UI
    * before adding anything fancy, this is used to seperate the complex gui from
    * the simple baseline GUI on which everything is built on*/

    private void setupWindow() {

        setTitle("SHOP INVENTORY SYSTEM");

        setSize(1250, 800);

        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setLocationRelativeTo(null);
        /*this is the main layout manager, helps us divide the windows into NORTH, SOUTH, EAST, etc.
        * this layout system is heavily used later on*/
        setLayout(new BorderLayout());

        getContentPane().setBackground(new Color(30, 25, 20));
    }

    //now we build the GUI by dividing it up into 2 sides (left and right)

    private void buildGUI() {

        //left side (info display panel)
        JPanel leftPanel = buildLeftPanel();

        //right side (inventory item grid)
        JPanel rightPanel = buildRightPanel();

        add(leftPanel, BorderLayout.WEST);

        add(rightPanel, BorderLayout.CENTER);
    }

    //Left panel, this is the display area. On-hover on Items updates this panel.

    private JPanel buildLeftPanel() {

       /* ImagePanel is a CUSTOM CLASS, this was the only way I found that work
       * when trying to allow a background image to exist behind GUI components (the display)
       * ImagePanel IS-A JPanel
       * here we use infoBackground.png from out assets folder with more background options*/
        ImagePanel leftPanel = new ImagePanel(
                "assets/backgrounds/infoBackground.png"
        );

        leftPanel.setPreferredSize(new Dimension(450, 900));

        leftPanel.setBorder(
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
        );


        //the main information area where all the data about the products and any updates will be displayed.
        //This later displays item.toString(), whenever the user hovers over an item

        infoArea = new JTextArea();
        //we don't wnat the user to be able to change data here so setEditable(false)
        infoArea.setEditable(false);
        //simple quality of life changes that make the display look good
        infoArea.setLineWrap(true);
        infoArea.setWrapStyleWord(true);
        //setting the font (this font is so perfect ToT)
        infoArea.setFont(new Font(
                "Monospaced",
                Font.BOLD,
                20
        ));

        /*default text, text colour, font etc.
        As the background image already has a stylised box to hold the text, i made the info area transparent while keeping the
        Text visible (it looked best in, the colour black)*/
        infoArea.setOpaque(false);

        infoArea.setForeground(Color.BLACK);

        //spacing in the texts
        infoArea.setMargin(new Insets(20, 20, 20, 20));

        /* Default text shown before hover events. */
        infoArea.setText(
                "HOVER OVER AN ITEM\n\n" +
                        "Information will appear here."
        );
        /* ScrollPane allows scrolling if text becomes too large.
        * would have loved to give it more style but oh well ,this works*/
        JScrollPane scrollPane = new JScrollPane(infoArea);

        // Made scrollpane transparent too
        scrollPane.setOpaque(false);

        scrollPane.getViewport().setOpaque(false);

        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        /* Adds scrollpane into ImagePanel.*/
        leftPanel.add(scrollPane, BorderLayout.CENTER);

        return leftPanel;
    }

    //Now, the right panel is where the Items are "stored" it is divided up into 4 x 3 for the items and also, a Buy and Sell button.

    private JPanel buildRightPanel() {

        JPanel rightPanel = new JPanel();

        rightPanel.setLayout(new BorderLayout());

        rightPanel.setBackground(new Color(30, 25, 20));

        //Main inventory grid panel. This panel later stores ItemPanels.

        inventoryPanel = new JPanel();

        inventoryPanel.setBackground(new Color(30, 25, 20));

        inventoryPanel.setBorder(
                BorderFactory.createEmptyBorder(30, 30, 30, 30)
        );

        /* would have loved to make the gridLayout more dynamic in case more items are added
        but for the requirements of the project, i think it is okay to hard wire this one thing.
        Here, the relationship is that, each grid slot contains one ItemPanel object.
        */
        inventoryPanel.setLayout(new GridLayout(4, 3, 20, 20));

        //Generates all ItemPanels from StockItems.
        generateItemPanels();
        // Adds inventory grid to center.
        rightPanel.add(inventoryPanel, BorderLayout.CENTER);

        //the Buy and Sell buttons

        JPanel bottomPanel = buildBottomPanel();

        //Places button panel at bottom.
        rightPanel.add(bottomPanel, BorderLayout.SOUTH);

        return rightPanel;
    }

    //bottom panel, to set the size, colour and action listeners for the Buy and Sell buttons

    private JPanel buildBottomPanel() {

        JPanel bottomPanel = new JPanel();

        bottomPanel.setBackground(new Color(20, 15, 10));

        bottomPanel.setBorder(
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
        );
        //button creation
        buyButton = new JButton("BUY");

        sellButton = new JButton("SELL");
        /*using localised method for styling UvU*/
        styleButton(buyButton, new Color(70, 120, 60));

        styleButton(sellButton, new Color(150, 60, 50));

        /*button events Action Listeners.
        * This is where the Buttons are actually connected to Methods, which they themselves connect to methods
        *  made all the way back in StockItem()*/


        buyButton.addActionListener(e -> buyItems());

        sellButton.addActionListener(e -> sellItems());

        //Adding components to panel.
        bottomPanel.add(buyButton);

        //Invisible spacing component.
        bottomPanel.add(Box.createHorizontalStrut(30));

        bottomPanel.add(sellButton);

        return bottomPanel;
    }

     /* This createSampleItem() method creates ALL inventory objects.
        It demonstrates 2 main things, inheritance by showing how each subclass takes majority of their attributes from StockItem class
        and also polymorphism because every subclass object is stored inside ArrayList<StockItem>
        All the subclasses inherit StockItem*/

    private void createSampleItems() {

        // Tyres

        items.add(new Tyre(
                "Sport Tyre",
                "High grip performance tyre.",
                "TY101",
                89.99,
                25,
                0.175,
                "assets/items/tyre1.png", //couldn't find a way to fit the images properly so basically scrapped the idea.
                18
        ));

        items.add(new Tyre(
                "Offroad Tyre",
                "Heavy-duty offroad tyre.",
                "TY102",
                120.50,
                14,
                0.175,
                "assets/items/tyre2.png",
                20
        ));

        items.add(new Tyre(
                "Eco Tyre",
                "Fuel efficient road tyre.",
                "TY103",
                74.99,
                40,
                0.175,
                "assets/items/tyre3.png",
                17
        ));

        //batteries

        items.add(new Battery(
                "12V Battery",
                "Standard vehicle battery.",
                "BT201",
                145.00,
                12,
                0.175,
                "assets/items/battery1.png",
                24
        ));

        items.add(new Battery(
                "Heavy Duty Battery",
                "Long life truck battery.",
                "BT202",
                210.00,
                8,
                0.175,
                "assets/items/battery2.png",
                36
        ));

        items.add(new Battery(
                "Compact Battery",
                "Small lightweight battery.",
                "BT203",
                95.99,
                20,
                0.175,
                "assets/items/battery3.png",
                18
        ));

        //NavSys

        items.add(new NavSys(
                "RoadMaster GPS",
                "Touchscreen GPS navigation.",
                "NV301",
                350.00,
                6,
                0.175,
                "assets/items/nav1.png",
                "2026.1"
        ));

        items.add(new NavSys(
                "City Navigator",
                "Urban route navigation system.",
                "NV302",
                299.99,
                10,
                0.175,
                "assets/items/nav2.png",
                "2025.4"
        ));

        items.add(new NavSys(
                "Explorer GPS",
                "Advanced offroad GPS system.",
                "NV303",
                420.00,
                4,
                0.175,
                "assets/items/nav3.png",
                "2026.3"
        ));

        //Bumpers

        items.add(new Bumper(
                "Standard Bumper",
                "Basic protection against minor impacts.",
                "BU401",
                99.99,
                6,
                0.175,
                "assets/items/nav1.png",
                "Normal"
        ));

        items.add(new Bumper(
                "Step Bumper",
                "Commonly used on trucks and SUVs",
                "BU402",
                499.99,
                10,
                0.175,
                "assets/items/nav2.png",
                "Very good"
        ));

        items.add(new Bumper(
                "Tube Bumper",
                "Maximum durability against obstacles",
                "BU403",
                999.99,
                4,
                0.175,
                "assets/items/nav3.png",
                "Best of all"
        ));
        /* Entire inventory is now stored
            inside ONE polymorphic ArrayList.*/
    }



    /*this is to generate item panels and to also convert StockItem data into visual GUI objects for ItemPanel*/

    private void generateItemPanels() {
        //we need to clear out all the existing item panels first
        inventoryPanel.removeAll();

        itemPanels.clear();
        //this is a specialised for-loop to loop through every StockItem object
        for (StockItem item : items) {
            //"for each" StockItem object we create Visual GUI panels.
            //here the ItemPanel receives StockItem data and also parent ShopGUI reference
            //this way, ItemPanel can communicate back to ShopGUI later.
            ItemPanel panel = new ItemPanel(item, this);

            //Stores panel reference.
            itemPanels.add(panel);
            //Adds panel to inventory grid.
            inventoryPanel.add(panel);
        }
        //Refreshes layout system.
        inventoryPanel.revalidate();

        inventoryPanel.repaint();
    }

    //after any changes we must update info displayer section
    //it is called mainly from ItemPanel hover events.

    public void updateInfoPanel(StockItem item) {
        /*Here, this uses StockItem's overridden toString()
        * Polymorphism also happens due to different subclasses being produced and also
        * different descriptions automatically*/
        infoArea.setText(item.toString());
    }

    //buying items (here we finally call the addStock method in StockItem)

    private void buyItems() {

        boolean boughtAnything = false;
        //Loops through ALL ItemPanels.
        for (ItemPanel panel : itemPanels) {

            /*Gets user-selected quantity.
              Aka, ItemPanel tracks temporary GUI quantity.*/

            int quantity = panel.getSelectedQuantity();

            if (quantity > 0) {
                /*Calls StockItem inventory logic. thus the GUI can use StockItem methods
                * This makes it so that the work responsibility is divided into part
                * GUI handels interaction and StockItem handels the math logic.*/
                boolean success =
                        panel.getItem().addStock(quantity);

                if (success) {

                    boughtAnything = true;

                    JOptionPane.showMessageDialog(
                            this,
                            "Bought " +
                                    quantity +
                                    " " +
                                    panel.getItem().getName()
                    );

                } else {

                    JOptionPane.showMessageDialog(
                            this,
                            "Total quantity cannot be more than 100 for " +
                                    panel.getItem().getName()
                    );
                }
                //Resets GUI quantity display.
                panel.resetQuantity();
            }
        }
        // in-case the user selected nothing, we handel it by giving a pop-up message
        if (!boughtAnything) {

            JOptionPane.showMessageDialog(
                    this,
                    "No items selected."
            );
        }
        //Refreshes GUI visuals.
        refreshDisplay();
    }

    //selling items (here we call the sellStock method in StockItem)
    //almost identical code process of selling Quantity

    private void sellItems() {

        boolean soldAnything = false;

        for (ItemPanel panel : itemPanels) {

            int quantity = panel.getSelectedQuantity();

            if (quantity > 0) {

                boolean success =
                        panel.getItem().sellStock(quantity);

                if (success) {

                    soldAnything = true;

                    JOptionPane.showMessageDialog(
                            this,
                            "Sold " +
                                    quantity +
                                    " " +
                                    panel.getItem().getName()
                    );

                } else {

                    JOptionPane.showMessageDialog(
                            this,
                            "Not enough stock for " +
                                    panel.getItem().getName()
                    );
                }

                panel.resetQuantity();
            }
        }

        if (!soldAnything) {

            JOptionPane.showMessageDialog(
                    this,
                    "No items sold."
            );
        }

        refreshDisplay();
    }

    //refreshing the displays after buy or sell stock. this forces the GUI to visually update with the latest data

    public void refreshDisplay() {

        repaint();

        revalidate();

        infoArea.repaint();

        inventoryPanel.repaint();
    }

    //local styling for buttons

    private void styleButton(JButton button, Color color) {

        button.setPreferredSize(new Dimension(220, 70));

        button.setFocusPainted(false);

        button.setFont(new Font("Monospaced", Font.BOLD, 26));

        button.setBackground(color);

        button.setForeground(Color.WHITE);
    }
}