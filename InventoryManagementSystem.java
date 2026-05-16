
import java.util.Scanner;

public class InventoryManagementSystem {

    static String[] productNames = new String[100];
    static int[] productQuantities = new int[100];
    static double[] productPrices = new double[100];

    static int count = 0;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {

            System.out.println("\n===== INVENTORY MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Product");
            System.out.println("2. View Products");
            System.out.println("3. Update Product Quantity");
            System.out.println("4. Delete Product");
            System.out.println("5. Search Product");
            System.out.println("6. Calculate Inventory Value");
            System.out.println("7. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    addProduct(sc);
                    break;

                case 2:
                    viewProducts();
                    break;

                case 3:
                    updateQuantity(sc);
                    break;

                case 4:
                    deleteProduct(sc);
                    break;

                case 5:
                    searchProduct(sc);
                    break;

                case 6:
                    calculateInventoryValue();
                    break;

                case 7:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 7);

        sc.close();
    }

    // Add Product
    public static void addProduct(Scanner sc) {

        sc.nextLine();

        System.out.print("Enter Product Name: ");
        productNames[count] = sc.nextLine();

        System.out.print("Enter Product Quantity: ");
        productQuantities[count] = sc.nextInt();

        System.out.print("Enter Product Price: ");
        productPrices[count] = sc.nextDouble();

        count++;

        System.out.println("Product added successfully!");
    }

    // View Products
    public static void viewProducts() {

        if (count == 0) {
            System.out.println("No products available!");
            return;
        }

        System.out.println("\n===== PRODUCT LIST =====");

        for (int i = 0; i < count; i++) {

            System.out.println("Product ID : " + (i + 1));
            System.out.println("Name       : " + productNames[i]);
            System.out.println("Quantity   : " + productQuantities[i]);
            System.out.println("Price      : Rs." + productPrices[i]);
            System.out.println("----------------------------");
        }
    }

    // Update Quantity
    public static void updateQuantity(Scanner sc) {

        viewProducts();

        System.out.print("Enter Product ID to Update: ");
        int id = sc.nextInt();

        if (id < 1 || id > count) {
            System.out.println("Invalid Product ID!");
            return;
        }

        System.out.print("Enter New Quantity: ");
        int newQty = sc.nextInt();

        productQuantities[id - 1] = newQty;

        System.out.println("Quantity updated successfully!");
    }

    // Delete Product
    public static void deleteProduct(Scanner sc) {

        viewProducts();

        System.out.print("Enter Product ID to Delete: ");
        int id = sc.nextInt();

        if (id < 1 || id > count) {
            System.out.println("Invalid Product ID!");
            return;
        }

        for (int i = id - 1; i < count - 1; i++) {

            productNames[i] = productNames[i + 1];
            productQuantities[i] = productQuantities[i + 1];
            productPrices[i] = productPrices[i + 1];
        }

        count--;

        System.out.println("Product deleted successfully!");
    }

    // Search Product
    public static void searchProduct(Scanner sc) {

        sc.nextLine();

        System.out.print("Enter Product Name to Search: ");
        String searchName = sc.nextLine();

        boolean found = false;

        for (int i = 0; i < count; i++) {

            if (productNames[i].equalsIgnoreCase(searchName)) {

                System.out.println("\nProduct Found!");
                System.out.println("Name     : " + productNames[i]);
                System.out.println("Quantity : " + productQuantities[i]);
                System.out.println("Price    : Rs." + productPrices[i]);

                found = true;
            }
        }

        if (!found) {
            System.out.println("Product not found!");
        }
    }

    // Calculate Inventory Value
    public static void calculateInventoryValue() {

        double totalValue = 0;

        for (int i = 0; i < count; i++) {

            totalValue += productQuantities[i] * productPrices[i];
        }

        System.out.println("\nTotal Inventory Value: Rs." + totalValue);
    }
}

