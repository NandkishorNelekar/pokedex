package com.example.pokedex.service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.example.pokedex.model.PokemonCache;
import com.example.pokedex.repository.PokemonCacheRepository;

@Service
public class PokemonService {

    private final PokemonCacheRepository repository;
    private final RestTemplate restTemplate = new RestTemplate();
    private final String API_URL = "https://pokeapi.co/api/v2/pokemon/";

    public PokemonService(PokemonCacheRepository repository) {
        this.repository = repository;
    }

    public String getPokemonDetails(String name) {
        String cleanName = name.toLowerCase().trim();

        Optional<PokemonCache> cachedData = repository.findById(cleanName);
        if (cachedData.isPresent()) {
            PokemonCache cache = cachedData.get();
            
            long ageInSeconds = Duration.between(cache.getCachedAt(), LocalDateTime.now()).toSeconds();
            if (ageInSeconds < 600) {
                return cache.getApiData();
            } else {
                repository.delete(cache);
            }
        }

        try {
            String url = API_URL + cleanName;
            String jsonResponse = restTemplate.getForObject(url, String.class);

            repository.save(new PokemonCache(cleanName, jsonResponse, LocalDateTime.now()));
            return jsonResponse;
        } catch (Exception e) {
            throw new RuntimeException("Pokemon not found!");
        }
    }
}