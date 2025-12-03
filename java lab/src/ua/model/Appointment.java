package ua.model;

import java.time.LocalDateTime;
import java.util.Objects;

// Record для запису на прийом, незмінний клас
public record Appointment(
        Patient patient,
        Doctor doctor,
        LocalDateTime appointmentDateTime,
        AppointmentStatus status
) {

    // Компактний конструктор для валідації
    public Appointment {
        // Забезпечуємо, що жоден з ключових об'єктів не є null
        Objects.requireNonNull(patient, "Patient cannot be null.");
        Objects.requireNonNull(doctor, "Doctor cannot be null.");
        Objects.requireNonNull(status, "Status cannot be null.");

        // Перевірка, що дата прийому не в минулому
        if (appointmentDateTime == null || appointmentDateTime.isBefore(LocalDateTime.now().minusHours(1))) {
            throw new IllegalArgumentException("Appointment time must be in the present or future.");
        }
    }

    /**
     * Статичний фабричний метод для створення запланованого прийому.
     */
    public static Appointment schedule(Patient patient, Doctor doctor, LocalDateTime appointmentDateTime) {
        return new Appointment(patient, doctor, appointmentDateTime, AppointmentStatus.SCHEDULED);
    }

    /**
     * Повертає новий об'єкт Appointment зі статусом COMPLETED (завершено).
     */
    public Appointment complete() {
        return new Appointment(this.patient, this.doctor, this.appointmentDateTime, AppointmentStatus.COMPLETED);
    }

    /**
     * Повертає новий об'єкт Appointment зі статусом CANCELLED (скасовано).
     */
    public Appointment cancel() {
        return new Appointment(this.patient, this.doctor, this.appointmentDateTime, AppointmentStatus.CANCELLED);
    }

    /**
     * Повертає новий об'єкт Appointment зі статусом RESCHEDULED (перенесено).
     */
    public Appointment reschedule(LocalDateTime newDateTime) {
        return new Appointment(this.patient, this.doctor, newDateTime, AppointmentStatus.RESCHEDULED);
    }
}