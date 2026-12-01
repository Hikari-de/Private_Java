package model;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public interface Perishable {
    LocalDate getExpiryDate();

    default boolean isExpired() {
        return LocalDate.now().isAfter(getExpiryDate());
    }

    default long daysLeft() {
        return ChronoUnit.DAYS.between(LocalDate.now(), getExpiryDate());
    }
}
