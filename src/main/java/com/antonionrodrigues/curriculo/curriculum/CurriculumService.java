package com.antonionrodrigues.curriculo.curriculum;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class CurriculumService {

    private final EducationRepository educationRepository;
    private final ExperienceRepository experienceRepository;

    public CurriculumService(EducationRepository educationRepository,
                             ExperienceRepository experienceRepository) {
        this.educationRepository = educationRepository;
        this.experienceRepository = experienceRepository;
    }

    public List<EducationView> education(EducationCategory category) {
        List<Education> education = new ArrayList<>(educationRepository.findByCategory(category));
        education.sort(Comparator.comparing(Education::getStartDate).reversed());
        return EducationView.of(education);
    }

    public List<EducationView> education(EducationCategory category, EducationSort sort, boolean ascending) {
        List<Education> education = new ArrayList<>(educationRepository.findByCategory(category));
        Comparator<Education> comparator = switch (sort) {
            case START -> Comparator.comparing(Education::getStartDate);
            case END -> Comparator.comparing(Education::getEndDate,
                    Comparator.nullsLast(Comparator.naturalOrder()));
        };
        education.sort(ascending ? comparator : comparator.reversed());
        return EducationView.of(education);
    }

    public List<ExperienceView> experience(ExperienceCategory category, ExperienceSort sort, boolean ascending) {
        List<Experience> experiences = new ArrayList<>(experienceRepository.findByCategory(category));
        Comparator<Experience> comparator = switch (sort) {
            case START -> Comparator.comparing(Experience::getStartDate);
            case END -> Comparator.comparing(Experience::getEndDate,
                    Comparator.nullsLast(Comparator.naturalOrder()));
            case DURATION -> Comparator.comparingLong(Experience::durationInMonths);
        };
        experiences.sort(ascending ? comparator : comparator.reversed());
        return ExperienceView.of(experiences);
    }

    public long educationCount() {
        return educationRepository.count();
    }

    public long experienceCount() {
        return experienceRepository.count();
    }

    public boolean isOngoing(ExperienceView experience) {
        return experience.period().endsWith("Presente");
    }

    /** Used by the seeder and tests. */
    public static LocalDate year(int year) {
        return LocalDate.of(year, 1, 1);
    }
}
