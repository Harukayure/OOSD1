package Assignment;
/*Tyre is a SubClass of StockItem, it has a "IS-A" relationship e.g. A Tyre IS-A StockItem.
* Thus, it gets all the variables like name, description, stockCode, price, quantity, VAT methods, stock methods, formatting methods
* without having to have anything be stored locally in the class*/
public class Tyre extends StockItem {

    /*this is a private variable specific to this class
    * as, only tyres need rim size information, this does not belong to the parent class*/

    private int rimSize;

    /*This constructor method is used to make Tyre objects*/

    public Tyre(String name,
                String description,
                String stockCode,
                double price,
                int quantity,
                double vatRate,
                String imagePath,
                int rimSize) {
        // must load StockItem.java first using super() as without it Tyre does not exist/wouldn't inherit the stockItem variables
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
        this.rimSize = rimSize;
    }

    //a getter to extract data from the private variable in this class, for use later.

    public int getRimSize() {
        return rimSize;
    }

    /*these overrides are the main part of having a unique class which is still under StockItem.
    * these changed behaviour for methods in parent classes*/

    /*using this override we can make it so that,
    Parent version returns = "unknown" but This sub-class version returns = "Tyre"*/
    @Override
    public String getStockType() {
        return "Tyre";
    }
    /*Another override, but this time instead of replacing the original description it extends it to include subclass specific data*/
    @Override
    public String getStockDescription() {

        return getDescription()
                + "\nRim Size: "
                + rimSize + " inches";
    }
}