package com.antonionrodrigues.curriculo;

import com.antonionrodrigues.curriculo.project.ProjectService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrlPattern;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@Transactional
class CommentControllerTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ProjectService projectService;

    @Test
    void addsAComment() throws Exception {
        mockMvc.perform(post("/projects/portfolio/comments")
                        .with(csrf())
                        .param("author", "Tester")
                        .param("content", "Olá, mundo!"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrlPattern("/projects/portfolio*"));

        assertThat(projectService.commentCount("portfolio")).isEqualTo(1);
    }

    @Test
    void rejectsInvalidComment() throws Exception {
        mockMvc.perform(post("/projects/portfolio/comments")
                        .with(csrf())
                        .param("author", "")
                        .param("content", ""))
                .andExpect(status().isOk());

        assertThat(projectService.commentCount("portfolio")).isZero();
    }
}
