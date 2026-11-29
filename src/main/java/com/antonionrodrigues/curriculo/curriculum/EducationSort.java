package com.antonionrodrigues.curriculo.curriculum;

public enum EducationSort {
    START("Início"),
    END("Fim");

    private final String label;

    EducationSort(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }

    public static EducationSort from(String value) {
        for (EducationSort sort : values()) {
            if (sort.name().equalsIgnoreCase(value)) {
                return sort;
            }
        }
        return START;
    }
}
