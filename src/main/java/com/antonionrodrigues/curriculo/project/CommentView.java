package com.antonionrodrigues.curriculo.project;

import java.time.format.DateTimeFormatter;

public record CommentView(Long id, String author, String content, String createdAt) {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    public static CommentView of(Comment comment) {
        return new CommentView(
                comment.getId(),
                comment.getAuthor(),
                comment.getContent(),
                FORMATTER.format(comment.getCreatedAt().atZone(java.time.ZoneId.systemDefault())));
    }
}
