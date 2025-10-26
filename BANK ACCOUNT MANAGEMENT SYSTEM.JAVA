import java.sql.*;
import java.util.Scanner;

public class BankManagement {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) throws Exception {
        Connection con = DBConnection.getConnection();
        int choice;

        do {
            System.out.println("\n===== Bank Account Management =====");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Check Balance");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> createAccount(con);
                case 2 -> deposit(con);
                case 3 -> withdraw(con);
                case 4 -> checkBalance(con);
                case 5 -> System.out.println("Thank you! Exiting...");
                default -> System.out.println("Invalid choice!");
            }

        } while (choice != 5);
    }

    static void createAccount(Connection con) throws Exception {
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Initial Deposit: ");
        double amount = sc.nextDouble();

        PreparedStatement ps = con.prepareStatement("INSERT INTO accounts (name, balance) VALUES (?, ?)");
        ps.setString(1, name);
        ps.setDouble(2, amount);
        ps.executeUpdate();
        System.out.println("Account Created Successfully!");
    }

    static void deposit(Connection con) throws Exception {
        System.out.print("Enter Account No: ");
        int acc = sc.nextInt();
        System.out.print("Enter Deposit Amount: ");
        double amt = sc.nextDouble();

        PreparedStatement ps = con.prepareStatement("UPDATE accounts SET balance = balance + ? WHERE acc_no = ?");
        ps.setDouble(1, amt);
        ps.setInt(2, acc);
        int result = ps.executeUpdate();

        if (result > 0)
            System.out.println("Amount Deposited Successfully!");
        else
            System.out.println("Invalid Account Number!");
    }

    static void withdraw(Connection con) throws Exception {
        System.out.print("Enter Account No: ");
        int acc = sc.nextInt();
        System.out.print("Enter Withdrawal Amount: ");
        double amt = sc.nextDouble();

        PreparedStatement ps = con.prepareStatement("UPDATE accounts SET balance = balance - ? WHERE acc_no = ? AND balance >= ?");
        ps.setDouble(1, amt);
        ps.setInt(2, acc);
        ps.setDouble(3, amt);
        int result = ps.executeUpdate();

        if (result > 0)
            System.out.println("Amount Withdrawn Successfully!");
        else
            System.out.println("Insufficient Balance or Invalid Account Number!");
    }

    static void checkBalance(Connection con) throws Exception {
        System.out.print("Enter Account No: ");
        int acc = sc.nextInt();

        PreparedStatement ps = con.prepareStatement("SELECT name, balance FROM accounts WHERE acc_no=?");
        ps.setInt(1, acc);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            System.out.println("Account Holder: " + rs.getString("name"));
            System.out.println("Current Balance: ₹" + rs.getDouble("balance"));
        } else {
            System.out.println("Account Not Found!");
        }
    }
}
