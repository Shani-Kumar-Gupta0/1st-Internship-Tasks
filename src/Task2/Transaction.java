package Task2;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaction {
    final private String detail;
    final private String timestamp;

    public Transaction(String detail) {
        this.detail = detail;
        this.timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    }

    public String toString() {
        return timestamp + " - " + detail;
    }
}
