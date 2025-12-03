package ua.model;

import ua.util.Utils; // ЗНИКНЕННЯ ПОМИЛКИ: Cannot resolve symbol 'Utils'
import java.util.Objects;

public class Person {
    private String firstName;
    private String lastName;
    protected String internalNote;

    public Person(String firstName, String lastName) {
        setFirstName(firstName);
        setLastName(lastName);
        this.internalNote = "created:" + System.currentTimeMillis();
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        if (!Utils.isValidName(firstName)) {
            throw new IllegalArgumentException("Invalid first name: " + firstName);
        }
        this.firstName = firstName.trim();
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        if (!Utils.isValidName(lastName)) {
            throw new IllegalArgumentException("Invalid last name: " + lastName);
        }
        this.lastName = lastName.trim();
    }

    protected String protectedInfo() {
        return "[Person internalNote=" + internalNote + "]";
    }

    @Override
    public String toString() {
        return "Person{" +
                "name='" + Utils.formatName(firstName, lastName) + '\'' + // ЗНИКНЕННЯ ПОМИЛКИ: formatName
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Person)) return false;
        Person person = (Person) o;
        return Objects.equals(firstName, person.firstName) &&
                Objects.equals(lastName, person.lastName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(firstName, lastName);
    }
}