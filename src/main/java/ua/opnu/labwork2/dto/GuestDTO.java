package ua.opnu.labwork2.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * GuestDTO - Data Transfer Object for Guest
 * Модель для передачі даних гостя готелю
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Дані гостя готелю для реєстрації та управління")
public class GuestDTO {

    @JsonProperty("id")
    @Schema(description = "Унікальний ідентифікатор гостя", example = "1")
    private Long id;

    @JsonProperty("firstName")
    @NotBlank(message = "First name is required")
    @Size(min = 2, max = 50, message = "First name must be between 2 and 50 characters")
    @Schema(
        description = "Ім'я гостя",
        example = "Іван",
        requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String firstName;

    @JsonProperty("lastName")
    @NotBlank(message = "Last name is required")
    @Size(min = 2, max = 50, message = "Last name must be between 2 and 50 characters")
    @Schema(
        description = "Прізвище гостя",
        example = "Петренко",
        requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String lastName;

    @JsonProperty("email")
    @NotBlank(message = "Email is required")
    @Email(message = "Email should be valid")
    @Schema(
        description = "Email гостя",
        example = "ivan.petrenko@example.com",
        requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String email;

    @JsonProperty("phone")
    @NotBlank(message = "Phone number is required")
    @Pattern(regexp = "^\\+?[0-9]{10,15}$", message = "Phone number must be 10-15 digits, optionally starting with +")
    @Schema(
        description = "Номер телефону гостя",
        example = "+380671234567",
        requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String phone;
}

