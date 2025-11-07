package com.luxe.backend.interfaces.repositories;

import com.luxe.backend.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;


public interface CategoryRepository extends JpaRepository<Category, Integer> {
}
