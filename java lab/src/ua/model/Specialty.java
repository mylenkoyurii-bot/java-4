package ua.model;

public enum Specialty {
    CARDIOLOGY("Cardiology", "Heart and circulatory system"),
    THERAPY("Therapy", "General internal medicine"),
    NEUROLOGY("Neurology", "Nervous system diseases"),
    SURGERY("Surgery", "Surgical procedures"),
    PEDIATRICS("Pediatrics", "Children's medicine"),
    PSYCHIATRY("Psychiatry", "Mental health");

    private final String name;
    private final String description;

    Specialty(String name, String description) {
        this.name = name;
        this.description = description;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public boolean isSurgical() {
        return this == SURGERY;
    }
}