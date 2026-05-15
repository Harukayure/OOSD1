package Assignment;

/*
    Swing imports.

    These provide all GUI components used here:
    - JFrame
    - JPanel
    - JButton
    - JTextField
    - JTextArea
    - JLabel
    etc.

    EditItemGUI is the SECOND PAGE of the program.

    It allows the user to edit selected inventory items.
*/
import javax.swing.*;

/*
    AWT imports.

    Used for:
    - layouts
    - colours
    - fonts
    - dimensions
    - spacing
*/
import java.awt.*;

/*
    EditItemGUI extends JFrame.

    This means:

    EditItemGUI IS-A JFrame.

    So this class becomes its own standalone window.

    Relationship to other classes:
    - Opened from ItemPanel
    - Edits StockItem objects
    - Refreshes ShopGUI after saving

    This class is responsible for:
    - displaying current item information
    - allowing editing
    - validating inputs
    - updating StockItem data
*/
public class EditItemGUI extends JFrame {

    /*
        OBJECT REFERENCES
    */

    /*
        Reference to the StockItem being edited.

        VERY important relationship:

        EditItemGUI does NOT create a new item.

        It edits the EXISTING object directly.

        This means:
        changes instantly affect the main inventory system.
    */
    private StockItem item;

    /*
        Reference to the parent ShopGUI.

        Needed so this window can tell ShopGUI
        to refresh its displays after edits.

        Relationship:
        EditItemGUI → ShopGUI
    */
    private ShopGUI parentGUI;

    /*
        GUI COMPONENTS

        Declared here so multiple methods
        can access/update them later.
    */

    /*
        Displays item image.

        Uses:
        item.getImagePath()

        Relationship:
        image path comes from StockItem.
    */
    private JLabel imageLabel;

    /*
        Preview area showing formatted item data.

        Uses:
        item.toString()

        This acts like a "live preview"
        of the object.
    */
    private JTextArea previewArea;

    /*
        Text fields used for editable item data.
    */
    private JTextField nameField;
    private JTextField descriptionField;
    private JTextField stockCodeField;
    private JTextField priceField;
    private JTextField vatField;

    /*
        SAVE button:
        applies edits.

        CANCEL button:
        closes window.
    */
    private JButton saveButton;
    private JButton cancelButton;

    /*
        CONSTRUCTOR

        Runs whenever ItemPanel creates
        a new EditItemGUI.

        Example inside ItemPanel:

        new EditItemGUI(item, parentGUI)

        Parameters:
        - selected StockItem
        - parent ShopGUI reference
    */
    public EditItemGUI(StockItem item, ShopGUI parentGUI) {

        /*
            Stores StockItem reference.
        */
        this.item = item;

        /*
            Stores ShopGUI reference.
        */
        this.parentGUI = parentGUI;

        /*
            Configures JFrame settings.
        */
        setupWindow();

        /*
            Builds entire GUI layout.
        */
        buildGUI();

        /*
            Loads existing item data into fields.
        */
        loadItemData();

        /*
            Makes window visible.
        */
        setVisible(true);
    }

    /*
        WINDOW SETUP

        Configures base JFrame settings.
    */
    private void setupWindow() {

        /*
            Window title.
        */
        setTitle("EDIT ITEM");

        /*
            Window size.
        */
        setSize(1200, 700);

        /*
            Centers window on screen.
        */
        setLocationRelativeTo(null);

        /*
            DISPOSE_ON_CLOSE:
            closes ONLY this window.

            Important:
            does NOT close entire program.

            This is correct because EditItemGUI
            is only a secondary window.
        */
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        /*
            Main layout manager.
        */
        setLayout(new BorderLayout());

        /*
            Background colour.
        */
        getContentPane().setBackground(new Color(30, 25, 20));
    }

    /*
        BUILD GUI

        Creates the entire interface structure.
    */
    private void buildGUI() {

        /*
            Main panel divided into:
            LEFT and RIGHT sections.
        */
        JPanel mainPanel = new JPanel(new GridLayout(1, 2));

        mainPanel.setBackground(new Color(30, 25, 20));

        /*
            LEFT:
            image + preview
        */
        JPanel leftPanel = buildLeftPanel();

        /*
            RIGHT:
            editable fields
        */
        JPanel rightPanel = buildRightPanel();

        /*
            Adding panels into grid.
        */
        mainPanel.add(leftPanel);

        mainPanel.add(rightPanel);

        /*
            Adding main section to center.
        */
        add(mainPanel, BorderLayout.CENTER);

        /*
            Bottom SAVE/CANCEL buttons.
        */
        JPanel buttonPanel = buildButtonPanel();

        add(buttonPanel, BorderLayout.SOUTH);
    }

