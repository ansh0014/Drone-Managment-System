package com.drone.management.site.repository;

import com.drone.management.site.entity.Site;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface SiteRepository extends JpaRepository<Site, UUID> {

    List<Site> findByOrganisationId(UUID organisationId);

    boolean existsByNameAndOrganisationId(
            String name,
            UUID organisationId
    );
}