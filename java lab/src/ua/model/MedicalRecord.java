package ua.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class MedicalRecord {
    private Patient patient;
    private String diagnosis;
    private List<Medication> treatments; // Список іммутабельних об'єктів Medication
    private LocalDateTime recordDateTime;

    public MedicalRecord(Patient patient, String diagnosis, List<Medication> treatments, LocalDateTime recordDateTime) {
        setPatient(patient);
        setDiagnosis(diagnosis);
        // Захисне копіювання: створюємо новий ArrayList для внутрішнього стану
        setTreatments(treatments != null ? new ArrayList<>(treatments) : new ArrayList<>());
        setRecordDateTime(recordDateTime);
    }

    public static MedicalRecord create(Patient patient, String diagnosis, List<Medication> treatments, LocalDateTime recordDateTime) {
        return new MedicalRecord(patient, diagnosis, treatments, recordDateTime);
    }

    public Patient getPatient() {
        return patient;
    }

    public void setPatient(Patient patient) {
        if (patient == null) {
            throw new IllegalArgumentException("Patient cannot be null");
        }
        this.patient = patient;
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    public void setDiagnosis(String diagnosis) {
        if (diagnosis == null || diagnosis.trim().isEmpty()) {
            throw new IllegalArgumentException("Diagnosis cannot be empty");
        }
        this.diagnosis = diagnosis.trim();
    }

    public List<Medication> getTreatments() {
        // Захисне копіювання: повертаємо копію списку, щоб уникнути зовнішньої зміни
        return new ArrayList<>(treatments);
    }

    public void setTreatments(List<Medication> treatments) {
        this.treatments = treatments != null ? new ArrayList<>(treatments) : new ArrayList<>();
    }

    public void addTreatment(Medication medication) {
        if (medication == null) {
            throw new IllegalArgumentException("Medication cannot be null");
        }
        treatments.add(medication);
    }

    public LocalDateTime getRecordDateTime() {
        return recordDateTime;
    }

    public void setRecordDateTime(LocalDateTime recordDateTime) {
        if (recordDateTime == null) {
            throw new IllegalArgumentException("Record date/time cannot be null");
        }
        this.recordDateTime = recordDateTime;
    }

    @Override
    public String toString() {
        return "MedicalRecord{" +
                "patient=" + patient.getPatientId() +
                ", diagnosis='" + diagnosis + '\'' +
                ", treatments=" + treatments.size() + " items" +
                ", recordDateTime=" + recordDateTime.toLocalDate() +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof MedicalRecord)) return false;
        MedicalRecord that = (MedicalRecord) o;
        return Objects.equals(patient, that.patient) &&
                Objects.equals(diagnosis, that.diagnosis) &&
                Objects.equals(treatments, that.treatments) &&
                Objects.equals(recordDateTime, that.recordDateTime);
    }

    @Override
    public int hashCode() {
        return Objects.hash(patient, diagnosis, treatments, recordDateTime);
    }
}