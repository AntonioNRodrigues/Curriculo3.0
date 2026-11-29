package com.antonionrodrigues.curriculo;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class ApiControllerTests {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void exposesCurriculumAndProjects() throws Exception {
        mockMvc.perform(get("/api/cv"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.education.length()").value(14))
                .andExpect(jsonPath("$.experience.length()").value(22));

        mockMvc.perform(get("/api/projects"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(6));

        mockMvc.perform(get("/api/projects/portfolio/comments"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(0));

        mockMvc.perform(get("/api/projects/unknown/comments"))
                .andExpect(status().isNotFound());

        mockMvc.perform(get("/api/projects/unknown"))
                .andExpect(status().isNotFound());
    }
}