    /*
        LEFT PANEL

        Contains:
        - image
        - preview text area
    */
    private JPanel buildLeftPanel() {

        JPanel leftPanel = new JPanel();

        leftPanel.setLayout(new BorderLayout());

        leftPanel.setBackground(new Color(55, 40, 25));

        leftPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        /*
            IMAGE DISPLAY
        */

        imageLabel = new JLabel();

        imageLabel.setHorizontalAlignment(SwingConstants.CENTER);

        /*
            try/catch prevents crashes if image fails.
        */
        try {

            /*
                Loads image path from StockItem.

                Relationship:
                StockItem → EditItemGUI
            */
            ImageIcon icon = new ImageIcon(item.getImagePath());

            /*
                Scales image smoothly.
            */
            Image scaled = icon.getImage().getScaledInstance(
                    250,
                    250,
                    Image.SCALE_SMOOTH
            );

            /*
                Displays scaled image.
            */
            imageLabel.setIcon(new ImageIcon(scaled));

        } catch (Exception e) {

            /*
                Fallback if image loading fails.
            */
            imageLabel.setText("NO IMAGE");
        }

        leftPanel.add(imageLabel, BorderLayout.NORTH);

        /*
            PREVIEW AREA

            Displays current object data.
        */

        previewArea = new JTextArea();

        /*
            Prevents editing preview text directly.
        */
        previewArea.setEditable(false);

        previewArea.setFont(new Font("Monospaced", Font.BOLD, 20));

        previewArea.setBackground(new Color(240, 220, 180));

        previewArea.setForeground(Color.BLACK);

        previewArea.setMargin(new Insets(15, 15, 15, 15));

        /*
            ScrollPane allows scrolling if text becomes large.
        */
        JScrollPane scrollPane = new JScrollPane(previewArea);

        leftPanel.add(scrollPane, BorderLayout.CENTER);

        return leftPanel;
    }

    /*
        RIGHT PANEL

        Contains editable text fields.
    */
    private JPanel buildRightPanel() {

        JPanel rightPanel = new JPanel();

        /*
            10-row vertical layout.

            Alternates:
            LABEL
            FIELD
        */
        rightPanel.setLayout(new GridLayout(10, 1, 10, 10));

        rightPanel.setBackground(new Color(40, 30, 20));

        rightPanel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        /*
            Reusable fonts.
        */
        Font labelFont = new Font("Monospaced", Font.BOLD, 22);

        Font fieldFont = new Font("Monospaced", Font.PLAIN, 20);

        /*
            NAME FIELD
        */

        JLabel nameLabel = createLabel("NAME:", labelFont);

        nameField = createField(fieldFont);

        /*
         DESCRIPTION FIELD
        */

        JLabel descriptionLabel = createLabel("DESCRIPTION:", labelFont);

        descriptionField = createField(fieldFont);

        /*
            STOCK CODE FIELD

            NOT editable.

            Stock codes should remain fixed identifiers.
        */

        JLabel stockCodeLabel = createLabel("STOCK CODE:", labelFont);

        stockCodeField = createField(fieldFont);

        stockCodeField.setEditable(false);

        /*
            PRICE FIELD
        */

        JLabel priceLabel = createLabel("PRICE W/O VAT:", labelFont);

        priceField = createField(fieldFont);

        /*
            VAT FIELD
        */

        JLabel vatLabel = createLabel("VAT RATE:", labelFont);

        vatField = createField(fieldFont);

        /*
            Adding all components into panel.
        */
        rightPanel.add(nameLabel);
        rightPanel.add(nameField);

        rightPanel.add(descriptionLabel);
        rightPanel.add(descriptionField);

        rightPanel.add(stockCodeLabel);
        rightPanel.add(stockCodeField);

        rightPanel.add(priceLabel);
        rightPanel.add(priceField);

        rightPanel.add(vatLabel);
        rightPanel.add(vatField);

        return rightPanel;
    }

