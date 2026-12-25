package com.example.feedback.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.example.feedback.model.Feedback;
import com.example.feedback.service.FeedbackService;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(FeedbackController.class)
class FeedbackControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private FeedbackService service;

    private Feedback savedFeedback() {
        Feedback feedback = new Feedback();
        feedback.setId("1");
        feedback.setName("Amaya");
        feedback.setMessage("Great care");
        return feedback;
    }

    @Test
    void getReturnsTheListOfFeedback() throws Exception {
        when(service.getAll()).thenReturn(List.of(savedFeedback()));

        mockMvc.perform(get("/api/feedback"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Amaya"))
                .andExpect(jsonPath("$[0].message").value("Great care"));
    }

    @Test
    void postWithValidBodyReturns201() throws Exception {
        when(service.add(any(Feedback.class))).thenReturn(savedFeedback());
        String body = """
                {"name": "Amaya", "message": "Great care"}
                """;

        mockMvc.perform(post("/api/feedback")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value("1"));
    }

    @Test
    void postWithBlankNameReturns400() throws Exception {
        String body = """
                {"name": "", "message": "Great care"}
                """;

        mockMvc.perform(post("/api/feedback")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isBadRequest());

        verify(service, never()).add(any(Feedback.class));
    }
}
