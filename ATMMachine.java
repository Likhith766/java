import java.util.Scanner;


class ATMMachine {

    // Initial balance for the user's account
    private static double balance = 25000.00; // Starting with a default balance of Rs25000.00
    private static Scanner scanner = new Scanner(System.in); // Scanner to get user input

    // Method to display the main menu
    public static void displayMenu() {
        System.out.println("\n*** Welcome to the Simple ATM! ***");
        System.out.println("1. Check Balance");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");
        System.out.println("4. Exit");
        System.out.print("Please choose an option: ");
    }

    // Method to check the account balance
    public static void checkBalance() {
        System.out.printf("Your current balance is: Rs%.2f%n", balance);
    }

    // Method to deposit money into the account
    public static void deposit() {
        System.out.print("Enter amount to deposit: Rs");
        double amount = scanner.nextDouble();

        if (amount > 0) {
            balance += amount;
            System.out.printf("Successfully deposited Rs%.2f.%n", amount);
            System.out.printf("Your new balance is: Rs%.2f%n", balance);
        } else {
            System.out.println("Invalid deposit amount. Please enter a positive number.");
        }
    }

    // Method to withdraw money from the account
    public static void withdraw() {
        System.out.print("Enter amount to withdraw: Rs");
        double amount = scanner.nextDouble();

        if (amount > 0) {
            if (balance >= amount) {
                balance -= amount;
                System.out.printf("Successfully withdrew Rs%.2f.%n", amount);
                System.out.printf("Your new balance is: Rs%.2f%n", balance);
            } else {
                System.out.println("Insufficient funds. Withdrawal failed.");
            }
        } else {
            System.out.println("Invalid withdrawal amount. Please enter a positive number.");
        }
    }

    // Main method to run the program
    public static void main(String[] args) {
        boolean exit = false;

        // Loop to keep the ATM menu running until the user chooses to exit
        while (!exit) {
            displayMenu();
            int choice = scanner.nextInt();

            // Switch statement to handle the user's choice
            switch (choice) {
                case 1:
                    checkBalance();
                    break;
                case 2:
                    deposit();
                    break;
                case 3:
                    withdraw();
                    break;
                case 4:
                    exit = true;
                    System.out.println("Thank you for using the ATM. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
        scanner.close(); // Close the scanner when the program finishes
    }
}
