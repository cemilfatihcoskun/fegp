package com.fatih.fegp.citizen.web;

import com.fatih.fegp.citizen.application.CitizenService;
import com.fatih.fegp.citizen.domain.Citizen;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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
        return ResponseEntity.status(HttpStatus.CREATED).body(CitizenResponseDto.from(citizen));
    }

    @GetMapping
    public ResponseEntity<Page<CitizenResponseDto>> readAll(@RequestParam(defaultValue = "0") int page,
                                                 @RequestParam(defaultValue = "10") int limit) {
        Page<CitizenResponseDto> citizens = citizenService.all(page, limit).map(CitizenResponseDto::from);
        return ResponseEntity.ok(citizens);
    }

    @GetMapping("/{citizenId}")
    public ResponseEntity<CitizenResponseDto> readById(@PathVariable String citizenId) {
        Citizen citizen = citizenService.findByCitizenId(citizenId);
        return ResponseEntity.ok(CitizenResponseDto.from(citizen));
    }

    @PutMapping
    public ResponseEntity<CitizenResponseDto> update(@Valid @RequestBody CitizenRequestDto request) {
        Citizen citizen = citizenService.update(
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
        Citizen citizen = citizenService.delete(citizenId);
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
