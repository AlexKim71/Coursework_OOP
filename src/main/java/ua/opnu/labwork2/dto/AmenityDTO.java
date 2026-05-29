package ua.opnu.labwork2.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * AmenityDTO - Data Transfer Object for Amenity
 * Модель для передачі даних про зручності готелю
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Дані про зручності (услуги) готелю")
public class AmenityDTO {

    @JsonProperty("id")
    @Schema(description = "Унікальний ідентифікатор зручності", example = "1")
    private Long id;

    @JsonProperty("name")
    @NotBlank(message = "Amenity name is required")
    @Size(min = 2, max = 100, message = "Amenity name must be between 2 and 100 characters")
    @Schema(
        description = "Назва зручності",
        example = "Wi-Fi",
        requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String name;

    @JsonProperty("description")
    @NotBlank(message = "Amenity description is required")
    @Size(min = 5, max = 500, message = "Description must be between 5 and 500 characters")
    @Schema(
        description = "Опис зручності",
        example = "Безплатний високошвидкісний інтернет у всіх кімнатах",
        requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String description;

    @JsonProperty("hotelId")
    @NotNull(message = "Hotel ID is required")
    @Positive(message = "Hotel ID must be positive")
    @Schema(
        description = "ID готелю, якому належить дана зручність",
        example = "1",
        requiredMode = Schema.RequiredMode.REQUIRED
    )
    private Long hotelId;
}

