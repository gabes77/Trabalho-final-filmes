
package com.trabalho.filmes.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.trabalho.filmes.model.Filme;

public interface FilmeRepository extends JpaRepository<Filme, Long> {
}
