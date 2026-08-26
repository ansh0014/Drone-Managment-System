package com.drone.management.site.service;

import com.drone.management.organisation.entity.Organisation;
import com.drone.management.organisation.repository.OrganisationRepository;
import com.drone.management.site.entity.Site;
import com.drone.management.site.repository.SiteRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class SiteService {

    private final SiteRepository siteRepository;
    private final OrganisationRepository organisationRepository;

    public SiteService(
            SiteRepository siteRepository,
            OrganisationRepository organisationRepository
    ) {
        this.siteRepository = siteRepository;
        this.organisationRepository = organisationRepository;
    }
  @Transactional
  public Site createSite(
    String name,
    String description,
    Double latitude,
    Double longitude,
    UUID organisationId
  ){
    if(siteRepository.existsByNameAndOrganisationId(name, organisationId))
    {
          throw new IllegalArgumentException(
                    "Site already exists in this organisation"
            );
  }
  Organisation organisation = organisationRepository.findById(organisationId)
  .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Organisation not found"
                        )
                );
    Site site = new Site();
    site.setName(name);
    site.setDescription(description);
    site.setLatitude(latitude);
    site.setLongitude(longitude);
    site.setOrganisation(organisation);
    return siteRepository.save(site);

}
@Transactional(readOnly =true)
public Site getSite(UUID id){
    return siteRepository.findById(id)
    .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Site not found"
                        )
    
    );
}
@Transactional(readOnly = true)
public List<Site> getAllSitesByOrganisationId(UUID organisationId){
    return siteRepository.findByOrganisationId(organisationId);
}
@Transactional
public void deleteSite(UUID id){
    if(!siteRepository.existsById(id)){
        throw new IllegalArgumentException(
                    "Site not found"
            );
    }
    siteRepository.deleteById(id);
}
}