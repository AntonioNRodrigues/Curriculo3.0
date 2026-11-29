package com.antonionrodrigues.curriculo.curriculum;

public enum EducationCategory {
    UNIVERSITY("Universidade"),
    PROGRAMMING("Cursos e formação em programação"),
    SPORT("Formação desportiva");

    private final String label;

    EducationCategory(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
