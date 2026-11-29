package com.antonionrodrigues.curriculo.web;

import com.antonionrodrigues.curriculo.curriculum.CurriculumService;
import com.antonionrodrigues.curriculo.curriculum.EducationCategory;
import com.antonionrodrigues.curriculo.curriculum.EducationSort;
import com.antonionrodrigues.curriculo.curriculum.ExperienceCategory;
import com.antonionrodrigues.curriculo.curriculum.ExperienceSort;
import com.antonionrodrigues.curriculo.project.CommentForm;
import com.antonionrodrigues.curriculo.project.ProjectService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Controller
public class PageController {

    private final CurriculumService curriculumService;
    private final ProjectService projectService;

    public PageController(CurriculumService curriculumService, ProjectService projectService) {
        this.curriculumService = curriculumService;
        this.projectService = projectService;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("projects", projectService.projects());
        model.addAttribute("educationCount", curriculumService.educationCount());
        model.addAttribute("experienceCount", curriculumService.experienceCount());
        return "index";
    }

    @GetMapping("/cv")
    public String curriculum(
            @RequestParam(defaultValue = "start") String eduSort,
            @RequestParam(defaultValue = "desc") String eduOrder,
            @RequestParam(defaultValue = "start") String expSort,
            @RequestParam(defaultValue = "desc") String expOrder,
            Model model) {

        EducationSort educationSort = EducationSort.from(eduSort);
        ExperienceSort experienceSort = ExperienceSort.from(expSort);
        boolean educationAscending = "asc".equalsIgnoreCase(eduOrder);
        boolean experienceAscending = "asc".equalsIgnoreCase(expOrder);

        model.addAttribute("eduSort", educationSort);
        model.addAttribute("expSort", experienceSort);
        model.addAttribute("eduOrder", educationAscending ? "asc" : "desc");
        model.addAttribute("expOrder", experienceAscending ? "asc" : "desc");
        model.addAttribute("educationSorts", EducationSort.values());
        model.addAttribute("experienceSorts", ExperienceSort.values());

        List<EducationGroup> educationGroups = java.util.Arrays.stream(EducationCategory.values())
                .map(category -> new EducationGroup(
                        attributeKey(category), category.getLabel(),
                        curriculumService.education(category, educationSort, educationAscending)))
                .toList();
        model.addAttribute("educationGroups", educationGroups);

        List<ExperienceGroup> experienceGroups = java.util.Arrays.stream(ExperienceCategory.values())
                .map(category -> new ExperienceGroup(
                        attributeKey(category), category.getLabel(),
                        curriculumService.experience(category, experienceSort, experienceAscending)))
                .toList();
        model.addAttribute("experienceGroups", experienceGroups);

        return "cv";
    }

    @GetMapping("/about")
    public String about() {
        return "about";
    }

    @GetMapping("/projects")
    public String projects(Model model) {
        var projects = projectService.projects();
        Map<String, Long> commentCounts = new LinkedHashMap<>();
        projects.forEach(project -> commentCounts.put(project.getSlug(), projectService.commentCount(project.getSlug())));
        model.addAttribute("projects", projects);
        model.addAttribute("commentCounts", commentCounts);
        return "projects";
    }

    @GetMapping("/projects/{slug}")
    public String project(@PathVariable String slug, Model model) {
        loadProject(slug, model);
        if (!model.containsAttribute("commentForm")) {
            model.addAttribute("commentForm", new CommentForm());
        }
        return "project";
    }

    @PostMapping("/projects/{slug}/comments")
    public String addComment(@PathVariable String slug,
                             @Valid @ModelAttribute("commentForm") CommentForm form,
                             BindingResult bindingResult,
                             Model model,
                             RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            loadProject(slug, model);
            return "project";
        }
        projectService.addComment(slug, form.getAuthor(), form.getContent());
        redirectAttributes.addFlashAttribute("commentAdded", true);
        return "redirect:/projects/" + slug + "#comments";
    }

    private void loadProject(String slug, Model model) {
        var project = projectService.project(slug);
        model.addAttribute("project", project);
        model.addAttribute("comments", projectService.comments(slug));
        model.addAttribute("commentCount", projectService.commentCount(slug));
    }

    private static String attributeKey(EducationCategory category) {
        return category.name().toLowerCase();
    }

    private static String attributeKey(ExperienceCategory category) {
        return category.name().toLowerCase();
    }
}
