import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Expense {
    private int id;
    private double amount;
    private String category;
    private LocalDateTime date;

    public Expense(int id, double amount, String category, LocalDateTime date)  {
        this.id = id;
        this.amount = amount;
        this.category = category;
        this.date = date;
    }

    public Expense(double amount, String category, LocalDateTime date) {
        this.amount = amount;
        this.category = category;
        this.date = date;
    }

    public int getId() { return id; }
    public double getAmount() { return amount; }
    public String getCategory() { return category; }
    public LocalDateTime getDate() { return date; }

    @Override
    public String toString() {
       DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MMM-yyyy hh:mm a");
 return id + " | " + amount + " | " + category + " | " + date.format(formatter);
    }
}
