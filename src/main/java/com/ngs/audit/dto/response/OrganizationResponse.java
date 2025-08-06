package com.ngs.audit.dto.response;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class OrganizationResponse {
    private Long id;
    private String organizationName;
    private String email;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
