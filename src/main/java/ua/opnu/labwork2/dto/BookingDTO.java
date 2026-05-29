package ua.opnu.labwork2.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

/**
 * BookingDTO - Data Transfer Object for Booking
 * Модель для передачі даних бронювання номера
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Дані бронювання номера готелю")
public class BookingDTO {

    @JsonProperty("id")
    @Schema(description = "Унікальний ідентифікатор бронювання", example = "1")
    private Long id;

    @JsonProperty("checkInDate")
    @NotNull(message = "Check-in date is required")
    @FutureOrPresent(message = "Check-in date must be today or in the future")
    @Schema(
        description = "Дата заселення (сьогодні або в майбутньому)",
        example = "2024-06-10",
        requiredMode = Schema.RequiredMode.REQUIRED
    )
    private LocalDate checkInDate;

    @JsonProperty("checkOutDate")
    @NotNull(message = "Check-out date is required")
    @Future(message = "Check-out date must be in the future")
    @Schema(
        description = "Дата виселення (в майбутньому)",
        example = "2024-06-15",
        requiredMode = Schema.RequiredMode.REQUIRED
    )
    private LocalDate checkOutDate;

    @JsonProperty("status")
    @NotBlank(message = "Booking status is required")
    @Pattern(regexp = "^(CONFIRMED|PENDING|CANCELLED)$", message = "Status must be CONFIRMED, PENDING, or CANCELLED")
    @Schema(
        description = "Статус бронювання (CONFIRMED, PENDING, CANCELLED)",
        example = "CONFIRMED",
        requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String status;

    @JsonProperty("roomId")
    @NotNull(message = "Room ID is required")
    @Positive(message = "Room ID must be positive")
    @Schema(
        description = "ID номера, який бронюється",
        example = "1",
        requiredMode = Schema.RequiredMode.REQUIRED
    )
    private Long roomId;

    @JsonProperty("guestId")
    @NotNull(message = "Guest ID is required")
    @Positive(message = "Guest ID must be positive")
    @Schema(
        description = "ID гостя, який бронює номер",
        example = "1",
        requiredMode = Schema.RequiredMode.REQUIRED
    )
    private Long guestId;
}

