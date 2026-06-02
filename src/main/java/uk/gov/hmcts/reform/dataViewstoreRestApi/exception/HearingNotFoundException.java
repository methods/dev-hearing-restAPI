package uk.gov.hmcts.reform.dataViewstoreRestApi.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

import java.util.UUID;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class HearingNotFoundException extends RuntimeException {
    public HearingNotFoundException(UUID id) {
        super("Hearing not found: " + id);
    }
}
