package uk.gov.hmcts.reform.dataViewstoreRestApi.controller;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import uk.gov.hmcts.reform.dataViewstoreRestApi.controllers.HearingController;
import uk.gov.hmcts.reform.dataViewstoreRestApi.dto.HearingDetailedResponse;
import uk.gov.hmcts.reform.dataViewstoreRestApi.exception.HearingNotFoundException;
import uk.gov.hmcts.reform.dataViewstoreRestApi.service.HearingService;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.UUID;

import static org.mockito.Mockito.when;
import static org.springframework.http.MediaType.APPLICATION_JSON;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(HearingController.class)
public class HearingControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private HearingService hearingService;

    @Nested
    class GetById {

        @Test
        void shouldReturn200WhenHearingExists() throws Exception {
            // GIVEN a valid mock HearingDetailedResponse DTO
            UUID id = UUID.randomUUID();
            HearingDetailedResponse response = new HearingDetailedResponse(
                id,
                UUID.randomUUID(),
                UUID.randomUUID(),
                UUID.randomUUID(),
                OffsetDateTime.now(),
                UUID.randomUUID(),
                30,
                "CRIMINAL",
                OffsetDateTime.now(),
                null,
                null,
                OffsetDateTime.now(),
                "EN",
                false,
                OffsetDateTime.now(),
                LocalDate.now(),
                LocalDate.now(),
                1,
                false,
                false,
                false
            );

            // AND a Service configured to return it
            when(hearingService.getHearingById(id))
                .thenReturn(response);

            //WHEN the endpoint is called
            mockMvc.perform(get("/hearings/{id}", id))
                // THEN 200 OK is returned
                .andExpect(status().isOk())
                // AND the response is JSON
                .andExpect(content().contentTypeCompatibleWith(APPLICATION_JSON))
                // AND the id matches
                .andExpect(jsonPath("$.id").value(id.toString()));

        }

        @Test
        void shouldReturn404WhenHearingDoesNotExist() throws Exception {
            // GIVEN a non-existend Hearing id
            UUID id = UUID.randomUUID();
            // AND a Service configured to return it
            when(hearingService.getHearingById(id))
                .thenThrow(new HearingNotFoundException(id));

            // WHEN a GET request is sent to the endpoint
            // THEN 404 Not Found should be returned
            mockMvc.perform(get("/hearings/{id}", id))
                .andExpect(status().isNotFound());
        }
    }

}
