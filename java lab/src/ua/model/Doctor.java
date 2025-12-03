package ua.model;

import ua.util.Utils; // ЗНИКНЕННЯ ПОМИЛКИ: Cannot resolve symbol 'Utils'
import java.util.Objects;
import java.util.Comparator;

public record Doctor(
        String firstName,
        String lastName,
        Specialty specialty
) implements Comparable<Doctor> {

    // Компактний конструктор
    public Doctor {
        Objects.requireNonNull(firstName, "First name cannot be null.");
        Objects.requireNonNull(lastName, "Last name cannot be null.");
        Objects.requireNonNull(specialty, "Specialty cannot be null.");

        // ВИПРАВЛЕННЯ: Використовуємо існуючий Utils.isNullOrEmpty
        if (Utils.isNullOrEmpty(firstName) || Utils.isNullOrEmpty(lastName)) {
            throw new IllegalArgumentException("Doctor name cannot be empty.");
        }
    }

    public static Doctor of(String firstName, String lastName, Specialty specialty) {
        return new Doctor(firstName, lastName, specialty);
    }

    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public Specialty getSpecialty() { return specialty; }

    @Override
    public int compareTo(Doctor other) {
        int lastNameComparison = this.lastName.compareTo(other.lastName);
        if (lastNameComparison != 0) {
            return lastNameComparison;
        }
        return this.firstName.compareTo(other.firstName);
    }

    public static final Comparator<Doctor> BY_SPECIALTY = (d1, d2) ->
            d1.specialty.getName().compareTo(d2.specialty.getName());

    public static final Comparator<Doctor> BY_FIRST_NAME =
            Comparator.comparing(Doctor::firstName);
}