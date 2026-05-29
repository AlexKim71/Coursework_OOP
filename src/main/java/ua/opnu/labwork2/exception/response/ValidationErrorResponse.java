package ua.opnu.labwork2.exception.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * ValidationErrorResponse - Error response for validation failures
 * Відповідь про помилки валідації полів
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Відповідь про помилки валідації вхідних даних")
public class ValidationErrorResponse {

    @JsonProperty("timestamp")
    @Schema(description = "Часова мітка отримання помилки", example = "2024-05-29T10:15:30")
    private String timestamp;

    @JsonProperty("status")
    @Schema(description = "HTTP код помилки (400)", example = "400")
    private Integer status;

    @JsonProperty("error")
    @Schema(description = "Тип помилки", example = "Validation Error")
    private String error;

    @JsonProperty("message")
    @Schema(description = "Загальне повідомлення про помилку")
    private String message;

    @JsonProperty("path")
    @Schema(description = "Шлях запиту, що призвів до помилки", example = "/hotels")
    private String path;

    @JsonProperty("fieldErrors")
    @Schema(description = "Список помилок валідації по полям")
    private List<FieldError> fieldErrors;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    @Schema(description = "Помилка валідації конкретного поля")
    public static class FieldError {

        @JsonProperty("field")
        @Schema(description = "Назва поля, яке містить помилку", example = "name")
        private String field;

        @JsonProperty("message")
        @Schema(description = "Повідомлення про помилку", example = "Hotel name is required")
        private String message;

        @JsonProperty("rejectedValue")
        @Schema(description = "Значення, що було відхилено", example = "null")
        private Object rejectedValue;
    }
}

