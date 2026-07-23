import java.util.Scanner;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class RestaurantManagement {

    static Scanner sc = new Scanner(System.in);

    static String[] items = {
            "Burger",
            "Pizza",
            "Fries",
            "Sandwich",
            "Coke",
            "BunButterJam",
            "Maaza",
            "Momos"
    };

    static double[] prices = {
            120,
            250,
            90,
            150,
            40,
            25,
            30,
            120,
    };

    static int[] quantity = new int[items.length];

    static String customerName;
    static int tableNo;
    static int billNo = 1001;

    public static void main(String[] args) {

        System.out.println("==================================");
        System.out.println("     WELCOME TO JAVA CAFE");
        System.out.println("==================================");

        System.out.print("Enter Customer Name : ");
        customerName = sc.nextLine();

        System.out.print("Enter Table Number : ");
        tableNo = sc.nextInt();

        int choice;

        do {

            System.out.println("\n========== MAIN MENU ==========");
            System.out.println("1. Display Menu");
            System.out.println("2. Order Food");
            System.out.println("3. View Current Order");
            System.out.println("4. Generate Bill");
            System.out.println("5. Exit");
            System.out.print("Enter Choice : ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    displayMenu();
                    break;

                case 2:
                    orderFood();
                    break;

                case 3:
                    viewOrder();
                    break;

                case 4:
                    generateBill();
                    break;

                case 5:
                    System.out.println("\nThank You! Visit Again!");
                    break;

                default:
                    System.out.println("Invalid Choice!");

            }

        } while (choice != 5);

    }

    static void displayMenu() {

        System.out.println("\n========== MENU ==========");

        for (int i = 0; i < items.length; i++) {
            System.out.printf("%d. %-10s ₹%.2f%n",
                    i + 1,
                    items[i],
                    prices[i]);
        }

    }

    static void orderFood() {

        int item;
        int qty;
        int more = 0;;

        do {

            displayMenu();

            System.out.print("\nEnter Item Number : ");
            item = sc.nextInt();

            if (item < 1 || item > items.length) {
                System.out.println("Invalid Item!");
                continue;
            }

            System.out.print("Enter Quantity : ");
            qty = sc.nextInt();

            if (qty <= 0) {
                System.out.println("Invalid Quantity!");
                continue;
            }

            quantity[item - 1] += qty;

            System.out.println(items[item - 1] + " Added Successfully!");

            System.out.println("\n1. Order More");
            System.out.println("2. Back To Main Menu");
            System.out.print("Choice : ");
            more = sc.nextInt();

        } while ( more == 1);

    }

    static void viewOrder() {

        double total = 0;

        System.out.println("\n======= CURRENT ORDER =======");

        boolean empty = true;

        for (int i = 0; i < items.length; i++) {

            if (quantity[i] > 0) {

                empty = false;

                double amount = quantity[i] * prices[i];

                total += amount;

                System.out.printf("%-10s x%-3d ₹%.2f%n",
                        items[i],
                        quantity[i],
                        amount);

            }

        }

        if (empty) {
            System.out.println("No Items Ordered.");
        } else {
            System.out.println("----------------------------");
            System.out.printf("Subtotal : ₹%.2f%n", total);
        }

    }

    static void generateBill() {

        double subtotal = 0;

        boolean empty = true;

        for (int q : quantity) {

            if (q > 0) {
                empty = false;
                break;
            }

        }

        if (empty) {

            System.out.println("No Order Found!");
            return;

        }

        LocalDateTime now = LocalDateTime.now();

        DateTimeFormatter format =
                DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

        System.out.println("\n==========================================");
        System.out.println("             JAVA CAFE");
        System.out.println("==========================================");

        System.out.println("Bill No      : " + billNo);
        System.out.println("Customer     : " + customerName);
        System.out.println("Table No     : " + tableNo);
        System.out.println("Date & Time  : " + now.format(format));

        System.out.println("------------------------------------------");

        System.out.printf("%-12s %-6s %-8s%n",
                "Item",
                "Qty",
                "Amount");

        System.out.println("------------------------------------------");

        for (int i = 0; i < items.length; i++) {

            if (quantity[i] > 0) {

                double amount = quantity[i] * prices[i];

                subtotal += amount;

                System.out.printf("%-12s %-6d ₹%.2f%n",
                        items[i],
                        quantity[i],
                        amount);

            }

        }

        double gst = subtotal * 0.05;

        double discount = 0;

        if (subtotal > 1000) {
            discount = subtotal * 0.10;
        }

        double grandTotal = subtotal + gst - discount;

        System.out.println("------------------------------------------");

        System.out.printf("Subtotal      : ₹%.2f%n", subtotal);
        System.out.printf("GST (5%%)      : ₹%.2f%n", gst);
        System.out.printf("Discount      : ₹%.2f%n", discount);

        System.out.println("------------------------------------------");

        System.out.printf("Grand Total   : ₹%.2f%n", grandTotal);

        System.out.println("------------------------------------------");

        System.out.println("\nSelect Payment Method");
        System.out.println("1. Cash");
        System.out.println("2. Card");
        System.out.println("3. UPI");

        System.out.print("Choice : ");

        int payment = sc.nextInt();

        switch (payment) {

            case 1:
                System.out.println("Payment : Cash");
                break;

            case 2:
                System.out.println("Payment : Card");
                break;

            case 3:
                System.out.println("Payment : UPI");
                break;

            default:
                System.out.println("Payment : Unknown");

        }

        System.out.println("\nThank You For Visiting!");
        System.out.println("Please Visit Again!");

        billNo++;

        for (int i = 0; i < quantity.length; i++) {
            quantity[i] = 0;
        }

    }
}