package ua.model;

/**
 * Перерахування статусів для запису на прийом.
 */
public enum AppointmentStatus {
    SCHEDULED("Заплановано"),
    COMPLETED("Завершено"),
    CANCELLED("Скасовано"),
    RESCHEDULED("Перенесено");

    private final String displayName;

    AppointmentStatus(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    public boolean isActive() {
        return this == SCHEDULED || this == RESCHEDULED;
    }
}