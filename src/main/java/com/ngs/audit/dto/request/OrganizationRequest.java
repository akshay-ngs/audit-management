package com.ngs.audit.dto.request;

import lombok.Data;

@Data
public class OrganizationRequest {
    private String organizationName;
    private String email;
    private String password;
}
