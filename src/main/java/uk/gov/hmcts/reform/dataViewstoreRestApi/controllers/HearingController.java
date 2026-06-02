package uk.gov.hmcts.reform.dataViewstoreRestApi.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import uk.gov.hmcts.reform.dataViewstoreRestApi.dto.HearingDetailedResponse;
import uk.gov.hmcts.reform.dataViewstoreRestApi.dto.HearingResponse;
import uk.gov.hmcts.reform.dataViewstoreRestApi.dto.HearingDetailedResponse;
import uk.gov.hmcts.reform.dataViewstoreRestApi.dto.HearingResponse;
import uk.gov.hmcts.reform.dataViewstoreRestApi.dto.HearingDetailedResponse;
import uk.gov.hmcts.reform.dataViewstoreRestApi.service.HearingService;

import java.util.UUID;
import java.util.List;
import java.util.UUID;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/hearings")
@Tag(name = "Hearings", description = "Operations related to hearings")
public class HearingController {

    private final HearingService hearingService;

    public HearingController(HearingService hearingService) {
        this.hearingService = hearingService;
    }

    @GetMapping("/hearings")
    public ResponseEntity<List<HearingResponse>> getHearings() {
        return ResponseEntity.ok(hearingService.getAllHearings());
    }

    @GetMapping("/{id}")
    @Operation(
        summary = "Get a hearing by ID",
        description = "Returns a hearing for the hearing ID",
        responses = {
            @ApiResponse(responseCode = "200", description = "Hearing found"),
            @ApiResponse(responseCode = "404", description = "Hearing not found")
        }
    )
    public ResponseEntity<HearingDetailedResponse> getHearingById(
        @PathVariable UUID id) {

        return ResponseEntity.ok(hearingService.getHearingById(id));
    }
}
