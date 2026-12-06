package com.fatih.fegp.residence.web;

import com.fatih.fegp.residence.application.ResidenceService;
import com.fatih.fegp.residence.domain.Residence;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/residences")
public class ResidenceController {
    private final ResidenceService residenceService;

    public ResidenceController(ResidenceService residenceService) {
        this.residenceService = residenceService;
    }

    @PostMapping
    public ResponseEntity<ResidenceResponse> create(@Valid @RequestBody ResidenceRequestDto request) {
        Residence residence = residenceService.insert(
                request.residenceId(), request.city(), request.district(), request.neighborhood(), request.active()
        );
        return ResponseEntity.ok(ResidenceResponse.from(residence));
    }

    @GetMapping
    public ResponseEntity<List<ResidenceResponse>> readAll(@RequestParam(defaultValue = "0") int page,
                                                           @RequestParam(defaultValue = "10") int limit) {
        List<ResidenceResponse> residences = residenceService.all(page, limit).stream()
                .map(ResidenceResponse::from)
                .toList();
        return ResponseEntity.ok(residences);
    }

    @GetMapping("/{residenceId}")
    public ResponseEntity<ResidenceResponse> getResidence(@PathVariable long residenceId) {
        Residence residence = residenceService.findByResidenceId(residenceId);
        return ResponseEntity.ok(ResidenceResponse.from(residence));
    }

    @PutMapping
    public ResponseEntity<ResidenceResponse> update(@Valid @RequestBody ResidenceRequestDto request) {
        Residence residence = residenceService.update(
                request.residenceId(), request.city(), request.district(), request.neighborhood(), request.active()
        );
        return ResponseEntity.ok(ResidenceResponse.from(residence));
    }

    @DeleteMapping("/{residenceId}")
    public ResponseEntity<ResidenceResponse> delete(@PathVariable long residenceId) {
        Residence residence = residenceService.removeByResidenceId(residenceId);
        return ResponseEntity.ok(ResidenceResponse.from(residence));
    }
}
