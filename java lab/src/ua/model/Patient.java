package ua.model;

import ua.util.Utils;
import java.time.LocalDate;
import java.util.Objects;
import java.util.Comparator;

public record Patient(
        String firstName,
        String lastName,
        String patientId,
        LocalDate dateOfBirth
) implements Comparable<Patient> {

    public Patient {
        Objects.requireNonNull(firstName, "First name cannot be null.");
        Objects.requireNonNull(lastName, "Last name cannot be null.");
        Objects.requireNonNull(patientId, "Patient ID cannot be null.");
        Objects.requireNonNull(dateOfBirth, "Date of birth cannot be null.");

        // Використовуємо виправлений Utils.isNullOrEmpty
        if (Utils.isNullOrEmpty(firstName) || Utils.isNullOrEmpty(lastName) || Utils.isNullOrEmpty(patientId)) {
            throw new IllegalArgumentException("Patient details (name or ID) cannot be empty.");
        }
    }

    public static Patient create(String firstName, String lastName, String patientId, LocalDate dateOfBirth) {
        return new Patient(firstName, lastName, patientId, dateOfBirth);
    }

    public String getPatientId() { return patientId; } // Повертаємо для сумісності з попередніми версіями
    public String getLastName() { return lastName; }

    // ЛР 5: COMPARABLE
    @Override
    public int compareTo(Patient other) {
        return this.patientId.compareTo(other.patientId);
    }

    // ЛР 5: COMPARATOR
    public static final Comparator<Patient> BY_LAST_NAME = (p1, p2) -> p1.lastName.compareTo(p2.lastName);
    public static final Comparator<Patient> BY_DATE_OF_BIRTH = (p1, p2) -> p2.dateOfBirth.compareTo(p1.dateOfBirth);
}