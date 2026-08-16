package com.jobradar.preference.data.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;


@Entity
@Getter
@Setter
public class JobPreference {

    @Id
    @GeneratedValue
    private UUID id;
    private UUID userId;

    private String locations;
    private String employmentTypes;

    private String experienceLevels;
    private Integer dailyApplicationTarget;



}
