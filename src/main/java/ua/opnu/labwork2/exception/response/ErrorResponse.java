package ua.opnu.labwork2.exception.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

/**
 * ErrorResponse - Standard error response format
 * Стандартний формат відповіді про помилку
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Стандартна відповідь про помилку сервера або клієнта")
public class ErrorResponse {

    @JsonProperty("timestamp")
    @Schema(description = "Часова мітка помилки", example = "2024-05-29T10:15:30.123456")
    private LocalDateTime timestamp;

    @JsonProperty("status")
    @Schema(description = "HTTP код помилки", example = "404")
    private Integer status;

    @JsonProperty("error")
    @Schema(description = "Тип помилки", example = "Not Found")
    private String error;

    @JsonProperty("message")
    @Schema(description = "Детальне описання помилки", example = "Hotel with ID 999 not found")
    private String message;

    @JsonProperty("path")
    @Schema(description = "Шлях запиту, який призвів до помилки", example = "/hotels/999")
    private String path;

    @JsonProperty("details")
    @Schema(description = "Додаткові деталі помилки (опціонально)")
    private List<String> details;

    public static ErrorResponse of(Integer status, String error, String message, String path) {
        return ErrorResponse.builder()
            .timestamp(LocalDateTime.now())
            .status(status)
            .error(error)
            .message(message)
            .path(path)
            .build();
    }

    public static ErrorResponse of(Integer status, String error, String message, String path, List<String> details) {
        return ErrorResponse.builder()
            .timestamp(LocalDateTime.now())
            .status(status)
            .error(error)
            .message(message)
            .path(path)
            .details(details)
            .build();
    }
}

