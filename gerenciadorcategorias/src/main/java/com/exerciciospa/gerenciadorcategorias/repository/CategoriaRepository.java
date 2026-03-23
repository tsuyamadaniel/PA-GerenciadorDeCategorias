package com.exerciciospa.gerenciadorcategorias.repository;

import com.exerciciospa.gerenciadorcategorias.entity.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
}