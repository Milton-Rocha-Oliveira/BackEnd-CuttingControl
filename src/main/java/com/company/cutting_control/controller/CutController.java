package com.company.cutting_control.controller;

import com.company.cutting_control.domain.Cut;
import com.company.cutting_control.dto.ApiResponseDTO;
import com.company.cutting_control.dto.CutRequestDTO;
import com.company.cutting_control.dto.CutResponseDTO;
import com.company.cutting_control.service.CutService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cuts")
public class CutController {

    private final CutService cutService;

    public CutController(CutService cutService) {
        this.cutService = cutService;
    }

    /**
     * Criar novo corte
     */
    @PostMapping
    public ResponseEntity<ApiResponseDTO<CutResponseDTO>> create(
            @RequestBody CutRequestDTO dto
    ) {
        Cut cut = cutService.create(dto);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponseDTO.success(toResponse(cut)));
    }

    /**
     * Listar cortes ativos de um cliente
     */
    @GetMapping("/customer/{customerId}")
    public ResponseEntity<ApiResponseDTO<List<CutResponseDTO>>> listActiveByCustomer(
            @PathVariable Long customerId
    ) {
        List<CutResponseDTO> response = cutService
                .listActiveByCustomer(customerId)
                .stream()
                .map(this::toResponse)
                .toList();

        return ResponseEntity.ok(ApiResponseDTO.success(response));
    }
    @PatchMapping("/{cutId}/close")
    public ResponseEntity<ApiResponseDTO<Void>> closeCut(
            @PathVariable Long cutId
    ) {
        cutService.closeCut(cutId);
        return ResponseEntity.ok(ApiResponseDTO.success(null));
    }


    // =========================
    // Mapper Entity → DTO
    // =========================
    private CutResponseDTO toResponse(Cut cut) {
        return new CutResponseDTO(
                cut.getId(),
                cut.getCutNumber(),
                cut.getCustomer().getId(),
                cut.getCustomer().getName(),
                cut.getPackagesQuantity(),
                cut.getPiecesPerPackage(),
                cut.getTotalPieces(),
                cut.getPricePerPiece(),
                cut.getTotalAmount(),
                cut.isActive()
        );
    }
}
