package com.antonionrodrigues.curriculo.curriculum;

public enum ExperienceCategory {
    TEACHING("Docência"),
    SPORT("Desporto e animação");

    private final String label;

    ExperienceCategory(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
