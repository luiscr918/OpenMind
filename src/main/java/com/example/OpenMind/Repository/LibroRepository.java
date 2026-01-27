package com.example.OpenMind.Repository;

import com.example.OpenMind.Entity.Libro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LibroRepository  extends JpaRepository <Libro,Long>{
}
