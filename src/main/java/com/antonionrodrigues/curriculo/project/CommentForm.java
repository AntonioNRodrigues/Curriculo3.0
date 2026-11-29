package com.antonionrodrigues.curriculo.project;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class CommentForm {

    @NotBlank(message = "Indique o seu nome.")
    @Size(max = 80, message = "O nome não pode ter mais de 80 caracteres.")
    private String author;

    @NotBlank(message = "Escreva um comentário.")
    @Size(max = 2000, message = "O comentário não pode ter mais de 2000 caracteres.")
    private String content;

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }
}
