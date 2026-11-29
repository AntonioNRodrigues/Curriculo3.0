package com.antonionrodrigues.curriculo.web;

import com.antonionrodrigues.curriculo.curriculum.CurriculumService;
import com.antonionrodrigues.curriculo.curriculum.EducationCategory;
import com.antonionrodrigues.curriculo.curriculum.EducationView;
import com.antonionrodrigues.curriculo.curriculum.ExperienceCategory;
import com.antonionrodrigues.curriculo.curriculum.ExperienceSort;
import com.antonionrodrigues.curriculo.curriculum.ExperienceView;
import com.antonionrodrigues.curriculo.project.CommentView;
import com.antonionrodrigues.curriculo.project.ProjectService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;

/**
 * Small read-only JSON API over the same content rendered by the pages.
 */
@RestController
@RequestMapping("/api")
public class ApiController {

    private final CurriculumService curriculumService;
    private final ProjectService projectService;

    public ApiController(CurriculumService curriculumService, ProjectService projectService) {
        this.curriculumService = curriculumService;
        this.projectService = projectService;
    }

    @GetMapping("/cv")
    public CurriculumResponse curriculum() {
        List<EducationView> education = Arrays.stream(EducationCategory.values())
                .flatMap(category -> curriculumService.education(category).stream())
                .toList();
        List<ExperienceView> experience = Arrays.stream(ExperienceCategory.values())
                .flatMap(category -> curriculumService.experience(category, ExperienceSort.START, false).stream())
                .toList();
        return new CurriculumResponse(education, experience);
    }

    @GetMapping("/projects")
    public List<ProjectSummary> projects() {
        return projectService.projects().stream()
                .map(project -> new ProjectSummary(project.getSlug(), project.getTitle(),
                        project.getSummary(), project.getTags(),
                        projectService.commentCount(project.getSlug())))
                .toList();
    }

    @GetMapping("/projects/{slug}/comments")
    public List<CommentView> comments(@PathVariable String slug) {
        projectService.project(slug);
        return projectService.comments(slug);
    }

    public record CurriculumResponse(List<EducationView> education, List<ExperienceView> experience) {
    }

    public record ProjectSummary(String slug, String title, String summary, String tags, long comments) {
    }
}
