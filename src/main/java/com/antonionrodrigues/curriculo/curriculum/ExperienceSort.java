package com.antonionrodrigues.curriculo.curriculum;

public enum ExperienceSort {
    START("Início"),
    END("Fim"),
    DURATION("Duração");

    private final String label;

    ExperienceSort(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }

    public static ExperienceSort from(String value) {
        for (ExperienceSort sort : values()) {
            if (sort.name().equalsIgnoreCase(value)) {
                return sort;
            }
        }
        return START;
    }
}
