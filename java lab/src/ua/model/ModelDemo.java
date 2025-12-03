package ua.model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

public class ModelDemo {

    public static void runPackageDemo() {
        System.out.println("--- Model Demo Start ---");

        Patient patient1 = Patient.create("Ivan", "Petrov", "P-003", LocalDate.of(1990, 5, 15));
        Patient patient2 = Patient.create("Elena", "Koval", "P-001", LocalDate.of(1985, 3, 22));
        Doctor doctor1 = Doctor.of("Natalia", "Gonchar", Specialty.CARDIOLOGY);

        // Використання record-методу доступу
        System.out.println("[MD] Created Patient 1 ID: " + patient1.patientId());

        Appointment apt1 = Appointment.schedule(patient1, doctor1, LocalDateTime.now().plusDays(3));

        List<Patient> patients = Arrays.asList(patient1, patient2);

        // Виправлення помилки типу: List<Patient> коректно призначається
        Patient p = patients.get(0);

        // 4. Демонстрація Медичних Записів
        Medication med1 = Medication.create("Aspirin", "100mg", "Take once daily");
        MedicalRecord record1 = MedicalRecord.create(
                patient1,
                "Hypertension",
                Arrays.asList(med1),
                LocalDateTime.now()
        );

        // ВИПРАВЛЕННЯ: Використовуємо геттери класу MedicalRecord
        // Це виправляє помилку: cannot find symbol method patient()
        System.out.println("\n[MD] Created Medical Record for: " + record1.getPatient().getPatientId());

        System.out.println("--- Model Demo End ---");
    }
}