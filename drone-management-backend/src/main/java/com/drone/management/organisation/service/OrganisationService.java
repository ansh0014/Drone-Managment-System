package com.drone.management.organisation.service;

import com.drone.management.organisation.entity.Organisation;
import com.drone.management.organisation.repository.OrganisationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class OrganisationService {

    private final OrganisationRepository organisationRepository;

        public OrganisationService(OrganisationRepository organisationRepository) {
                this.organisationRepository = organisationRepository;
        }

    @Transactional
    public Organisation createOrganisation(
            String name,
            String description
    ) {

        if (organisationRepository.existsByName(name)) {
            throw new IllegalArgumentException(
                    "Organisation already exists"
            );
        }

        Organisation organisation = Organisation.builder()
                .name(name)
                .description(description)
                .build();

        return organisationRepository.save(organisation);
    }

    @Transactional(readOnly = true)
    public Organisation getOrganisation(UUID id) {

        return organisationRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Organisation not found"
                        )
                );
    }

    @Transactional(readOnly = true)
    public List<Organisation> getAllOrganisations() {
        return organisationRepository.findAll();
    }
}