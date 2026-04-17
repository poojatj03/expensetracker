import java.util.Scanner;
import services.*;
import models.*;

public class MainApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        UserDAO userDAO = new UserDAO();
        ExpenseDAO expenseDAO = new ExpenseDAO();

        int userId = -1;

        // LOGIN / REGISTER
        while (true) {
            System.out.println("\n1.Register\n2.Login\n3.Exit");

            int ch = sc.nextInt();
            sc.nextLine();

            if (ch == 1) {
                System.out.print("Name: ");
                String name = sc.nextLine();

                System.out.print("Email: ");
                String email = sc.nextLine();

                System.out.print("Password: ");
                String pass = sc.nextLine();

                boolean registered = userDAO.register(new User(name, email, pass));
                if (registered) {
                    System.out.println("[SUCCESS] Registered Successfully");
                } else {
                    System.out.println("[FAILED] Registration Failed");
                }
            }

            else if (ch == 2) {
                System.out.print("Email: ");
                String email = sc.nextLine();

                System.out.print("Password: ");
                String pass = sc.nextLine();

                userId = userDAO.login(email, pass);

                if (userId != -1) {
                    System.out.println("[SUCCESS] Login Successful");
                    break;
                } else {
                    System.out.println("[FAILED] Login Failed - Invalid Email or Password");
                }
            }

            else System.exit(0);
        }

        // EXPENSE MENU
        while (true) {
            System.out.println("\n1.Add\n2.View\n3.Monthly\n4.Suggestion\n5.Exit");

            int ch = sc.nextInt();
            sc.nextLine();

            if (ch == 1) {
                System.out.print("Amount: ");
                double amt = sc.nextDouble();
                sc.nextLine();

                System.out.print("Category: ");
                String cat = sc.nextLine();

                System.out.print("Description: ");
                String desc = sc.nextLine();

                System.out.print("Date: ");
                String date = sc.nextLine();

                expenseDAO.addExpense(userId, amt, cat, desc, date);
            }

            else if (ch == 2)
                expenseDAO.viewExpenses(userId);

            else if (ch == 3) {
                System.out.print("Year: ");
                int y = sc.nextInt();

                System.out.print("Month: ");
                int m = sc.nextInt();

                expenseDAO.monthlyTotal(userId, y, m);
            }

            else if (ch == 4)
                expenseDAO.smartSuggestion(userId);

            else System.exit(0);
        }
    }
}