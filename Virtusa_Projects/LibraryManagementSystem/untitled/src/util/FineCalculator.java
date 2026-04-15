package util;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class FineCalculator {
    public static double calculateFine(LocalDate issueDate, LocalDate returnDate) {

        if (returnDate.isBefore(issueDate)) {
            return 0.0;
        }
        long days= ChronoUnit.DAYS.between(issueDate, returnDate);
        if (days>7){
            return (days-7)*5.0;
        }
        return 0.0;
    }
}
