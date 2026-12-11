package com.pokemon_backend;

import com.pokemon_backend.infraestructura.PokemonRepository;
import com.pokemon_backend.infraestructura.SqliteDataSourceConfig;
import org.springframework.jdbc.core.JdbcTemplate;

import javax.sql.DataSource;
import java.io.IOException;
import java.util.List;

public class Main {
    public static void main(String[] args) throws IOException {
        Pokemon pokemon1 = new Pokemon(1, "Bulbasaur", "Planta / Veneno", 1000, 10, 1);
        Pokemon pokemon2 = new Pokemon(2, "Ivysaur", "Planta / Veneno", 1000, 30, 2);
        Pokemon pokemon3 = new Pokemon(3, "Venusaur", "Planta / Veneno", 1000, 100, 3);

        DataSource dataSource = new SqliteDataSourceConfig().dataSource();
        JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
        PokemonRepository repo = new PokemonRepository(jdbcTemplate);

        repo.init();
        jdbcTemplate.execute("DELETE FROM pokemon"); //esto para hacer pruebas en el main, sino, solo se podria ejecutar 1 vez

        repo.insert(pokemon1);
        repo.insert(pokemon2);
        repo.insert(pokemon3);

        Pokemon pokemonPorId = repo.getById(pokemon1.getId());
        System.out.println(pokemonPorId.toString()); //Se hace así para poder ver que la consulta por id funciona correctamente, el pokemon 1
        //se imprime 2 veces, en esta consulta y en la consulta a todos

        List<Pokemon> pokemons = repo.getAll();

        for  (Pokemon pokemon : pokemons) {
            System.out.println(pokemon.toString());
        }
    }
}
