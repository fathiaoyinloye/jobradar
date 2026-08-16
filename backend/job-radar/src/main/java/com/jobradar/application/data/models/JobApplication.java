package com.jobradar.application.data.models;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
public class JobApplication {

    @Id
    @GeneratedValue
    private UUID id;
    private UUID userId;

    private UUID jobPostingId;

    @Enumerated(EnumType.STRING)
    private ApplicationStatus status;

    private String notes;
    private LocalDateTime createdAt;

    private LocalDateTime appliedAt;
}


