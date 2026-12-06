
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Inventory inventory = new Inventory();

        int choice;

        do {
            System.out.println("\n===== INVENTORY MANAGEMENT =====");
            System.out.println("1. Add Item");
            System.out.println("2. Display Items");
            System.out.println("3. Sort by Name");
            System.out.println("4. Sort by Price");
            System.out.println("5. Sort by Quantity");
            System.out.println("6. Low Stock Report");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Item Code: ");
                    String code = sc.nextLine();

                    System.out.print("Enter Item Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Price: ");
                    double price = sc.nextDouble();

                    System.out.print("Enter Quantity: ");
                    int quantity = sc.nextInt();
                    sc.nextLine();

                    inventory.addItem(new Item(code, name, price, quantity));
                    break;

                case 2:
                    inventory.displayItems();
                    break;

                case 3:
                    System.out.println("Sorted by Name:");
                    inventory.sortByName();
                    break;

                case 4:
                    System.out.println("Sorted by Price:");
                    inventory.sortByPrice();
                    break;

                case 5:
                    System.out.println("Sorted by Quantity:");
                    inventory.sortByQuantity();
                    break;

                case 6:
                    inventory.lowStockReport();
                    break;

                case 7:
                    System.out.println("Exiting Inventory Management...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 7);

        sc.close();
    }
}
