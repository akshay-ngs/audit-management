package com.ngs.audit.service;

import com.ngs.audit.dto.request.OrganizationRequest;
import com.ngs.audit.dto.response.OrganizationResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface OrganizationService {
    OrganizationResponse createOrganization(OrganizationRequest request);
//    List<OrganizationResponse> getAllOrganizations();
    Page<OrganizationResponse> getOrganizations(Pageable pageable);
    OrganizationResponse getOrganizationById(Long id);
    OrganizationResponse updateOrganization(Long id, OrganizationRequest request);
    void deleteOrganization(Long id);
}
