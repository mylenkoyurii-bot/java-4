package ua.service;

import ua.exception.InvalidDataException;
import ua.model.Medication;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Collectors;

public class MedicalDataService {

    private static final Logger LOGGER = LoggerFactory.getLogger(MedicalDataService.class);
    private static final String CSV_DELIMITER = ";";

    public Medication parseMedicationFromLine(String line) throws InvalidDataException {
        LOGGER.debug("Attempting to parse line: {}", line);

        String[] parts = line.split(CSV_DELIMITER);

        if (parts.length != 3) {
            LOGGER.error("Data error: Incorrect number of fields in line: {}", line);
            throw new InvalidDataException(
                    "Expected 3 fields (name;dosage;instructions), got " + parts.length + " in line: " + line
            );
        }

        try {
            String name = parts[0].trim();
            String dosage = parts[1].trim();
            String instructions = parts[2].trim();

            Medication medication = new Medication(name, dosage, instructions);

            LOGGER.info("Successfully parsed Medication: {}", name);
            return medication;

        } catch (IllegalArgumentException e) {
            LOGGER.error("Data error: Field content validation failed for line: {}", line, e);
            throw new InvalidDataException(
                    "Invalid field content in line: " + line, e
            );
        }
    }

    public List<Medication> readMedicationsFromFile(Path path) throws IOException {
        LOGGER.info("Starting to read medications from file: {}", path);

        try {
            List<Medication> medications = Files.lines(path)
                    .filter(line -> !line.trim().isEmpty())
                    .map(line -> {
                        try {
                            return parseMedicationFromLine(line);
                        } catch (InvalidDataException e) {
                            LOGGER.warn("Skipping line due to invalid data: {}", e.getMessage());
                            return null;
                        }
                    })
                    .filter(java.util.Objects::nonNull)
                    .collect(Collectors.toList());

            LOGGER.info("Finished reading file. Total valid medications read: {}", medications.size());
            return medications;

        } catch (IOException e) {
            LOGGER.error("File processing error for file: {}", path, e);
            throw e;
        }
    }
}