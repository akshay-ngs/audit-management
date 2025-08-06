package com.ngs.audit.service.Impl;

import com.ngs.audit.dto.request.OrganizationRequest;
import com.ngs.audit.dto.response.OrganizationResponse;
import com.ngs.audit.entity.Organization;
import com.ngs.audit.exception.DuplicateResourceException;
import com.ngs.audit.exception.ResourceNotFoundException;
import com.ngs.audit.repository.OrganizationRepository;
import com.ngs.audit.service.OrganizationService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrganizationServiceImpl implements OrganizationService {

    private final OrganizationRepository organizationRepository;

    public OrganizationServiceImpl(OrganizationRepository organizationRepository) {
        this.organizationRepository = organizationRepository;
    }

    @Override
    public OrganizationResponse createOrganization(OrganizationRequest request) {
        if (organizationRepository.existsByEmail(request.getEmail())) {
            throw new DuplicateResourceException("Organization with email already exists: " + request.getEmail());
        }

        Organization organization = new Organization();
        organization.setOrganizationName(request.getOrganizationName());
        organization.setEmail(request.getEmail());
        organization.setPassword(request.getPassword());

        Organization savedOrganization = organizationRepository.save(organization);
        return mapToResponse(savedOrganization);
    }

//    @Override
    public List<OrganizationResponse> getAllOrganizations() {
        List<Organization> organizations = organizationRepository.findAll();
        return organizations.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public Page<OrganizationResponse> getOrganizations(Pageable pageable) {
        return organizationRepository.findAll(pageable)
                .map(this::mapToResponse);
    }


    @Override
    public OrganizationResponse getOrganizationById(Long id) {
        Organization organization = organizationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Organization not found with ID: " + id));
        return mapToResponse(organization);
    }

    @Override
    public OrganizationResponse updateOrganization(Long id, OrganizationRequest request) {
        Organization organization = organizationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Organization not found with ID: " + id));

        if (!organization.getEmail().equals(request.getEmail()) &&
                organizationRepository.existsByEmail(request.getEmail())) {
            throw new DuplicateResourceException("Organization with email already exists: " + request.getEmail());
        }

        organization.setOrganizationName(request.getOrganizationName());
        organization.setEmail(request.getEmail());
        if (request.getPassword() != null && !request.getPassword().isEmpty()) {
            organization.setPassword(request.getPassword());
        }

        Organization updatedOrganization = organizationRepository.save(organization);
        return mapToResponse(updatedOrganization);
    }

    @Override
    public void deleteOrganization(Long id) {
        Organization organization = organizationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Organization not found with ID: " + id));
        organizationRepository.delete(organization);
    }

    private OrganizationResponse mapToResponse(Organization organization) {
        OrganizationResponse response = new OrganizationResponse();
        response.setId(organization.getId());
        response.setOrganizationName(organization.getOrganizationName());
        response.setEmail(organization.getEmail());
        response.setCreatedAt(organization.getCreatedAt());
        response.setUpdatedAt(organization.getUpdatedAt());
        return response;
    }
}
