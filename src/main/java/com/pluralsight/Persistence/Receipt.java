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

        return String.format(Locale.US,
                "Tacoholic Receipt%nDate: %s%n%n%s%n%nTotal: $%.2f%n",
                date, details.stripTrailing(), total);
    }
}