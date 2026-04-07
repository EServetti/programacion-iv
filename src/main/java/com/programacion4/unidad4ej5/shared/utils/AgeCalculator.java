package com.programacion4.unidad4ej5.shared.utils;
import java.time.LocalDate;
import java.time.Period;

public class AgeCalculator {
    public static int calculateAge(LocalDate birthDate) {
        if (birthDate == null) {
            return 0; // Or throw an IllegalArgumentException
        }
        // Period.between(startDate, endDate) calculates the difference
        return Period.between(birthDate, LocalDate.now()).getYears();
    }
}