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
import ua.opnu.labwork2.dto.BookingDTO;
import ua.opnu.labwork2.service.BookingService;

import java.util.List;

/**
 * BookingController - REST API controller for Booking operations
 * Контролер бронювань - REST API контролер для операцій з бронюваннями
 */
@RestController
@RequestMapping("/bookings")
@RequiredArgsConstructor
@Tag(name = "Управління бронюваннями", description = "API для операцій з бронюваннями номерів")
public class BookingController {

    private final BookingService bookingService;

    /**
     * Create a new booking
     * Створити нове бронювання
     * POST /bookings
     */
    @PostMapping
    @Operation(summary = "Створити нове бронювання", description = "Створює нове бронювання номера гостем")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Бронювання успішно створене",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = BookingDTO.class))),
            @ApiResponse(responseCode = "400", description = "Невалідні дані"),
            @ApiResponse(responseCode = "409", description = "Конфлікт - номер недоступний на ці дати")
    })
    public ResponseEntity<BookingDTO> createBooking(@Valid @RequestBody BookingDTO bookingDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(bookingService.createBooking(bookingDTO));
    }

    /**
     * Get all bookings
     * Отримати всі бронювання
     * GET /bookings
     */
    @GetMapping
    @Operation(summary = "Отримати всі бронювання", description = "Повертає список всіх бронювань у системі")
    @ApiResponse(responseCode = "200", description = "Список бронювань отриманий")
    public ResponseEntity<List<BookingDTO>> getAllBookings() {
        return ResponseEntity.ok(bookingService.getAllBookings());
    }

    /**
     * Get booking by ID
     * Отримати бронювання за ID
     * GET /bookings/{id}
     */
    @GetMapping("/{id}")
    @Operation(summary = "Отримати бронювання за ID", description = "Повертає деталі конкретного бронювання")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Бронювання успішно отримане"),
            @ApiResponse(responseCode = "404", description = "Бронювання не знайдене")
    })
    public ResponseEntity<BookingDTO> getBookingById(@Parameter(description = "ID бронювання") @PathVariable Long id) {
        return ResponseEntity.ok(bookingService.getBookingById(id));
    }

    /**
     * Update booking information
     * Оновити дані бронювання
     * PUT /bookings/{id}
     */
    @PutMapping("/{id}")
    @Operation(summary = "Оновити дані бронювання", description = "Оновлює информацію про бронювання")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Бронювання успішно оновлене"),
            @ApiResponse(responseCode = "404", description = "Бронювання не знайдене"),
            @ApiResponse(responseCode = "400", description = "Невалідні дані")
    })
    public ResponseEntity<BookingDTO> updateBooking(@Parameter(description = "ID бронювання") @PathVariable Long id, @Valid @RequestBody BookingDTO bookingDTO) {
        return ResponseEntity.ok(bookingService.updateBooking(id, bookingDTO));
    }

    /**
     * Cancel booking
     * Скасувати бронювання
     * DELETE /bookings/{id}
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "Скасувати бронювання", description = "Скасовує існуюче бронювання")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Бронювання успішно скасоване"),
            @ApiResponse(responseCode = "404", description = "Бронювання не знайдене")
    })
    public ResponseEntity<BookingDTO> cancelBooking(@Parameter(description = "ID бронювання") @PathVariable Long id) {
        return ResponseEntity.ok(bookingService.cancelBooking(id));
    }

    /**
     * Get active bookings
     * Отримати активні бронювання
     * GET /bookings/active
     */
    @GetMapping("/active")
    @Operation(summary = "Отримати активні бронювання", description = "Повертає список активних бронювань")
    @ApiResponse(responseCode = "200", description = "Список активних бронювань отриманий")
    public ResponseEntity<List<BookingDTO>> getActiveBookings() {
        return ResponseEntity.ok(bookingService.getActiveBookings());
    }
}

