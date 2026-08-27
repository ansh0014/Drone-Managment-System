package com.drone.management.site.controller;

import com.drone.management.site.entity.Site;
import com.drone.management.site.service.SiteService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/sites")
public class SiteController {

    private final SiteService siteService;

    public SiteController(SiteService siteService) {
        this.siteService = siteService;
    }

    @PostMapping
    public ResponseEntity<Site> createSite(
            @RequestParam String name,
            @RequestParam(required = false) String description,
            @RequestParam Double latitude,
            @RequestParam Double longitude,
            @RequestParam UUID organisationId
    ) {

        Site site = siteService.createSite(
                name,
                description,
                latitude,
                longitude,
                organisationId
        );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(site);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Site> getSite(
            @PathVariable UUID id
    ) {

        return ResponseEntity.ok(
                siteService.getSite(id)
        );
    }

    @GetMapping("/organisation/{organisationId}")
    public ResponseEntity<List<Site>> getSitesByOrganisation(
            @PathVariable UUID organisationId
    ) {

        return ResponseEntity.ok(
                siteService.getAllSitesByOrganisationId(
                        organisationId
                )
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSite(
            @PathVariable UUID id
    ) {

        siteService.deleteSite(id);

        return ResponseEntity.noContent().build();
    }
}