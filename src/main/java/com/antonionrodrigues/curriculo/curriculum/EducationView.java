package com.antonionrodrigues.curriculo.curriculum;

import java.util.List;

public record EducationView(
        Long id,
        EducationCategory category,
        String categoryLabel,
        String period,
        String title,
        String description,
        String organisation) {

    public static EducationView of(Education education) {
        return new EducationView(
                education.getId(),
                education.getCategory(),
                education.getCategory().getLabel(),
                period(education),
                education.getTitle(),
                education.getDescription(),
                education.getOrganisation());
    }

    private static String period(Education education) {
        int startYear = education.getStartDate().getYear();
        if (education.getEndDate() == null) {
            return String.valueOf(startYear);
        }
        int endYear = education.getEndDate().getYear();
        return startYear == endYear ? String.valueOf(startYear) : startYear + "–" + endYear;
    }

    public static List<EducationView> of(List<Education> education) {
        return education.stream().map(EducationView::of).toList();
    }
}
