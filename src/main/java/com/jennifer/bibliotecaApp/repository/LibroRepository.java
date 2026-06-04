package com.jennifer.bibliotecaApp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.jennifer.bibliotecaApp.entity.Libro;

@Repository
public interface LibroRepository extends JpaRepository<Libro, Long> {
}