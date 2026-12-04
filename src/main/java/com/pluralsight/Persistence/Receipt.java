package com.pluralsight.Persistence;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class Receipt {
    private final LocalDateTime placedAt;
    private final String details;
    private final double total;

    public Receipt(LocalDateTime placedAt, String details, double total) {
        this.placedAt = placedAt;
        this.details = details;
        this.total = total;
    }

    public LocalDateTime getPlacedAt() {
        return placedAt;
    }

    public String format() {
        String date = placedAt.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        String line = "----------------------------------------";

        return String.format(Locale.US, """
            %s
            TACOHOLIC RECEIPT
            Date: %s
            %s
            %s
            %s
            Total: $%.2f
            %s
            """, line, date, line, details.stripTrailing(), line, total, line);
    }
}