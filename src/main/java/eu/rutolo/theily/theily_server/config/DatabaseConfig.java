package eu.rutolo.theily.theily_server.config;

import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.datasource.embedded.EmbeddedDatabaseBuilder;

import eu.rutolo.theily.theily_server.model.Tema;
import eu.rutolo.theily.theily_server.model.repo.TemaRepo;

@Configuration
public class DatabaseConfig {

    private static final Logger log = LoggerFactory.getLogger(DatabaseConfig.class);

    @Bean
    DataSource dataSource() {
        return new EmbeddedDatabaseBuilder()
                .generateUniqueName(true)
                .build();
    }

    @Bean
    CommandLineRunner initDatabase(TemaRepo repository) {

        return args -> {
            log.info("Preloading " + repository.save(new Tema("Comidas", "Enseña qué vas a comer hoy")));
        };
    }
}
