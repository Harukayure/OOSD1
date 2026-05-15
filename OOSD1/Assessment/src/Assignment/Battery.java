package Assignment;
/*Battery is a SubClass of StockItem, it has a "IS-A" relationship e.g. A Battery IS-A StockItem.
 * Thus, it gets all the variables like name, description, stockCode, price, quantity, VAT methods, stock methods, formatting methods
 * without having to have anything be stored locally in the class*/
public class Battery extends StockItem {

    /*this is a private variable specific to this class
     * as, only tyres need warrantyMonths information, this does not belong to the parent class*/


    private int warrantyMonths;

    /*This constructor method is used to make Battery objects*/

    public Battery(String name,
                   String description,
                   String stockCode,
                   double price,
                   int quantity,
                   double vatRate,
                   String imagePath,
                   int warrantyMonths) {
        // must load StockItem.java first using super() as without it Battery does not exist/wouldn't inherit the stockItem variables
        super(
                name,
                description,
                stockCode,
                price,
                quantity,
                vatRate,
                imagePath
        );
        // storing the sub-class specific variable data
        this.warrantyMonths = warrantyMonths;
    }

    //a getter to extract data from the private variable in this class, for use later.

    public int getWarrantyMonths() {

        return warrantyMonths;
    }

    /*these overrides are the main part of having a unique class which is still under StockItem.
     * these changed behaviour for methods in parent classes*/

    /*using this override we can make it so that,
    Parent version returns = "unknown" but This sub-class version returns = "Battery"*/

    @Override
    public String getStockType() {

        return "Battery";
    }
    /*Another override, but this time instead of replacing the original description it extends it to include subclass specific data*/
    @Override
    public String getStockDescription() {

        return getDescription()
                + "\nWarranty: "
                + warrantyMonths + " months";
    }
}