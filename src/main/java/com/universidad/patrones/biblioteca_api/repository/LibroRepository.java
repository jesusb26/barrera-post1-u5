package com.universidad.patrones.biblioteca_api.repository;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.universidad.patrones.biblioteca_api.model.Libro;
@Repository
public interface LibroRepository extends JpaRepository<Libro, Long> {
 // Método derivado del nombre — Spring genera el SQL automáticamente
 List<Libro> findByAutorIgnoreCase(String autor);
 List<Libro> findByCategoria(String categoria);
 boolean existsByIsbn(String isbn);
 // Consulta JPQL personalizada
 @Query("SELECT l FROM Libro l WHERE l.titulo LIKE %:palabra%")
 List<Libro> buscarPorPalabra(@Param("palabra") String palabra);
}
