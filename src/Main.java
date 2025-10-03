import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ExpenseDAO dao = new ExpenseDAO();

        while (true) {
            System.out.println("\n--- Expense Tracker ---");
            System.out.println("1. Add Expense");
            System.out.println("2. View Expenses");
            System.out.println("3. Delete Expense");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Amount: ");
                    double amount = sc.nextDouble();
                    sc.nextLine();
                    System.out.print("Category: ");
                    String category = sc.nextLine();
                    System.out.print("Do you want to enter date manually? (y/n): ");
String option = sc.nextLine();

LocalDateTime dateTime;
if (option.equalsIgnoreCase("y")) {
    System.out.print("Enter date (dd-MM-yyyy HH:mm): ");
    String dateStr = sc.nextLine();
    DateTimeFormatter inputFormat = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");
    dateTime = LocalDateTime.parse(dateStr, inputFormat);
} else {
    dateTime = LocalDateTime.now();   // ✅ auto timestamp
}

dao.addExpense(new Expense(amount, category, dateTime));

                    System.out.println("Expense added!");
                    break;

                case 2:
                    System.out.println("Expenses:");
                    dao.getAllExpenses().forEach(System.out::println);
                    break;

                case 3:
                    System.out.print("Enter ID to delete: ");
                    int id = sc.nextInt();
                    dao.deleteExpense(id);
                    System.out.println("Expense deleted!");
                    break;

                case 4:
                    System.out.println("Goodbye!");
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
