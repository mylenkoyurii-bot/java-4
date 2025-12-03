package ua.app;

import ua.exception.InvalidDataException;
import ua.model.Doctor;
import ua.model.Medication;
import ua.model.Patient;
import ua.model.Specialty;
import ua.service.GenericRepository;
import ua.service.MedicalDataService;
import ua.util.IdentityExtractor;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

public class Main {

    private static final Logger LOGGER = LoggerFactory.getLogger(Main.class);

    // ФІНАЛЬНЕ ВИПРАВЛЕННЯ ШЛЯХУ (ЛР 3): Використовуємо Path.of("src", "resources", ...)
    // щоб вказати шлях від кореня проекту, який є надійнішим для IDEA.
    private static final Path MEDICATIONS_FILE_PATH = Path.of("src", "resources", "medications.csv");

    private static final IdentityExtractor<Patient> PATIENT_ID_EXTRACTOR = Patient::patientId;
    private static final IdentityExtractor<Doctor> DOCTOR_ID_EXTRACTOR = item -> item.firstName() + item.lastName();

    public static void main(String[] args) {

        LOGGER.info("*********************************************************");
        LOGGER.info("Lab 5: Sorting Objects Demo started (Professional Logging Enabled).");

        GenericRepository<Patient> patientRepository =
                new GenericRepository<>(PATIENT_ID_EXTRACTOR, Patient.class);

        GenericRepository<Doctor> doctorRepository =
                new GenericRepository<>(DOCTOR_ID_EXTRACTOR, Doctor.class);

        // --- Тестові дані ---
        Patient p1 = Patient.create("Ivan", "Petrenko", "P-103", LocalDate.of(1990, 5, 15));
        Patient p2 = Patient.create("Anna", "Koval", "P-101", LocalDate.of(1995, 10, 20));
        Patient p3 = Patient.create("Stepan", "Zubko", "P-102", LocalDate.of(1985, 1, 1));

        Doctor d1 = Doctor.of("Natalia", "Gonchar", Specialty.CARDIOLOGY);
        Doctor d2 = Doctor.of("Max", "Shevchenko", Specialty.SURGERY);
        Doctor d3 = Doctor.of("Oleg", "Aksel", Specialty.PEDIATRICS);

        // Додавання у репозиторії
        patientRepository.add(p1);
        patientRepository.add(p2);
        patientRepository.add(p3);

        doctorRepository.add(d1);
        doctorRepository.add(d2);
        doctorRepository.add(d3);

        // --- Демонстрація 1: Сортування Patient ---
        LOGGER.info("\n--- 1. Patient Sorting Demo ---");

        List<Patient> sortedByIdAsc = patientRepository.sortByIdentity("ASC");
        LOGGER.info("Sorted by ID (Comparable): {}", sortedByIdAsc.stream()
                .map(Patient::patientId)
                .collect(Collectors.toList()));

        // --- Демонстрація 2: Сортування Doctor ---
        LOGGER.info("\n--- 2. Doctor Sorting Demo ---");

        List<Doctor> sortedBySpecialty = doctorRepository.sort(Doctor.BY_SPECIALTY);
        LOGGER.info("Sorted by Specialty (Comparator): {}", sortedBySpecialty.stream()
                .map(d -> d.lastName() + " (" + d.specialty().getName() + ")")
                .collect(Collectors.toList()));

        // --- Демонстрація 3: File Processing Demo ---
        LOGGER.info("\n--- 3. File Processing Demo (Lab 3) ---");
        MedicalDataService dataService = new MedicalDataService();

        try {
            // Використовуємо абсолютний шлях для логування, щоб показати, де програма шукає файл
            LOGGER.info("Attempting to read file from path: {}", MEDICATIONS_FILE_PATH.toAbsolutePath());
            List<Medication> validMedications = dataService.readMedicationsFromFile(MEDICATIONS_FILE_PATH);

            // Якщо логування DEBUG увімкнене, ви побачите деталі парсингу
            LOGGER.info("Total medications successfully loaded: {}", validMedications.size());

            // Демонстрація зчитаних елементів
            validMedications.forEach(m -> LOGGER.info("  Parsed Medication: {}", m.name()));

        } catch (IOException e) {
            // Обробка, якщо файл все ще не знайдено (проблема з Working Directory)
            LOGGER.error("FATAL: Cannot read the data file. Please check if medications.csv is inside the 'src/resources' folder. Path: {}", MEDICATIONS_FILE_PATH.toAbsolutePath(), e);
        }

        LOGGER.info("*********************************************************");
        LOGGER.info("Application finished.");
    }
}