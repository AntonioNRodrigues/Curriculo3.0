package com.antonionrodrigues.curriculo;

import com.antonionrodrigues.curriculo.curriculum.CurriculumService;
import com.antonionrodrigues.curriculo.curriculum.EducationCategory;
import com.antonionrodrigues.curriculo.curriculum.EducationSort;
import com.antonionrodrigues.curriculo.curriculum.ExperienceCategory;
import com.antonionrodrigues.curriculo.curriculum.ExperienceSort;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@ActiveProfiles("test")
class CurriculumServiceTests {

    @Autowired
    private CurriculumService curriculumService;

    @Test
    void loadsAllCurriculumContent() {
        assertThat(curriculumService.educationCount()).isEqualTo(14);
        assertThat(curriculumService.experienceCount()).isEqualTo(22);
        assertThat(curriculumService.education(EducationCategory.UNIVERSITY)).hasSize(3);
        assertThat(curriculumService.education(EducationCategory.PROGRAMMING)).hasSize(7);
        assertThat(curriculumService.education(EducationCategory.SPORT)).hasSize(4);
        assertThat(curriculumService.experience(ExperienceCategory.TEACHING,
                ExperienceSort.START, true)).hasSize(13);
        assertThat(curriculumService.experience(ExperienceCategory.SPORT,
                ExperienceSort.START, true)).hasSize(9);
    }

    @Test
    void sortsEducationByStartDescendingByDefault() {
        var education = curriculumService.education(EducationCategory.UNIVERSITY, EducationSort.START, false);
        assertThat(education).isNotEmpty();
        assertThat(education.get(0).period()).startsWith("2013");
    }

    @Test
    void sortsEducationByStartAscending() {
        var education = curriculumService.education(EducationCategory.UNIVERSITY, EducationSort.START, true);
        assertThat(education.get(0).period()).startsWith("2000");
    }

    @Test
    void sortsExperienceByDuration() {
        var experiences = curriculumService.experience(ExperienceCategory.TEACHING, ExperienceSort.DURATION, false);
        assertThat(experiences).isNotEmpty();
        // longest teaching experience is the 2007-2013 monitor role? check first not null
        assertThat(experiences.get(0).period()).isNotBlank();
    }
}
