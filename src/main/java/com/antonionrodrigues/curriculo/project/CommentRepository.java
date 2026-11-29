package com.antonionrodrigues.curriculo.project;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CommentRepository extends JpaRepository<Comment, Long> {

    List<Comment> findByProjectSlugOrderByCreatedAtDesc(String slug);

    long countByProjectSlug(String slug);
}
