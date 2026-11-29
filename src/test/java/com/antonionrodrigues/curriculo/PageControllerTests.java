package com.antonionrodrigues.curriculo;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class PageControllerTests {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void homePageRenders() throws Exception {
        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(view().name("index"))
                .andExpect(content().string(org.hamcrest.Matchers.containsString("António")));
    }

    @Test
    void curriculumPageRendersAndSorts() throws Exception {
        mockMvc.perform(get("/cv"))
                .andExpect(status().isOk())
                .andExpect(view().name("cv"))
                .andExpect(content().string(org.hamcrest.Matchers.containsString("Currículo")));

        mockMvc.perform(get("/cv").param("eduSort", "end").param("eduOrder", "asc")
                        .param("expSort", "duration").param("expOrder", "desc"))
                .andExpect(status().isOk())
                .andExpect(view().name("cv"))
                .andExpect(content().string(org.hamcrest.Matchers.containsString("Formação")));
    }

    @Test
    void aboutPageRenders() throws Exception {
        mockMvc.perform(get("/about"))
                .andExpect(status().isOk())
                .andExpect(view().name("about"));
    }

    @Test
    void projectsPagesRender() throws Exception {
        mockMvc.perform(get("/projects"))
                .andExpect(status().isOk())
                .andExpect(view().name("projects"))
                .andExpect(content().string(org.hamcrest.Matchers.containsString("Portfólio")));

        mockMvc.perform(get("/projects/portfolio"))
                .andExpect(status().isOk())
                .andExpect(view().name("project"))
                .andExpect(content().string(org.hamcrest.Matchers.containsString("Portfolio Pessoal")));

        mockMvc.perform(get("/projects/does-not-exist"))
                .andExpect(status().isNotFound());

        mockMvc.perform(get("/cv").param("eduSort", "end").param("eduOrder", "asc"))
                .andExpect(status().isOk())
                .andExpect(view().name("cv"))
                .andExpect(content().string(org.hamcrest.Matchers.containsString("Universidade")));
    }
}
