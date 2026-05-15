package Assignment;
 /* This class is the central parent class, from which every item in the inventory "takes" from.
 * classes like tyre, battery, NavSys and Bumper all inherit from this class
 * All the common denominators like data and behaviours can be used as a blueprint
 * i love the example "instead of doing ((2*5) + (2*9) + (2*19)) in maths
 * Just do, (2*(5+9+19))" all common things neetly packaged to be later used */
public class StockItem {

   /* we learned to do Private variables to not only protect the DATA from corruption but to also,
   * make it so that, these importent variables can only be interacted with with intent via Methods (encapsulation)
   * these are the main variables that are later inherited by any sub-classes of stockItem, kinda to standardize an "ITEM" in the shop*/

    private String name;
    private String description;
    private String stockCode;

    private double price;
    private int quantity;

    private double vatRate;

    // Path to image asset, was ment to be used by EditItemGUI but was never used at the end :(
    private String imagePath;

    /*This is my main constructor method, which will be called anytime an object needs to be created
    * Specially when it comes to subclasses, when something like "new Tyre(..)" is created
    * This Constructor is called first, using super(...) aka constructor chaining
    * Constructor really reminded me of DOM model used in JavaScript, helps make everything more dynamic and less, hard coded*/

    public StockItem(String name,
                     String description,
                     String stockCode,
                     double price,
                     int quantity,
                     double vatRate,
                     String imagePath) {
        //"this." is used so that naming can be the same but mean different things and to make Java understand it
        this.name = name;
        this.description = description;
        this.stockCode = stockCode;

        this.price = price;
        this.quantity = quantity;

        this.vatRate = vatRate;

        this.imagePath = imagePath;
    }

   /*These are my list of GETTER methods, As stated before, private classes are not to be accessed by mere mortals
   * and can only be accessed by methods, thus to make it "useable" for the rest of the code, we use getter methods to
   * "read" the data on the private variables and then used that "read" data for, calculations, display etc
   * Thus, these getters are heavily used later by classes like ShopGUI, ItemPanel and EditItemGUI */



    public String getName() {
        return name;
    }
     /* The getter bellow exists to be used for overriding by subclasses to "specialise" them*/
    public String getStockName() {
        return name;
    }

    public String getDescription() {
        return description;
    }
    /*Same thing with this getter bellow, as sometimes replacing the original description completely isn't ideal
    * sometimes, extending on it is better*/
    public String getStockDescription() {
        return description;
    }

    public String getStockCode() {
        return stockCode;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getVatRate() {
        return vatRate;
    }

    public String getImagePath() {
        return imagePath;
    }

  /* This get method returns the stock type, as the project brief showed type to be unknown, i made it so that the default is "Unknown"
  * which isn't a problem as  it is later OVERRIDE-en by subclasses to specify their type*/
    public String getStockType() {

        return "Unknown";
    }

    /* This is my list of SETTER methods, any class in the same package can call on these methods to MODIFY private data
    * which is always scary, but these setter methods have alotta unique validation steps attached to make sure that no input can harm the overall program
    * These setters are mainly used by EditItemGUI (page 2) as that page's main function is literally "edit code data"*/

    public void setName(String name) {

        //Validation step, prevents null or blank names.

        if (name != null && !name.isBlank()) {
            this.name = name;
        }
    }

    public void setDescription(String description) {

        // this validation stops empty descriptions
        if (description != null && !description.isBlank()) {
            this.description = description;
        }
    }

    public void setPrice(double price) {

        // Validation makes sure to not let the programme set less than 0 price
        if (price >= 0) {
            this.price = price;
        }
    }

    public void setVatRate(double vatRate) {

        // Validation to make sure the vatRate is not negative
        if (vatRate >= 0) {
            this.vatRate = vatRate;
        }
    }



    //These are my VAT calculation methods (the first calculation method)

    // Returns VAT amount only
    public double calculateVAT() {

        return price * vatRate;
    }

    // Returns full price including VAT
    public double getPriceWithVAT() {

        return price + calculateVAT();
    }

    /*These Stock Management Methods, are the most importent methods in this project, as they make possible,
    * the code requirements of this project's capabilities
    * These control inventory quantity, using the quantity in the private class, which is later overriden for different stock
    * These are basically the go-to thing to call whenever making any kind of change to the quantity like in ShopGUI.java
    * Whenever BUY or SELL button is pressed*/
    // Add stock to inventory
    public boolean addStock(int amount) {

        // validation step to avoid adding of, 0 or negative stock
        if (amount <= 0) {
            return false;
        }
        // validation step to prevent stock qty to be more then 100 as, it is part of the assessment's requirements
        if (quantity + amount > 100) {
            return false;
        }
        //if the input satisfies those problamatic issues, then quantity increases by amount
        quantity += amount;
        //  "true" = success, "false" = fail, ShopGUI later checks this result and decide whether to show success or error message
        return true;
    }

    // Sell stock from inventory
    public boolean sellStock(int amount) {
        //if the selected amount is less then 0 or 0, we return false
        if (amount <= 0) {
            return false;
        }

        // this validation is to stop selling of quantity when selling amount is more then the quantity
        if (amount > quantity) {
            return false;
        }
        //otherwise simple, decrease stock quantity and return true for the message
        quantity -= amount;

        return true;
    }

    /* these methods "finalise" the look of the numbers e.g 89.99999 becomes 90.00, addition of symbols etc
    * and is mainly only used in toString()*/

    // Returns formatted VAT %
    public String getVatPercentage() {

        return String.format("%.1f%%", vatRate * 100);
    }

    // Returns formatted price
    public String getFormattedPrice() {

        return String.format("%.2f", price);
    }

    // Returns formatted VAT value
    public String getFormattedVAT() {

        return String.format("%.2f", calculateVAT());
    }

    // Returns formatted price with VAT
    public String getFormattedPriceWithVAT() {

        return String.format("%.2f", getPriceWithVAT());
    }

    /*the toString() controls how the text is displayed, without it java outputs are not controlled
    * we use this to display the formatted text on the left panel of ShopGUI
    * and also on EditItemGUI's previewArea*/
    @Override
    public String toString() {

        return
                "Stock Type: " + getStockType() +
                        "\nName: " + getStockName() +
                        "\nDescription: " + getStockDescription() +
                        "\nStock Code: " + stockCode +
                        "\nPrice without VAT: £" + getFormattedPrice() +
                        "\nVAT: £" + getFormattedVAT() + " (" + getVatPercentage() + ")" +
                        "\nPrice with VAT: £" + getFormattedPriceWithVAT() +
                        "\nTotal in Stock: " + quantity;
    }
}