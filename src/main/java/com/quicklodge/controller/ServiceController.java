package com.quicklodge.controller;

import com.quicklodge.dto.ServiceDTO;
import com.quicklodge.service.ServiceService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/services")
@Tag(name = "Services", description = "API de gestion des services")
@SecurityRequirement(name = "Bearer Authentication")
public class ServiceController {
    
    @Autowired
    private ServiceService serviceService;
    
    @PostMapping
    @Operation(summary = "Créer un service")
    public ResponseEntity<ServiceDTO> createService(@Valid @RequestBody ServiceDTO serviceDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(serviceService.createService(serviceDTO));
    }
    
    @GetMapping("/{id}")
    @Operation(summary = "Obtenir un service par ID")
    public ResponseEntity<ServiceDTO> getServiceById(@PathVariable Long id) {
        return ResponseEntity.ok(serviceService.getServiceById(id));
    }
    
    @GetMapping("/etablissement/{etablissementId}")
    @Operation(summary = "Obtenir les services d'un établissement")
    public ResponseEntity<List<ServiceDTO>> getServicesByEtablissement(@PathVariable Long etablissementId) {
        return ResponseEntity.ok(serviceService.getServicesByEtablissement(etablissementId));
    }
    
    @PutMapping("/{id}")
    @Operation(summary = "Mettre à jour un service")
    public ResponseEntity<ServiceDTO> updateService(@PathVariable Long id, @Valid @RequestBody ServiceDTO serviceDTO) {
        return ResponseEntity.ok(serviceService.updateService(id, serviceDTO));
    }
    
    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un service")
    public ResponseEntity<Void> deleteService(@PathVariable Long id) {
        serviceService.deleteService(id);
        return ResponseEntity.ok().build();
    }
}
