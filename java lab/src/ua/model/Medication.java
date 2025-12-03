package ua.model;

import java.util.Objects;

// Record для ліків, незмінний клас
public record Medication(String name, String dosage, String instructions) {

    // Компактний конструктор для валідації
    public Medication {
        // Використовуємо Objects.requireNonNull для перевірки на null
        Objects.requireNonNull(name, "Medication name cannot be null.");
        Objects.requireNonNull(dosage, "Dosage cannot be null.");
        Objects.requireNonNull(instructions, "Instructions cannot be null.");

        // Додаткова перевірка на порожні рядки
        if (name.trim().isEmpty() || dosage.trim().isEmpty() || instructions.trim().isEmpty()) {
            throw new IllegalArgumentException("Medication fields cannot be empty.");
        }
    }

    /**
     * Статичний фабричний метод для створення об'єкта Medication.
     */
    public static Medication create(String name, String dosage, String instructions) {
        return new Medication(name, dosage, instructions);
    }

    /**
     * Повертає формат для виведення.
     */
    public String getDisplayFormat() {
        return String.format("%s (%s) - %s", name, dosage, instructions);
    }
}