package com.drone.management.organisation.controller;

import com.drone.management.organisation.entity.Organisation;
import com.drone.management.organisation.service.OrganisationService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/organisations")
public class OrganisationController {

    private final OrganisationService organisationService;

        public OrganisationController(OrganisationService organisationService) {
                this.organisationService = organisationService;
        }

    @PostMapping
    public ResponseEntity<Organisation> createOrganisation(
            @RequestParam String name,
            @RequestParam(required = false) String description
    ) {

        Organisation organisation =
                organisationService.createOrganisation(
                        name,
                        description
                );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(organisation);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Organisation> getOrganisation(
            @PathVariable UUID id
    ) {

        return ResponseEntity.ok(
                organisationService.getOrganisation(id)
        );
    }

    @GetMapping
    public ResponseEntity<List<Organisation>> getAllOrganisations() {

        return ResponseEntity.ok(
                organisationService.getAllOrganisations()
        );
    }
}