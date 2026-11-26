
import java.util.*;
public class Main {

    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int choose;
        int choice;
        do{
            System.out.println("\n================================");
            System.out.println("       WELCOME TO LUCKY MART");
            System.out.println("================================");

            System.out.println("1. Play & Win");
            System.out.println("2. Start Shopping");
            System.out.println("3. View My Wallet");
            System.out.println("4. Purchase History");
            System.out.println("5. Exit");

            System.out.print("\nEnter your choice: ");
            choice = input.nextInt();

            switch (choice) {
                case 1:
                    System.out.println(".....Game Rule.....");
                    System.out.println("==================================================");
                    System.out.println("If you Win Your payment Doubled");
                    System.out.println("If you Loss Your Payment Become Half");

                    System.out.println("==================================================");
                    do{
                        System.out.println("1. Proceed to Game");
                        System.out.println("2. Continue Simple shopping");
                        choose=input.nextInt();


                        switch (choose) {
                            case 1:
                                System.out.println("Wellcome to Game");
                                break;
                            case 2:
                                System.out.println("GO to shopping");
                                break;
                            default:
                                break;
                        }
                    }while (choose!=3);

                    break;
                case 2:
                    System.out.println("Start shopping");
                default:
                    break;
            }
        }while (choice!=5);
    }
}