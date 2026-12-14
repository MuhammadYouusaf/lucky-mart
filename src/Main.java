
import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // PRODUCT DETAIL

        String[] grocery = {"Rice","Flour","Milk","Eggs","Cooking Oil","Sugar","Salt","Bread"};
        int[] groceryprices = {2975,1912,456,123,1234,4324,4321,999};

        String[] cosmetics = {"Foundation","Mascara","Eyeliner","Cream","LipsSTick","Moisturizer","Facewash","Sunscreen"};
        int[] cosmeticsprices = {124,546,546,634,352,879,658,738};

        String[] sports = {"BAT","Ball","Football","Volleybaal","Hockey","Wickets","Shuttle","Tennis"};
        int[] sportsprices = {890,200,900,1200,1300,390,500,400};

        String[] hardware = {"Mouse","USB","Keyboard","Printers","RAM/ROM","Mobile/card","Chargers","Cables"};
        int[] hardwareprices = {400,800,790,2500,2200,100,1100,799};

        String[] staionary = {"Pen","Books","Copy","Pencils","Markers"};
        int[] staionaryprices = {30,500,200,20,50};

        String[] cloths = {"Trouser","shirt","Trouser","SOcks","Paints","Dresscoat"};
        int[] clothsprices = {400,323,700,100,890,4245};

        String[] selectedproducts = null;
        int[] selectedprice = null;

        int cartcount = 0;

        String[] cartproducts = new String[100];
        int[] cartprice = new int[100];
        int[] cartquantity = new int[100];

        // MAIN MENU START FROM HERE

        int choice;

        do {

            System.out.println("\n===== ONLINE SHOPPING SYSTEM =====");
            System.out.println("1. Add Product to Cart");
            System.out.println("2. View Shopping Cart");
            System.out.println("3. Remove Product from Cart");
            System.out.println("4. Checkout");
            System.out.println("5. Exit");

            System.out.print("Enter your Option: ");
            choice = input.nextInt();

            switch (choice) {

                case 1:

                    boolean shopping = true;

                    while (shopping) {

                        System.out.println("\n===== Add Product to Cart============");

                        System.out.println("1. Grocery");
                        System.out.println("2. Cosmetics");
                        System.out.println("3. Sports");
                        System.out.println("4. Hardware");
                        System.out.println("5. Staionary");
                        System.out.println("6. Cloths");

                        System.out.println("Enter Category: ");
                        int category = input.nextInt();

                        switch (category) {

                            case 1:
                                selectedproducts = grocery;
                                selectedprice = groceryprices;
                                break;

                            case 2:
                                selectedproducts = cosmetics;
                                selectedprice = cosmeticsprices;
                                break;

                            case 3:
                                selectedproducts = sports;
                                selectedprice = sportsprices;
                                break;

                            case 4:
                                selectedproducts = hardware;
                                selectedprice = hardwareprices;
                                break;

                            case 5:
                                selectedproducts = staionary;
                                selectedprice = staionaryprices;
                                break;

                            case 6:
                                selectedproducts = cloths;
                                selectedprice = clothsprices;
                                break;

                            default:
                                System.out.println("Invaild Number Enterd!!!!!");
                                break;
                        }

                        if (selectedproducts == null) {
                            break;
                        }

                        System.out.println("........AVALAIBALE PRODUCTS..................");

                        for (int i = 0; i < selectedproducts.length; i++) {
                            System.out.println((i + 1) + " . " + selectedproducts[i] + "  -> " + selectedprice[i]);
                        }

                        System.out.print("Selected what do you want: ");
                        int select = input.nextInt();

                        if (select >= 1 && select <= selectedproducts.length) {

                            int index = select - 1;

                            // Enter Quantity

                            System.out.print("Enter Quantity: ");
                            int quantity = input.nextInt();

                            if (quantity > 0) {

                                // Add products to cart

                                if (cartcount < cartproducts.length) {

                                    cartproducts[cartcount] = selectedproducts[index];
                                    cartprice[cartcount] = selectedprice[index];
                                    cartquantity[cartcount] = quantity;

                                    cartcount++;

                                    System.out.println("product Add Sucessfully");
                                    System.out.println("SUBTOTAL: -> Rs. " + selectedprice[index] * quantity);

                                } else {
                                    System.out.println("CART IS FULL");
                                }

                            } else {
                                System.out.println("Invaild Qunatity");
                            }

                        } else {
                            System.out.println("Invaild Choice");
                        }

                        // BUY MORE OR RETURN TO MAIN MENU

                        System.out.println("1. Do you wannt buy more:");
                        System.out.println("2. Return to MainMenu:");
                        System.out.print("Enter your choice: ");

                        int option = input.nextInt();

                        if (option == 1) {
                            shopping = true;
                        } else if (option == 2) {
                            shopping = false;
                        } else {
                            System.out.println("You select invaild:");
                            shopping = false;
                        }
                    }

                    break;

                case 2:
                    break;

                case 3:
                    break;

                case 4:
                    break;

                case 5:
                    System.out.println("Thank you for shopping!");
                    break;

                default:
                    System.out.println("Invalid Main Menu Choice!");
                    break;
            }

        } while (choice != 5);

        input.close();
    }
}
