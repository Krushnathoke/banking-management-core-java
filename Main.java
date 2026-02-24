import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        BankService bankService = new BankService();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n🏦 Banking Management System");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Check Balance");
            System.out.println("5. Transaction History");
            System.out.println("6. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Account Number: ");
                    int accNo = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Account Holder Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Initial Balance: ");
                    double balance = sc.nextDouble();
                    bankService.createAccount(accNo, name, balance);
                    break;

                case 2:
                    System.out.print("Enter Account Number: ");
                    accNo = sc.nextInt();
                    System.out.print("Enter Deposit Amount: ");
                    double dep = sc.nextDouble();
                    bankService.deposit(accNo, dep);
                    break;

                case 3:
                    System.out.print("Enter Account Number: ");
                    accNo = sc.nextInt();
                    System.out.print("Enter Withdraw Amount: ");
                    double with = sc.nextDouble();
                    bankService.withdraw(accNo, with);
                    break;

                case 4:
                    System.out.print("Enter Account Number: ");
                    accNo = sc.nextInt();
                    bankService.checkBalance(accNo);
                    break;

                case 5:
                    System.out.print("Enter Account Number: ");
                    accNo = sc.nextInt();
                    bankService.showTransactions(accNo);
                    break;

                case 6:
                    System.out.println("👋 Thank you for using banking system");
                    sc.close();
                    return;

                default:
                    System.out.println("❌ Invalid choice");
            }
        }
    }
}