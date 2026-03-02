package eu.rutolo.theily.theily_server.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@Entity
@Data @NoArgsConstructor @RequiredArgsConstructor
public class Usuario {

    @Id @NonNull
    private String username;
}
