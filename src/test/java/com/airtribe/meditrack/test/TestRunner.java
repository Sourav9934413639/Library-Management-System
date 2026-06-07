package com.airtribe.meditrack.test;

import com.airtribe.meditrack.entity.Appointment;
import com.airtribe.meditrack.entity.AppointmentStatus;
import com.airtribe.meditrack.entity.Bill;
import com.airtribe.meditrack.entity.Doctor;
import com.airtribe.meditrack.entity.Patient;
import com.airtribe.meditrack.entity.SeniorCitizenBill;
import com.airtribe.meditrack.entity.Specialization;
import com.airtribe.meditrack.exception.InvalidDataException;
import com.airtribe.meditrack.service.AppointmentService;
import com.airtribe.meditrack.service.DoctorService;
import com.airtribe.meditrack.service.PatientService;
import com.airtribe.meditrack.service.billing.BillFactory;
import com.airtribe.meditrack.util.AIHelper;
import com.airtribe.meditrack.util.DataStore;

import java.math.BigDecimal;
import java.time.LocalDate;

public class TestRunner {
    public static void main(String[] args) {
        testCrudAndSearch();
        testValidation();
        testAppointmentAndBilling();
        testDeepClone();
        testStreamsAndAiHelper();
        System.out.println("All manual tests passed.");
    }

    private static void testCrudAndSearch() {
        PatientService service = new PatientService(new DataStore<>());
        Patient patient = service.addPatient("Asha", 29, "9876543210", "asha@example.com", "O+");
        assertTrue(service.searchPatient(patient.getId()).isPresent(), "patient should be found by id");
        assertTrue(service.searchPatient("ash", true).size() == 1, "patient should be found by name");
        assertTrue(service.searchPatient(29).size() == 1, "patient should be found by age");
        assertTrue(service.deletePatient(patient.getId()), "patient should be deleted");
    }

    private static void testValidation() {
        try {
            new Patient("P1", "", 0, "123", "bad", "O+");
            throw new AssertionError("invalid patient should fail");
        } catch (InvalidDataException expected) {
            System.out.println("Validation test passed.");
        }
    }

    private static void testAppointmentAndBilling() {
        Patient patient = new Patient("P1", "Rohan", 65, "9876543210", "rohan@example.com", "B+");
        Doctor doctor = new Doctor("D1", "Dr Rao", 38, "9988776655", "rao@example.com",
                Specialization.CARDIOLOGY, new BigDecimal("1000"));
        AppointmentService appointmentService = new AppointmentService(new DataStore<>());
        Appointment appointment = appointmentService.createAppointment(patient, doctor, LocalDate.now().plusDays(1), "chest pain");
        appointmentService.cancelAppointment(appointment.getId());
        assertTrue(appointment.getStatus() == AppointmentStatus.CANCELLED, "appointment should be cancelled");
        Bill bill = BillFactory.createBill(appointment);
        assertTrue(bill instanceof SeniorCitizenBill, "factory should return senior bill subtype");
        assertTrue(bill.generateBill().compareTo(new BigDecimal("1062.00")) == 0, "senior bill should use overridden billing");
    }

    private static void testDeepClone() {
        Patient patient = new Patient("P2", "Mira", 31, "9876543211", "mira@example.com", "A+");
        patient.addMedicalHistory("Allergy");
        Doctor doctor = new Doctor("D2", "Dr Sen", 45, "9988776656", "sen@example.com",
                Specialization.DERMATOLOGY, new BigDecimal("600"));
        Appointment original = new Appointment("A1", patient, doctor, LocalDate.now(), "rash");
        Appointment cloned = original.clone();
        cloned.getPatient().addMedicalHistory("Clone-only note");
        assertTrue(original.getPatient().getMedicalHistory().size() == 1, "clone should have independent patient history");
    }

    private static void testStreamsAndAiHelper() {
        DoctorService doctorService = new DoctorService(new DataStore<>());
        doctorService.addDoctor("Dr A", 40, "9999999991", "a@example.com", Specialization.ENT, new BigDecimal("500"));
        doctorService.addDoctor("Dr B", 41, "9999999992", "b@example.com", Specialization.ENT, new BigDecimal("700"));
        assertTrue(doctorService.searchBySpecialization(Specialization.ENT).size() == 2, "stream filter should find ENT doctors");
        assertTrue(doctorService.averageConsultationFee() == 600.0, "average fee should be calculated");
        assertTrue(AIHelper.recommendSpecialization("skin rash") == Specialization.DERMATOLOGY, "AI helper should recommend dermatology");
    }

    private static void assertTrue(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
