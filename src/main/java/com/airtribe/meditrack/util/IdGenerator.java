package com.airtribe.meditrack.util;

import java.util.concurrent.atomic.AtomicInteger;

public final class IdGenerator {
    private static final IdGenerator EAGER_INSTANCE = new IdGenerator();
    private static final AtomicInteger PATIENT_COUNTER;
    private static final AtomicInteger DOCTOR_COUNTER;
    private static final AtomicInteger APPOINTMENT_COUNTER;
    private static final AtomicInteger BILL_COUNTER;

    static {
        PATIENT_COUNTER = new AtomicInteger(1000);
        DOCTOR_COUNTER = new AtomicInteger(1000);
        APPOINTMENT_COUNTER = new AtomicInteger(1000);
        BILL_COUNTER = new AtomicInteger(1000);
    }

    private IdGenerator() {
    }

    public static IdGenerator eagerInstance() {
        return EAGER_INSTANCE;
    }

    public static IdGenerator lazyInstance() {
        return LazyHolder.INSTANCE;
    }

    private static class LazyHolder {
        private static final IdGenerator INSTANCE = new IdGenerator();
    }

    public String nextPatientId() {
        return "P" + PATIENT_COUNTER.incrementAndGet();
    }

    public String nextDoctorId() {
        return "D" + DOCTOR_COUNTER.incrementAndGet();
    }

    public String nextAppointmentId() {
        return "A" + APPOINTMENT_COUNTER.incrementAndGet();
    }

    public String nextBillId() {
        return "B" + BILL_COUNTER.incrementAndGet();
    }
}
