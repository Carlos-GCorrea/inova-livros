package com.livrosinova.biblioteca.autor;

import com.livrosinova.biblioteca.livro.Livro;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "autores")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Autor {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private String nome;

    @Column(columnDefinition = "TEXT")
    private String bio;
    private int anoDeNascimento;
    private String nacionalidade;

    @ManyToMany(mappedBy = "autores")
    private List<Livro> livros =  new ArrayList<>();
}
