package ua.app;

import ua.model.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;

public class Demo2 {
    public static void main(String[] args) {
        System.out.println("=== Lab 2: Enum & Record with Switch Expressions ===\n");

        // 1) Enum: AppointmentStatus демонстрація
        System.out.println("1. AppointmentStatus Enum:");
        for (AppointmentStatus status : AppointmentStatus.values()) {
            System.out.println("  " + status + " -> " + status.getDisplayName() +
                    " (Active: " + status.isActive() + ")");
        }

        // 2) Enum: Specialty демонстрація
        System.out.println("\n2. Specialty Enum:");
        for (Specialty spec : Specialty.values()) {
            System.out.println("  " + spec + " -> " + spec.getName() +
                    " (" + spec.getDescription() + ")");
        }

        // 3) Record: Medication
        System.out.println("\n3. Record: Medication (immutable):");
        Medication med1 = new Medication("Aspirin", "100mg", "Take once daily");
        System.out.println("  med1: " + med1);

        // 4) Record: Appointment
        System.out.println("\n4. Record: Appointment with status:");
        Patient pat1 = Patient.create("John", "Doe", "P-101", LocalDate.of(1990, 5, 15));
        Doctor doc1 = Doctor.of("Alice", "Smith", Specialty.CARDIOLOGY);
        Appointment apt1 = new Appointment(pat1, doc1, LocalDateTime.now().plusDays(5), AppointmentStatus.SCHEDULED);
        System.out.println("  Created: " + apt1);

        // 5) Switch expression для AppointmentStatus
        System.out.println("\n5. Switch Expression for AppointmentStatus:");
        String statusMsg = switch (apt1.status()) {
            case SCHEDULED -> "Appointment is scheduled, please arrive on time";
            case COMPLETED -> "Appointment has been completed";
            case CANCELLED -> "Appointment was cancelled";
            case RESCHEDULED -> "Appointment has been rescheduled";
        };
        System.out.println("  Message: " + statusMsg);

        // 6) Апдейт статусу через record метод
        System.out.println("\n6. Record methods (immutable updates):");
        Appointment apt2 = apt1.complete();
        System.out.println("  Original: " + apt1.status());
        System.out.println("  Completed: " + apt2.status());

        System.out.println("\n=== Demo 2 finished ===");
    }
}