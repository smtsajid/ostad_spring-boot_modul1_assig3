import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        double accountBalance = 0.0;

        while (true) {

            System.out.println("\nWelcome to the Simple Console ATM!");
            System.out.println("Please select an option:");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Funds");
            System.out.println("3. Withdraw Funds");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            int userChoice = input.nextInt();

            switch (userChoice) {

                case 1:
                    System.out.println("Your current balance is: " + accountBalance + " taka");
                    break;

                case 2:
                    System.out.print("Enter amount to deposit: ");
                    double depositMoney = input.nextDouble();

                    if (depositMoney <= 0) {
                        System.out.println("Invalid amount! Deposit must be positive.");
                    } else {
                        accountBalance += depositMoney;
                        System.out.println("Successfully deposited " + depositMoney + " taka.");
                    }
                    break;

                case 3:
                    System.out.print("Enter amount to withdraw: ");
                    double withdrawMoney = input.nextDouble();

                    if (withdrawMoney <= 0) {
                        System.out.println("Invalid amount! Withdrawal must be positive.");
                    } else if (withdrawMoney > 100) {
                        System.out.println("You can withdraw a maximum of 100 taka per transaction.");
                    } else if (withdrawMoney > accountBalance) {
                        System.out.println("Insufficient balance!");
                    } else {
                        accountBalance -= withdrawMoney;
                        System.out.println("Please collect your cash: " + withdrawMoney + " taka.");
                    }
                    break;

                case 4:
                    System.out.println("Thank you for using the ATM! Goodbye.");
                    input.close();
                    return;

                default:
                    System.out.println("Invalid choice! Please select between 1 and 4.");
            }
        }
    }
}
