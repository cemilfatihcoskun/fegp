package com.fatih.fegp.citizen.web;

import com.fatih.fegp.citizen.application.CitizenService;
import com.fatih.fegp.citizen.domain.Citizen;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/citizens")
public class CitizenController {
    private final CitizenService citizenService;

    public CitizenController(CitizenService citizenService) {
        this.citizenService = citizenService;
    }

    @PostMapping
    public ResponseEntity<CitizenResponseDto> create(@Valid @RequestBody CitizenRequestDto request) {
        Citizen citizen = citizenService.insert(
                request.citizenId(),
                request.firstName(),
                request.lastName(),
                request.birthDate(),
                request.status()
        );
        return ResponseEntity.ok(CitizenResponseDto.from(citizen));
    }

    @GetMapping
    public ResponseEntity<List<Citizen>> readAll(@RequestParam(defaultValue = "0") int page,
                                             @RequestParam(defaultValue = "10") int limit) {
        List<Citizen> citizens = citizenService.all(page, limit);
        return ResponseEntity.ok(citizens);
    }

    @GetMapping("/{citizenId}")
    public ResponseEntity<CitizenResponseDto> readById(@PathVariable String citizenId) {
        Citizen citizen = citizenService.findByCitizenId(citizenId);
        return ResponseEntity.ok(CitizenResponseDto.from(citizen));
    }

    @PutMapping
    public ResponseEntity<CitizenResponseDto> update(@Valid @RequestBody CitizenRequestDto request) {
        Citizen citizen = citizenService.insert(
                request.citizenId(),
                request.firstName(),
                request.lastName(),
                request.birthDate(),
                request.status()
        );
        return ResponseEntity.ok(CitizenResponseDto.from(citizen));
    }

    @DeleteMapping("/{citizenId}")
    public ResponseEntity<CitizenResponseDto> delete(@PathVariable String citizenId) {
        Citizen citizen = citizenService.removeByCitizenId(citizenId);
        return ResponseEntity.ok(CitizenResponseDto.from(citizen));
    }

    @GetMapping("/suspend/{citizenId}")
    public ResponseEntity<CitizenResponseDto> suspendByCitizenId(@PathVariable String citizenId) {
        Citizen citizen = citizenService.suspend(citizenId);
        return ResponseEntity.ok(CitizenResponseDto.from(citizen));
    }

    @GetMapping("/activate/{citizenId}")
    public ResponseEntity<CitizenResponseDto> activateByCitizenId(@PathVariable String citizenId) {
        Citizen citizen = citizenService.activate(citizenId);
        return ResponseEntity.ok(CitizenResponseDto.from(citizen));
    }
}
