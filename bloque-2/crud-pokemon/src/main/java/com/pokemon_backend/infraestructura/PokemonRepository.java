package com.pokemon_backend.infraestructura;

import com.pokemon_backend.Pokemon;
import com.pokemon_backend.domain.Operation;
import jakarta.annotation.PostConstruct;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class PokemonRepository {

    private final JdbcTemplate jdbcTemplate;

    public PokemonRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @PostConstruct
    public void init () {
        jdbcTemplate.execute("""
    CREATE TABLE IF NOT EXISTS pokemon (
        id INTEGER PRIMARY KEY,
        name VARCHAR(50),
        type  VARCHAR(50),
        experience INT NOT NULL,
        weight INT NOT NULL,
        sort_order INT NOT NULL)
    """);
    }

    public List<Pokemon> getAll() {
        String sql  = "SELECT * FROM pokemon";
        return jdbcTemplate.query(sql, (rs, rowNum) -> new Pokemon(
                rs.getInt("id"),
                rs.getString("name"),
                rs.getString("type"),
                rs.getInt("experience"),
                rs.getInt("weight"),
                rs.getInt("sort_order")
        ));
    }

    public void insert(Pokemon pokemon) {
        String sql = "INSERT INTO pokemon (id, name, type, experience, weight, sort_order) VALUES (?, ?, ?, ?, ?, ?)";
        jdbcTemplate.update(
                sql, pokemon.getId(),
                pokemon.getName(),
                pokemon.getType(),
                pokemon.getExperience(),
                pokemon.getWeight(),
                pokemon.getSortOrder()
        );
    }

    public Pokemon getById(int id) {
        String sql  = "SELECT * FROM pokemon WHERE id = ?";
        List<Pokemon> resultado = jdbcTemplate.query(sql, (rs, rowNum) -> new Pokemon(
                rs.getInt("id"),
                rs.getString("name"),
                rs.getString("type"),
                rs.getInt("experience"),
                rs.getInt("weight"),
                rs.getInt("sort_order")
        ), id);

        if (resultado.isEmpty()) {
            return null;
        } else {
            return resultado.get(0);
        }
    }
}
