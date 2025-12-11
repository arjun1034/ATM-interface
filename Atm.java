import java.util.Scanner;

class Atm {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int bal = 10000;
        int deposit, withdraw;
        int pin = 2005;
        int userPin;

        System.out.print("Enter Pin: ");
        userPin = sc.nextInt();

        if (userPin != pin) {
            System.out.println("Wrong Pin");
            return;
        }

        System.out.println("\n---------- ATM MENU ----------");
        System.out.println("1. Balance ");
        System.out.println("2. Withdraw");
        System.out.println("3. Deposit");
        System.out.println("4. Transfer");
        System.out.println("5. Exit");
        System.out.print("Enter choice: ");

        int choice = sc.nextInt();   

        switch (choice) {

            case 1:
                System.out.println("Your Balance: " + bal);
                break;

            case 2:
                System.out.print("Enter amount to withdraw: ");
                withdraw = sc.nextInt();    

                if (withdraw <= bal) {
                    bal -= withdraw;
                    System.out.println("Withdraw Successful!");
                    System.out.println("Remaining Balance: " + bal);
                } else {
                    System.out.println("Insufficient Balance!");
                }
                break;

            case 3:
                System.out.print("Enter amount to deposit: ");
                deposit = sc.nextInt();  
                bal += deposit;
                System.out.println("Deposit Successful!");
                System.out.println("Updated Balance: " + bal);
                break;

            case 4:
                System.out.print("Enter amount to transfer: ");
                int transfer = sc.nextInt();

                System.out.print("Enter receiver's account number: ");
                int rc = sc.nextInt();

                if (transfer <= bal) {
                    bal -= transfer;   
                    System.out.println("Transfer Successful to Account: " + rc);
                    System.out.println("Remaining Balance: " + bal);
                } else {
                    System.out.println("Insufficient Balance!");
                }
                break;

            case 5:
                System.out.println("Thank You For Using ATM Service!");
                break;

            default:
                System.out.println("Invalid Option!");
        }

        sc.close();
    }
}
