package Bank.App;

import java.util.Scanner;

import Bank.InterFace_Service.rbi;
import Bank.implement__Service.ICICI;

public class BankApplication {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        rbi r = new ICICI();
        boolean flag = true;

        while (flag) {
            System.out.println("\n========= ICICI BANK MENU =========");
            System.out.println("1. Create Account");
            System.out.println("2. View Account Details");
            System.out.println("3. Deposit Money");
            System.out.println("4. Withdraw Money");
            System.out.println("5. Show Balance");
            System.out.println("6. Update Mobile Number");
            System.out.println("7. Update Address");
            System.out.println("8. Exit");
            System.out.print("Enter choice: ");

            int ch = sc.nextInt();
            switch (ch) {
                case 1: r.createAccount(); break;
                case 2: r.viewAccountDetails(); break;
                case 3: r.depositeMoney(); break;
                case 4: r.withdrawal(); break;
                case 5: r.showBalance(); break;
                case 6: r.updateMobileNumber(); break;
                case 7: r.updateAddress(); break;
                case 8: flag = false; System.out.println("Thank you for banking with us!"); break;
                default: System.out.println("Invalid Input! Please try again.");
            }
        }
        sc.close();
    }
}