    /*
        BUTTON PANEL

        Contains:
        - SAVE
        - CANCEL
    */
    private JPanel buildButtonPanel() {

        JPanel buttonPanel = new JPanel();

        buttonPanel.setBackground(new Color(25, 20, 15));

        buttonPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        /*
            Creating buttons.
        */
        saveButton = new JButton("SAVE");

        cancelButton = new JButton("CANCEL");

        /*
            Helper styling method.
        */
        styleButton(saveButton, new Color(70, 120, 50));

        styleButton(cancelButton, new Color(140, 50, 40));

        /*
            ACTION LISTENERS
        */

        /*
            SAVE button:
            applies edits.
        */
        saveButton.addActionListener(e -> saveChanges());

        /*
            CANCEL button:
            closes window.
        */
        cancelButton.addActionListener(e -> dispose());

        buttonPanel.add(cancelButton);

        buttonPanel.add(Box.createHorizontalStrut(20));

        buttonPanel.add(saveButton);

        return buttonPanel;
    }

    /*
        LOAD ITEM DATA

        Loads current StockItem data
        into GUI text fields.
    */
    private void loadItemData() {

        /*
            Pulling data from StockItem getters.

            Relationship:
            StockItem → EditItemGUI
        */
        nameField.setText(item.getName());

        descriptionField.setText(item.getDescription());

        stockCodeField.setText(item.getStockCode());

        priceField.setText(String.valueOf(item.getPrice()));

        vatField.setText(String.valueOf(item.getVatRate()));

        /*
            Refreshes preview display.
        */
        refreshPreview();
    }

    /*
        SAVE CHANGES

        MOST IMPORTANT METHOD
        in this class.

        Handles:
        - reading user input
        - validation
        - updating StockItem
        - refreshing GUI
    */
    private void saveChanges() {

        /*
            try/catch prevents crashes if user
            enters invalid numbers.
        */
        try {

            /*
                Reads text field values.
            */
            String newName = nameField.getText();

            String newDescription = descriptionField.getText();

            /*
                Converts text into doubles.

                Can throw NumberFormatException.
            */
            double newPrice = Double.parseDouble(priceField.getText());

            double newVat = Double.parseDouble(vatField.getText());

            /*
                VALIDATION

                Prevents invalid values.
            */

            if (newName.isBlank()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Name cannot be empty."
                );

                return;
            }

            if (newDescription.isBlank()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Description cannot be empty."
                );

                return;
            }

            if (newPrice < 0) {

                JOptionPane.showMessageDialog(
                        this,
                        "Price cannot be negative."
                );

                return;
            }

            if (newVat < 0) {

                JOptionPane.showMessageDialog(
                        this,
                        "VAT cannot be negative."
                );

                return;
            }

            /*
                OBJECT UPDATE

                VERY important relationship:

                These setter methods modify the REAL
                StockItem object directly.

                No new object is created.

                This means all GUIs instantly use
                updated data automatically.
            */

            item.setName(newName);

            item.setDescription(newDescription);

            item.setPrice(newPrice);

            item.setVatRate(newVat);

            /*
                Updates preview text area.
            */
            refreshPreview();

            /*
                Refreshes main ShopGUI display too.
            */
            if (parentGUI != null) {

                parentGUI.refreshDisplay();
            }

            /*
                Success popup.
            */
            JOptionPane.showMessageDialog(
                    this,
                    "Item updated successfully!"
            );

            /*
                Closes edit window.
            */
            dispose();

        } catch (NumberFormatException e) {

            /*
                Handles invalid number inputs.
            */
            JOptionPane.showMessageDialog(
                    this,
                    "Invalid number entered."
            );
        }
    }

    /*
        REFRESH PREVIEW

        Updates preview text area using:
        item.toString()

        Relationship:
        StockItem formatting methods →
        EditItemGUI preview
    */
    private void refreshPreview() {

        previewArea.setText(item.toString());
    }

    /*
        HELPER METHODS

        Reusable methods that reduce duplicated code.
    */

    /*
        Creates consistently styled labels.
    */
    private JLabel createLabel(String text, Font font) {

        JLabel label = new JLabel(text);

        label.setFont(font);

        label.setForeground(new Color(240, 220, 180));

        return label;
    }

    /*
        Creates consistently styled text fields.
    */
    private JTextField createField(Font font) {

        JTextField field = new JTextField();

        field.setFont(font);

        field.setBackground(new Color(70, 55, 40));

        field.setForeground(new Color(240, 220, 180));

        field.setCaretColor(Color.WHITE);

        field.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        return field;
    }

    /*
        Reusable button styling helper.
    */
    private void styleButton(JButton button, Color color) {

        button.setFont(new Font("Monospaced", Font.BOLD, 24));

        button.setFocusPainted(false);

        button.setBackground(color);

        button.setForeground(Color.WHITE);

        button.setPreferredSize(new Dimension(220, 70));
    }
}