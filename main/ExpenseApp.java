package com.codegnan.main;

import com.codegnan.dao.ExpenseDAO;
import com.codegnan.model.Expense;   
import java.sql.Date;               
import java.util.Scanner;

public class ExpenseApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n==== Expense Tracker ====");
            System.out.println("1. Add Expense");
            System.out.println("2. View Expenses");
            System.out.println("3. Update Expense");
            System.out.println("4. Delete Expense");
            System.out.println("5. Total by Category");
            System.out.println("6. Exit");

            System.out.print("Choose: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    sc.nextLine();
                    System.out.print("Title: ");
                    String title = sc.nextLine();
                    System.out.print("Category: ");
                    String cat = sc.nextLine();
                    System.out.print("Amount: ");
                    double amt = sc.nextDouble();
                    System.out.print("Date (yyyy-mm-dd): ");
                    Date date = Date.valueOf(sc.next());

                    ExpenseDAO.addExpense(new Expense(title, cat, amt, date));
                    break;

                case 2:
                    ExpenseDAO.viewExpenses();
                    break;

                case 3:
                    System.out.print("Expense ID: ");
                    int uid = sc.nextInt();
                    System.out.print("New Amount: ");
                    double newAmt = sc.nextDouble();
                    ExpenseDAO.updateExpense(uid, newAmt);
                    break;

                case 4:
                    System.out.print("Expense ID: ");
                    int did = sc.nextInt();
                    ExpenseDAO.deleteExpense(did);
                    break;

                case 5:
                    sc.nextLine();
                    System.out.print("Category: ");
                    String c = sc.nextLine();
                    ExpenseDAO.totalByCategory(c);
                    break;

                case 6:
                    System.out.println("Bye!");
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
