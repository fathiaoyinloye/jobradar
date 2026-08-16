package com.jobradar.job.data.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

import static jakarta.persistence.GenerationType.AUTO;

@Getter
@Setter
@Entity
public class JobPosting {

    @Id
    @GeneratedValue(strategy =AUTO)
    private UUID id;

    private UUID sourceId;
    private String externalId;

    private String title;
    private String companyName;

    private String description;
    private String location;

    @Enumerated(EnumType.STRING)
    private WorkType workType;

    @Enumerated(EnumType.STRING)
    private EmploymentType employmentType;

    @Enumerated(EnumType.STRING)
    private ExperienceLevel experienceLevel;

    private String sourceUrl;
    private String applicationUrl;

    private LocalDateTime postedAt;
    private LocalDateTime discoveredAt;

}
