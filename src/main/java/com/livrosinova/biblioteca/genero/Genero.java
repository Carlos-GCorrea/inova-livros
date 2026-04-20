package com.livrosinova.biblioteca.genero;

import com.livrosinova.biblioteca.utils.Sluggable;
import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Table(name = "generos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Genero implements Sluggable {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, unique = true)
    private String nome;

    @Column(nullable = false, unique = true, updatable = false)
    private String slug;

    @PrePersist
    private void prePersist() {
        this.slug = generateSlug();
    }

    @Override
    public String getNameForSlug() {
        return this.nome;
    }
}
