package com.example.pokedex.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "pokemon_cache")
public class PokemonCache {

    @Id
    private String name;

    @Column(columnDefinition = "TEXT", nullable = false)
    private String apiData;

    @Column(name = "cached_at", nullable = false)
    private LocalDateTime cachedAt;

    public PokemonCache() {}

    public PokemonCache(String name, String apiData, LocalDateTime cachedAt) {
        this.name = name;
        this.apiData = apiData;
        this.cachedAt = cachedAt;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getApiData() { return apiData; }
    public void setApiData(String apiData) { this.apiData = apiData; }

    public LocalDateTime getCachedAt() { return cachedAt; }
    public void setCachedAt(LocalDateTime cachedAt) { this.cachedAt = cachedAt; }
}