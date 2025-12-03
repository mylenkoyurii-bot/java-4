package ua.util;

// package-private helper: доступний тільки всередині пакету ua.util
class ValidationHelper {

    static boolean isValidName(String name) {
        return name != null && name.trim().length() >= 2;
    }

    static boolean isValidAge(int age) {
        return age >= 0 && age <= 150;
    }

    static boolean isValidMedicalId(String id) {
        return id != null && id.trim().length() >= 3 && id.trim().matches("[A-Za-z0-9\\-]+");
    }
}