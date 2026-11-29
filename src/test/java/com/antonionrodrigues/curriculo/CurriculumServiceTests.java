package com.antonionrodrigues.curriculo;

import com.antonionrodrigues.curriculo.curriculum.CurriculumService;
import com.antonionrodrigues.curriculo.curriculum.EducationCategory;
import com.antonionrodrigues.curriculo.curriculum.ExperienceCategory;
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
                com.antonionrodrigues.curriculo.curriculum.ExperienceSort.START, true)).hasSize(13);
        assertThat(curriculumService.experience(ExperienceCategory.SPORT,
                com.antonionrodrigues.curriculo.curriculum.ExperienceSort.START, true)).hasSize(9);
    }
}
