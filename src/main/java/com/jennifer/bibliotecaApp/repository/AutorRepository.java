package com.jennifer.bibliotecaApp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.jennifer.bibliotecaApp.entity.Autor;

@Repository
public interface AutorRepository extends JpaRepository<Autor, Long> {
}
