package ua.util;

// Утилітний клас для валідації та форматування
public class Utils {

    // 1. Усуває помилку: cannot find symbol method isNullOrEmpty
    public static boolean isNullOrEmpty(String s) {
        return s == null || s.trim().isEmpty();
    }

    // Вбудований Helper для простої валідації
    private static class ValidationHelper {
        public static boolean isValidName(String name) {
            return !isNullOrEmpty(name) && name.length() >= 2;
        }
        public static boolean isValidMedicalId(String id) {
            return !isNullOrEmpty(id) && id.matches("[A-Z]-\\d{3}");
        }
    }

    // 2. Усуває помилку: cannot find symbol method formatName
    public static String formatName(String firstName, String lastName) {
        if (firstName == null) firstName = "";
        if (lastName == null) lastName = "";
        return (firstName.trim() + " " + lastName.trim()).trim();
    }

    // 3. Методи, які викликає Patient/Person
    public static boolean isValidName(String name) {
        return ValidationHelper.isValidName(name);
    }

    public static boolean isValidMedicalId(String id) {
        return ValidationHelper.isValidMedicalId(id);
    }
}