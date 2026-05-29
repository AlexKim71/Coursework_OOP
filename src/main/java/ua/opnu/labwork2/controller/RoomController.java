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
import ua.opnu.labwork2.dto.RoomDTO;
import ua.opnu.labwork2.service.RoomService;

import java.util.List;

/**
 * RoomController - REST API controller for Room operations
 * Контролер номерів - REST API контролер для операцій з номерами
 */
@RestController
@RequestMapping("/rooms")
@RequiredArgsConstructor
@Tag(name = "Управління номерами", description = "API для операцій з номерами готелю")
public class RoomController {

    private final RoomService roomService;

    /**
     * Create a new room
     * Створити новий номер
     * POST /rooms
     */
    @PostMapping
    @Operation(summary = "Створити новий номер", description = "Створює новий номер у певному готелі")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Номер успішно створений",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = RoomDTO.class))),
            @ApiResponse(responseCode = "400", description = "Невалідні дані"),
            @ApiResponse(responseCode = "409", description = "Конфлікт - номер вже існує")
    })
    public ResponseEntity<RoomDTO> createRoom(@Valid @RequestBody RoomDTO roomDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(roomService.createRoom(roomDTO));
    }

    /**
     * Get all rooms
     * Отримати всі номери
     * GET /rooms
     */
    @GetMapping
    @Operation(summary = "Отримати всі номери", description = "Повертає список всіх номерів у системі")
    @ApiResponse(responseCode = "200", description = "Список номерів отриманий")
    public ResponseEntity<List<RoomDTO>> getAllRooms() {
        return ResponseEntity.ok(roomService.getAllRooms());
    }

    /**
     * Get room by ID
     * Отримати номер за ID
     * GET /rooms/{id}
     */
    @GetMapping("/{id}")
    @Operation(summary = "Отримати номер за ID", description = "Повертає номер за вказаним ідентифікатором")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Номер успішно отриманий"),
            @ApiResponse(responseCode = "404", description = "Номер не знайдений")
    })
    public ResponseEntity<RoomDTO> getRoomById(@Parameter(description = "ID номера") @PathVariable Long id) {
        return ResponseEntity.ok(roomService.getRoomById(id));
    }

    /**
     * Update room information
     * Оновити дані номера
     * PUT /rooms/{id}
     */
    @PutMapping("/{id}")
    @Operation(summary = "Оновити дані номера", description = "Оновлює інформацію про номер")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Номер успішно оновлений"),
            @ApiResponse(responseCode = "404", description = "Номер не знайдений"),
            @ApiResponse(responseCode = "400", description = "Невалідні дані")
    })
    public ResponseEntity<RoomDTO> updateRoom(@Parameter(description = "ID номера") @PathVariable Long id, @Valid @RequestBody RoomDTO roomDTO) {
        return ResponseEntity.ok(roomService.updateRoom(id, roomDTO));
    }

    /**
     * Delete room
     * Видалити номер
     * DELETE /rooms/{id}
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "Видалити номер", description = "Видаляє номер за вказаним ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Номер успішно видалений"),
            @ApiResponse(responseCode = "404", description = "Номер не знайдений")
    })
    public ResponseEntity<Void> deleteRoom(@Parameter(description = "ID номера") @PathVariable Long id) {
        roomService.deleteRoom(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * Get rooms by hotel ID
     * Отримати номери готелю
     * GET /rooms/hotel/{hotelId}
     */
    @GetMapping("/hotel/{hotelId}")
    @Operation(summary = "Отримати номери готелю", description = "Повертає список номерів конкретного готелю")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Список номерів отриманий"),
            @ApiResponse(responseCode = "404", description = "Готель не знайдений")
    })
    public ResponseEntity<List<RoomDTO>> getRoomsByHotelId(@Parameter(description = "ID готелю") @PathVariable Long hotelId) {
        return ResponseEntity.ok(roomService.getRoomsByHotelId(hotelId));
    }
}

