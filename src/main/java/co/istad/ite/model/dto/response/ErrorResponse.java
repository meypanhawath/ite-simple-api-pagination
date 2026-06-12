package co.istad.ite.model.dto.response;

import lombok.Builder;

import java.time.LocalDateTime;

@Builder
public record ErrorResponse<T>(
        LocalDateTime timestamp,
        String message,
        Integer statusCode,
        T errors
) {
}