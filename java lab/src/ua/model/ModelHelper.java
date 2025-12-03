package ua.model;

// package-private helper: доступний тільки всередині пакету ua.model
class ModelHelper {

    static String packageNote(Person p) {
        // Доступ до protected методу Person.protectedInfo(), оскільки в тому ж пакеті
        return "packageNote:" + p.protectedInfo();
    }
}