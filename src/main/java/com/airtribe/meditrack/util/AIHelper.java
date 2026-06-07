package com.airtribe.meditrack.util;

import com.airtribe.meditrack.entity.Specialization;

import java.util.Locale;

public final class AIHelper {
    private AIHelper() {
    }

    public static Specialization recommendSpecialization(String symptoms) {
        String normalized = symptoms == null ? "" : symptoms.toLowerCase(Locale.ROOT);
        if (normalized.contains("skin") || normalized.contains("rash") || normalized.contains("acne")) {
            return Specialization.DERMATOLOGY;
        }
        if (normalized.contains("heart") || normalized.contains("chest") || normalized.contains("bp")) {
            return Specialization.CARDIOLOGY;
        }
        if (normalized.contains("ear") || normalized.contains("nose") || normalized.contains("throat")) {
            return Specialization.ENT;
        }
        if (normalized.contains("child") || normalized.contains("baby")) {
            return Specialization.PEDIATRICS;
        }
        if (normalized.contains("bone") || normalized.contains("joint") || normalized.contains("fracture")) {
            return Specialization.ORTHOPEDICS;
        }
        if (normalized.contains("headache") || normalized.contains("nerve")) {
            return Specialization.NEUROLOGY;
        }
        return Specialization.GENERAL_MEDICINE;
    }
}
