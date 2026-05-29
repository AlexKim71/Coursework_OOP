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
import ua.opnu.labwork2.dto.HotelDTO;
import ua.opnu.labwork2.service.HotelService;

import java.util.List;

/**
 * HotelController - REST API controller for Hotel operations
 * Контролер готелів - REST API контролер для операцій з готелями
 */
@RestController
@RequestMapping("/hotels")
@RequiredArgsConstructor
@Tag(name = "Управління готелями", description = "API для операцій з готелями та їхніми даними")
public class HotelController {

    private final HotelService hotelService;

    /**
     * Create a new hotel
     * Створити новий готель
     * POST /hotels
     */
    @PostMapping
    @Operation(summary = "Створити новий готель", description = "Створює новий готель у системі з вказаними даними")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Готель успішно створений",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = HotelDTO.class))),
            @ApiResponse(responseCode = "400", description = "Невалідні дані (bad request)"),
            @ApiResponse(responseCode = "409", description = "Конфлікт при створенні готелю")
    })
    public ResponseEntity<HotelDTO> createHotel(@Valid @RequestBody HotelDTO hotelDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(hotelService.createHotel(hotelDTO));
    }

    /**
     * Get all hotels
     * Отримати всі готелі
     * GET /hotels
     */
    @GetMapping
    @Operation(summary = "Отримати всі готелі", description = "Повертає список всіх готелів у системі")
    @ApiResponse(responseCode = "200", description = "Список готелів успішно отриманий",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = HotelDTO.class)))
    public ResponseEntity<List<HotelDTO>> getAllHotels() {
        return ResponseEntity.ok(hotelService.getAllHotels());
    }

    /**
     * Get hotel by ID
     * Отримати готель за ID
     * GET /hotels/{id}
     */
    @GetMapping("/{id}")
    @Operation(summary = "Отримати готель за ID", description = "Повертає готель за вказаним ідентифікатором")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Готель успішно отриманий",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = HotelDTO.class))),
            @ApiResponse(responseCode = "404", description = "Готель не знайдений")
    })
    public ResponseEntity<HotelDTO> getHotelById(
            @Parameter(description = "ID готелю") @PathVariable Long id) {
        return ResponseEntity.ok(hotelService.getHotelById(id));
    }

    /**
     * Update hotel information
     * Оновити дані готелю
     * PUT /hotels/{id}
     */
    @PutMapping("/{id}")
    @Operation(summary = "Оновити дані готелю", description = "Оновлює інформацію про готель за вказаним ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Готель успішно оновлений",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = HotelDTO.class))),
            @ApiResponse(responseCode = "404", description = "Готель не знайдений"),
            @ApiResponse(responseCode = "400", description = "Невалідні дані оновлення")
    })
    public ResponseEntity<HotelDTO> updateHotel(
            @Parameter(description = "ID готелю") @PathVariable Long id,
            @Valid @RequestBody HotelDTO hotelDTO) {
        return ResponseEntity.ok(hotelService.updateHotel(id, hotelDTO));
    }

    /**
     * Delete hotel
     * Видалити готель
     * DELETE /hotels/{id}
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "Видалити готель", description = "Видаляє готель за вказаним ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Готель успішно видалений"),
            @ApiResponse(responseCode = "404", description = "Готель не знайдений")
    })
    public ResponseEntity<Void> deleteHotel(@Parameter(description = "ID готелю") @PathVariable Long id) {
        hotelService.deleteHotel(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * Get rooms by hotel ID
     * Отримати номери готелю
     * GET /hotels/{id}/rooms
     */
    @GetMapping("/{id}/rooms")
    @Operation(summary = "Отримати номери готелю", description = "Повертає список номерів конкретного готелю")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Список номерів отриманий"),
            @ApiResponse(responseCode = "404", description = "Готель не знайдений")
    })
    public ResponseEntity<String> getHotelRooms(@Parameter(description = "ID готелю") @PathVariable Long id) {
        return ResponseEntity.ok("Rooms for hotel " + id);
    }
}



