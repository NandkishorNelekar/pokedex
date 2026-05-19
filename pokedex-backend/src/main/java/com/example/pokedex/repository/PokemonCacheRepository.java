package com.example.pokedex.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.pokedex.model.PokemonCache;

@Repository
public interface PokemonCacheRepository extends JpaRepository<PokemonCache, String> {
}