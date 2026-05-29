package ua.opnu.labwork2.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * HotelDTO - Data Transfer Object for Hotel
 * Модель для передачі даних готелю між клієнтом і сервером
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Дані готелю для створення, оновлення та отримання")
public class HotelDTO {

    @JsonProperty("id")
    @Schema(description = "Унікальний ідентифікатор готелю", example = "1")
    private Long id;

    @JsonProperty("name")
    @NotBlank(message = "Hotel name is required")
    @Size(min = 2, max = 100, message = "Hotel name must be between 2 and 100 characters")
    @Schema(
        description = "Назва готелю",
        example = "Hotel Paradise",
        requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String name;

    @JsonProperty("city")
    @NotBlank(message = "City is required")
    @Size(min = 2, max = 50, message = "City name must be between 2 and 50 characters")
    @Schema(
        description = "Місто, у якому знаходиться готель",
        example = "Київ",
        requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String city;

    @JsonProperty("address")
    @NotBlank(message = "Address is required")
    @Size(min = 5, max = 150, message = "Address must be between 5 and 150 characters")
    @Schema(
        description = "Адреса готелю",
        example = "вул. Крещатик, 1",
        requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String address;

    @JsonProperty("rating")
    @Min(value = 1, message = "Rating must be at least 1")
    @Max(value = 5, message = "Rating must not exceed 5")
    @Schema(
        description = "Рейтинг готелю від 1 до 5",
        example = "5",
        requiredMode = Schema.RequiredMode.REQUIRED
    )
    private Integer rating;
}

