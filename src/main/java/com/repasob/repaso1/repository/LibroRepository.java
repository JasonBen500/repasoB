package com.repasob.repaso1.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.repasob.repaso1.entity.Libro;

@Repository
public interface LibroRepository extends JpaRepository<Libro, Integer> {
    List <Libro> findByEstado10TrueOrderByIdLibro10Desc();
}
