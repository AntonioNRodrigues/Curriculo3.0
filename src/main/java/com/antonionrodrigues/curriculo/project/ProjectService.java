package com.antonionrodrigues.curriculo.project;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.Instant;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class ProjectService {

    private final ProjectRepository projectRepository;
    private final CommentRepository commentRepository;

    public ProjectService(ProjectRepository projectRepository, CommentRepository commentRepository) {
        this.projectRepository = projectRepository;
        this.commentRepository = commentRepository;
    }

    public List<Project> projects() {
        return projectRepository.findAllByOrderBySortOrderAsc();
    }

    public Project project(String slug) {
        return projectRepository.findBySlug(slug)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Project not found: " + slug));
    }

    public List<CommentView> comments(String slug) {
        return commentRepository.findByProjectSlugOrderByCreatedAtDesc(slug).stream()
                .map(CommentView::of)
                .toList();
    }

    public long commentCount(String slug) {
        return commentRepository.countByProjectSlug(slug);
    }

    @Transactional
    public Comment addComment(String slug, String author, String content) {
        Project project = project(slug);
        Comment comment = new Comment(project, author.strip(), content.strip(), Instant.now());
        return commentRepository.save(comment);
    }
}
