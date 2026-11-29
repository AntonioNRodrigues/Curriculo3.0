package com.antonionrodrigues.curriculo.curriculum;

import java.time.format.DateTimeFormatter;
import java.util.List;

public record ExperienceView(
        Long id,
        ExperienceCategory category,
        String categoryLabel,
        String period,
        String job,
        String activities,
        String place,
        String note) {

    private static final DateTimeFormatter MONTH_YEAR = DateTimeFormatter.ofPattern("MM/yyyy");

    public static ExperienceView of(Experience experience) {
        return new ExperienceView(
                experience.getId(),
                experience.getCategory(),
                experience.getCategory().getLabel(),
                period(experience),
                experience.getJob(),
                experience.getActivities(),
                experience.getPlace(),
                experience.getNote());
    }

    private static String period(Experience experience) {
        String start = MONTH_YEAR.format(experience.getStartDate());
        String end = experience.getEndDate() == null
                ? "Presente"
                : MONTH_YEAR.format(experience.getEndDate());
        return start + " – " + end;
    }

    public static List<ExperienceView> of(List<Experience> experiences) {
        return experiences.stream().map(ExperienceView::of).toList();
    }
}
