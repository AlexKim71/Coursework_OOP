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
import ua.opnu.labwork2.dto.AmenityDTO;
import ua.opnu.labwork2.service.AmenityService;

import java.util.List;

/**
 * AmenityController - REST API controller for Amenity operations
 * Контролер зручностей - REST API контролер для операцій з зручностями
 */
@RestController
@RequestMapping("/amenities")
@RequiredArgsConstructor
@Tag(name = "Управління зручностями", description = "API для операцій зі зручностями готелів")
public class AmenityController {

    private final AmenityService amenityService;

    /**
     * Create a new amenity
     * Створити нову зручність
     * POST /amenities
     */
    @PostMapping
    @Operation(summary = "Створити нову зручність", description = "Додає нову зручність до системи готелів")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Зручність успішно створена",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = AmenityDTO.class))),
            @ApiResponse(responseCode = "400", description = "Невалідні дані"),
            @ApiResponse(responseCode = "409", description = "Конфлікт - зручність вже існує")
    })
    public ResponseEntity<AmenityDTO> createAmenity(@Valid @RequestBody AmenityDTO amenityDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(amenityService.createAmenity(amenityDTO));
    }

    /**
     * Get all amenities
     * Отримати всі зручності
     * GET /amenities
     */
    @GetMapping
    @Operation(summary = "Отримати всі зручності", description = "Повертає список всіх доступних зручностей")
    @ApiResponse(responseCode = "200", description = "Список зручностей отриманий")
    public ResponseEntity<List<AmenityDTO>> getAllAmenities() {
        return ResponseEntity.ok(amenityService.getAllAmenities());
    }

    /**
     * Get amenity by ID
     * Отримати зручність за ID
     * GET /amenities/{id}
     */
    @GetMapping("/{id}")
    @Operation(summary = "Отримати зручність за ID", description = "Повертає деталі конкретної зручності")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Зручність успішно отримана"),
            @ApiResponse(responseCode = "404", description = "Зручність не знайдена")
    })
    public ResponseEntity<AmenityDTO> getAmenityById(@Parameter(description = "ID зручності") @PathVariable Long id) {
        return ResponseEntity.ok(amenityService.getAmenityById(id));
    }

    /**
     * Delete amenity
     * Видалити зручність
     * DELETE /amenities/{id}
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "Видалити зручність", description = "Видаляє зручність з системи")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Зручність успішно видалена"),
            @ApiResponse(responseCode = "404", description = "Зручність не знайдена")
    })
    public ResponseEntity<Void> deleteAmenity(@Parameter(description = "ID зручності") @PathVariable Long id) {
        amenityService.deleteAmenity(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * Add amenity to room
     * Додати зручність до номера
     * POST /rooms/{roomId}/amenities/{amenityId}
     */
    @PostMapping("/rooms/{roomId}/amenities/{amenityId}")
    @Operation(summary = "Додати зручність до номера", description = "Пов'язує зручність з конкретним номером")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Зручність успішно додана до номера"),
            @ApiResponse(responseCode = "404", description = "Номер або зручність не знайдені"),
            @ApiResponse(responseCode = "409", description = "Зручність вже призначена до номера")
    })
    public ResponseEntity<Void> addAmenityToRoom(
            @Parameter(description = "ID номера") @PathVariable Long roomId,
            @Parameter(description = "ID зручності") @PathVariable Long amenityId) {
        amenityService.addAmenityToRoom(roomId, amenityId);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    /**
     * Remove amenity from room
     * Видалити зручність з номера
     * DELETE /rooms/{roomId}/amenities/{amenityId}
     */
    @DeleteMapping("/rooms/{roomId}/amenities/{amenityId}")
    @Operation(summary = "Видалити зручність з номера", description = "Розриває зв'язок між зручністю та номером")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Зручність успішно видалена з номера"),
            @ApiResponse(responseCode = "404", description = "Номер або зручність не знайдені")
    })
    public ResponseEntity<Void> removeAmenityFromRoom(
            @Parameter(description = "ID номера") @PathVariable Long roomId,
            @Parameter(description = "ID зручності") @PathVariable Long amenityId) {
        amenityService.removeAmenityFromRoom(roomId, amenityId);
        return ResponseEntity.noContent().build();
    }
}

