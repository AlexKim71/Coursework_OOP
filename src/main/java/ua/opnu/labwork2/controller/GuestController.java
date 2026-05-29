package ua.opnu.labwork2.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ua.opnu.labwork2.dto.GuestDTO;
import ua.opnu.labwork2.service.GuestService;

import java.util.List;

/**
 * GuestController - REST API controller for Guest operations
 * Контролер гостей - REST API контролер для операцій з гостями
 */
@RestController
@RequestMapping("/guests")
@RequiredArgsConstructor
@Tag(name = "Управління гостями", description = "API для операцій з гостями та їхніми даними")
public class GuestController {

    private final GuestService guestService;

    /**
     * Register a new guest
     * Зареєструвати нового гостя
     * POST /guests
     */
    @PostMapping
    @Operation(summary = "Зареєструвати нового гостя", description = "Реєструє нового гостя у системі")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Гість успішно зареєстрований",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = GuestDTO.class))),
            @ApiResponse(responseCode = "400", description = "Невалідні дані"),
            @ApiResponse(responseCode = "409", description = "Гість вже існує")
    })
    public ResponseEntity<GuestDTO> registerGuest(@Valid @RequestBody GuestDTO guestDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(guestService.registerGuest(guestDTO));
    }

    /**
     * Get all guests
     * Отримати всіх гостей
     * GET /guests
     */
    @GetMapping
    @Operation(summary = "Отримати всіх гостей", description = "Повертає список всіх гостей у системі")
    @ApiResponse(responseCode = "200", description = "Список гостей отриманий")
    public ResponseEntity<List<GuestDTO>> getAllGuests() {
        return ResponseEntity.ok(guestService.getAllGuests());
    }

    /**
     * Get guest by ID
     * Отримати гостя за ID
     * GET /guests/{id}
     */
    @GetMapping("/{id}")
    @Operation(summary = "Отримати гостя за ID", description = "Повертає дані конкретного гостя")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Гість успішно отриманий"),
            @ApiResponse(responseCode = "404", description = "Гість не знайдений")
    })
    public ResponseEntity<GuestDTO> getGuestById(@Parameter(description = "ID гостя") @PathVariable Long id) {
        return ResponseEntity.ok(guestService.getGuestById(id));
    }

    /**
     * Update guest information
     * Оновити дані гостя
     * PUT /guests/{id}
     */
    @PutMapping("/{id}")
    @Operation(summary = "Оновити дані гостя", description = "Оновлює інформацію про гостя")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Гість успішно оновлений"),
            @ApiResponse(responseCode = "404", description = "Гість не знайдений"),
            @ApiResponse(responseCode = "400", description = "Невалідні дані")
    })
    public ResponseEntity<GuestDTO> updateGuest(@Parameter(description = "ID гостя") @PathVariable Long id, @Valid @RequestBody GuestDTO guestDTO) {
        return ResponseEntity.ok(guestService.updateGuest(id, guestDTO));
    }

    /**
     * Delete guest
     * Видалити гостя
     * DELETE /guests/{id}
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "Видалити гостя", description = "Видаляє гостя з системи")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Гість успішно видалений"),
            @ApiResponse(responseCode = "404", description = "Гість не знайдений")
    })
    public ResponseEntity<Void> deleteGuest(@Parameter(description = "ID гостя") @PathVariable Long id) {
        guestService.deleteGuest(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * Get guest bookings
     * Отримати бронювання гостя
     * GET /guests/{id}/bookings
     */
    @GetMapping("/{id}/bookings")
    @Operation(summary = "Отримати бронювання гостя", description = "Повертає список бронювань конкретного гостя")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Список бронювань отриманий"),
            @ApiResponse(responseCode = "404", description = "Гість не знайдений")
    })
    public ResponseEntity<String> getGuestBookings(@Parameter(description = "ID гостя") @PathVariable Long id) {
        return ResponseEntity.ok("Bookings for guest " + id);
    }
}

