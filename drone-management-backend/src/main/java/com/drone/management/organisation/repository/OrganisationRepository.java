package com.drone.management.organisation.repository;

import com.drone.management.organisation.entity.Organisation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface OrganisationRepository
        extends JpaRepository<Organisation, UUID> {

    Optional<Organisation> findByName(String name);

    boolean existsByName(String name);
}