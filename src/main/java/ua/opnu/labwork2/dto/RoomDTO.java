package ua.opnu.labwork2.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * RoomDTO - Data Transfer Object for Room
 * Модель для передачі даних номера готелю
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Дані номера готелю для створення, оновлення та отримання")
public class RoomDTO {

    @JsonProperty("id")
    @Schema(description = "Унікальний ідентифікатор номера", example = "1")
    private Long id;

    @JsonProperty("number")
    @NotBlank(message = "Room number is required")
    @Pattern(regexp = "^[0-9]{1,4}$", message = "Room number must be 1-4 digits")
    @Schema(
        description = "Номер кімнати (від 1 до 4 цифр)",
        example = "101",
        requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String number;

    @JsonProperty("type")
    @NotBlank(message = "Room type is required")
    @Pattern(regexp = "^(SINGLE|DOUBLE|TRIPLE|SUITE)$", message = "Room type must be SINGLE, DOUBLE, TRIPLE, or SUITE")
    @Schema(
        description = "Тип номера (SINGLE, DOUBLE, TRIPLE, SUITE)",
        example = "DOUBLE",
        requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String type;

    @JsonProperty("pricePerNight")
    @NotNull(message = "Price per night is required")
    @DecimalMin(value = "0.1", message = "Price must be greater than 0")
    @DecimalMax(value = "999999.99", message = "Price must not exceed 999999.99")
    @Schema(
        description = "Вартість номера за одну ніч",
        example = "150.00",
        requiredMode = Schema.RequiredMode.REQUIRED
    )
    private Double pricePerNight;

    @JsonProperty("capacity")
    @NotNull(message = "Capacity is required")
    @Min(value = 1, message = "Capacity must be at least 1")
    @Max(value = 10, message = "Capacity must not exceed 10")
    @Schema(
        description = "Місткість номера (осіб)",
        example = "2",
        requiredMode = Schema.RequiredMode.REQUIRED
    )
    private Integer capacity;

    @JsonProperty("hotelId")
    @NotNull(message = "Hotel ID is required")
    @Positive(message = "Hotel ID must be positive")
    @Schema(
        description = "ID готелю, якому належить номер",
        example = "1",
        requiredMode = Schema.RequiredMode.REQUIRED
    )
    private Long hotelId;
}

