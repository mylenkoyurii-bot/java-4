package ua.exception;

// Наслідуємо від Exception, щоб зробити його Checked Exception
public class InvalidDataException extends Exception {

    /**
     * Конструктор для повідомлення про помилку.
     * @param message деталі помилки
     */
    public InvalidDataException(String message) {
        super(message);
    }

    /**
     * Конструктор для обгортання іншого винятку (наприклад, NumberFormatException)
     * із додаванням контексту.
     * @param message деталі помилки
     * @param cause первинний виняток
     */
    public InvalidDataException(String message, Throwable cause) {
        super(message, cause);
    }
}