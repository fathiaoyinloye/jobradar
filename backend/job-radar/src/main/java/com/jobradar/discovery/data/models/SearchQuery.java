package com.jobradar.discovery.data.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@Entity
public class SearchQuery {

    @Id
    @GeneratedValue
    private UUID id;

    private UUID userId;
    private String query;

    private boolean active;
    private String createdAt;
}


