package com.revo.platform.web;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

class ProblemDetailAdviceTest {

    private final MockMvc mockMvc =
            MockMvcBuilders.standaloneSetup(new FailingController())
                    .setControllerAdvice(new ProblemDetailAdvice())
                    .build();

    @Test
    void unexpectedErrorDoesNotLeakItsMessage() throws Exception {
        mockMvc.perform(get("/fail"))
                .andExpect(status().isInternalServerError())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_PROBLEM_JSON))
                .andExpect(jsonPath("$.code").value("INTERNAL"))
                .andExpect(jsonPath("$.detail").value("An unexpected error occurred."));
    }

    @RestController
    static class FailingController {
        @GetMapping("/fail")
        void fail() {
            throw new IllegalStateException("internal secret");
        }
    }
}
