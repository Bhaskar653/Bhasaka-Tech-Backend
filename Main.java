import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    Scanner sc = new Scanner(System.in);
    static List<BankAccount> accountList = new ArrayList<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println(" Banking System Menu");
            System.out.println("==============================================");
            System.out.println("1 for Create Account");
            System.out.println("2 for Deposit Money");
            System.out.println("3 for  Withdraw Money");
            System.out.println("4 for  View Account Details");
            System.out.println("5 for Exit");
            System.out.print("Choose one option : ");

            int n = sc.nextInt();

            switch (n) {
                case 1:
                    System.out.println("1 for Savings Account");
                    System.out.println("2 for Current Account");
                    System.out.print("Choose type account : ");
                    int type = sc.nextInt();

                   System.out.print("Enter Account Number: ");
                    int accNo = sc.nextInt();


                    System.out.print("Enter Holder Name: ");
                    String name = sc.next();

                    System.out.print("Enter Balance : ");
                    double bal = sc.nextDouble();

                    if (type == 1) {
                        accountList.add(new SavingsAccount(accNo, name, bal));
                        System.out.println("Savings Account created....!");
                    } else if (type == 2) {
                        accountList.add(new CurrentAccount(accNo, name, bal));
                        System.out.println("Current Account created....!");
                    }
                    break;

                case 2:
                    BankAccount acc = checkAccount(accountList, sc);
                    if (acc != null) {
                        System.out.print("Enter amount to deposit: ");
                        acc.deposit(sc.nextDouble());
                    }
                    break;

                case 3:
                    acc = checkAccount(accountList, sc);
                    if (acc != null) {
                        System.out.print("Enter amount to withdraw: ");
                        acc.withdraw(sc.nextDouble());
                    }
                    break;
                case 4:
                    acc = checkAccount(accountList, sc);
                    if (acc != null) {
                        acc.displayBalance();
                    }
                    break;

                case 5:
                    System.out.println("Thank you Exiting...");
                    sc.close();
                    return;
            }
        }
    }

    public static BankAccount checkAccount(List<BankAccount> accountList, Scanner sc) {
        System.out.print("Enter Account Number: ");
        int accNo = sc.nextInt();

        for (BankAccount acc : accountList) {
            if (acc.getAccountNumber() == accNo) {
                return acc;
            }
        }
        System.out.println("Account not found!");
        return null;
    }
}
