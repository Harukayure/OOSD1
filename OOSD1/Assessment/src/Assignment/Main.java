package Assignment;

/*
    Main is the ENTRY POINT of the entire program.
    This class exists ONLY to start the application.


    WHY THIS IS A SEPARATE CLASS

    Main.java has ONE responsibility:
    start the program.

    ShopGUI.java has a DIFFERENT responsibility:
    build and manage the entire interface.

    If main() was placed inside ShopGUI,
    then ShopGUI would be responsible for:
    - launching the application
    - building the interface
    - managing inventory
    - handling GUI events

    That would make the class less clean in my opinion

    RELATIONSHIP TO OTHER CLASSES

    Main.java directly connects to:
    → ShopGUI.java

    ShopGUI then connects to:
    → ItemPanel
    → StockItem
    → EditItemGUI
    → ImagePanel
    → Tyre
    → Battery
    → NavSys
    → Bumper

    So Main acts like the FIRST domino
    that starts the whole system.
*/
public class Main {

    /*
        MAIN METHOD
    */
    public static void main(String[] args) {

        /*
            Creates a new ShopGUI object.

            VERY IMPORTANT:

            The moment this line runs,
            the ShopGUI constructor starts executing.

            That constructor then:
            - creates inventory items
            - builds the GUI
            - generates ItemPanels
            - prepares buttons
            - creates layouts
            - shows the window

            So this ONE line effectively launches
            the entire inventory system.

            Relationship:
            Main → ShopGUI
        */
        new ShopGUI();
    }
}