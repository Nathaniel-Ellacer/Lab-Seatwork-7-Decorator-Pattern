import java.util.Scanner;

public class BrewtifulOrderDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Welcome to Brewtiful ===");
        System.out.println("Choose a base coffee:");
        System.out.println("1. Black Coffee (P 100.00)");
        System.out.println("2. Espresso (P 80.00)");
        System.out.print("Enter choice (1 or 2): ");

        int baseChoice = scanner.nextInt();
        Coffee order;

        switch (baseChoice) {
            case 2:
                order = new Espresso();
                break;
            case 1:
            default:
                order = new BlackCoffee();
                break;
        }

        boolean addingToppings = true;
        while (addingToppings) {
            System.out.println("\nCurrent Order: " + order.getDescription());
            System.out.printf("Current Cost: P %.2f%n", order.getCost());
            System.out.println("Add a topping:");
            System.out.println("1. Milk (+P 25.00)");
            System.out.println("2. Caramel Syrup (+P 40.00)");
            System.out.println("3. Finish Order");
            System.out.print("Enter choice: ");

            int toppingChoice = scanner.nextInt();

            switch (toppingChoice) {
                case 1:
                    order = new Milk(order);
                    break;
                case 2:
                    order = new CaramelSyrup(order);
                    break;
                case 3:
                    addingToppings = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
                    break;
            }
        }

        System.out.println("\n=== Final Receipt ===");
        System.out.println("Order: " + order.getDescription());
        System.out.printf("Total Cost: P %.2f%n", order.getCost());

        scanner.close();
    }
}