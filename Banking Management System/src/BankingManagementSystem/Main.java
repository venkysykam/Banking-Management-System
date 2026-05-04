package BankingManagementSystem;


import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        UserService userService = new UserService();
        BankService bankService = new BankService();

        while(true) {

            System.out.println("\n===== Online Banking System =====");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");

            System.out.print("Choose option: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch(choice) {

                case 1:
                    userService.register();
                    break;

                case 2:

                    int userId = userService.login();

                    if(userId != -1) {

                        while(true) {

                            System.out.println("\n--- Banking Menu ---");
                            System.out.println("1. Deposit");
                            System.out.println("2. Withdraw");
                            System.out.println("3. Check Balance");
                            System.out.println("4. Transfer Money");
                            System.out.println("5. Logout");

                            int option = sc.nextInt();

                            switch(option) {

                                case 1:
                                    bankService.deposit(userId);
                                    break;

                                case 2:
                                    bankService.withdraw(userId);
                                    break;

                                case 3:
                                    bankService.checkBalance(userId);
                                    break;

                                case 4:
                                    bankService.transferMoney(userId);
                                    break;

                                case 5:
                                    System.out.println("Logged out");
                                    break;
                            }

                            if(option == 5)
                                break;
                        }

                    }

                    break;

                case 3:
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}
