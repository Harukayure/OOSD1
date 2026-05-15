package Assignment;
/*NavSys is a SubClass of StockItem, it has a "IS-A" relationship e.g. A NavSys IS-A StockItem.
 * Thus, it gets all the variables like name, description, stockCode, price, quantity, VAT methods, stock methods, formatting methods
 * without having to have anything be stored locally in the class*/
public class NavSys extends StockItem {

    /*this is a private variable specific to this class
     * as, only SysNav need mapVersion information, this does not belong to the parent class*/

    private String mapVersion;

    /*This constructor method is used to make NavSys objects*/

    public NavSys(String name,
                  String description,
                  String stockCode,
                  double price,
                  int quantity,
                  double vatRate,
                  String imagePath,
                  String mapVersion) {
    // must load StockItem.java first using super as without it NavSys does not exist/wouldn't inherit the stockItem variables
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
        this.mapVersion = mapVersion;
    }

    //a getter to extract data from the private variable in this class, for use later.

    public String getMapVersion() {
        return mapVersion;
    }

    /*these overrides are the main part of having a unique class which is still under StockItem.
     * these changed behaviour for methods in parent classes*/

    /*using this override we can make it so that,
    Parent version returns = "unknown" but This sub-class version returns = "NavSys"*/

    @Override
    public String getStockType() {
        return "NavSys";
    }

    @Override
    public String getStockDescription() {

        return getDescription()
                + "\nMap Version: "
                + mapVersion;
    }
}