package eu.rutolo.theily.theily_server.config;

import javax.sql.DataSource;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.datasource.embedded.EmbeddedDatabaseBuilder;

@Configuration
public class DatabaseConfig {

    // private static final Logger log = LoggerFactory.getLogger(DatabaseConfig.class);

    @Bean
    DataSource dataSource() {
        return new EmbeddedDatabaseBuilder()
                .generateUniqueName(true)
                .build();
    }

    // @Bean
    // CommandLineRunner initDatabase(TemaRepo repository) {
    //     return args -> {
    //         log.info("Preloading " + repository.save(new Tema("Comidas", "Enseña qué vas a comer hoy")));
    //     };
    // }
}
