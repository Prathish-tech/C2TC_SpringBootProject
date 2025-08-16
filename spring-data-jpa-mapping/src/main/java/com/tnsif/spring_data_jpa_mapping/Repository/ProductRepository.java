package com.tnsif.spring_data_jpa_mapping.Repository;

import com.tnsif.spring_data_jpa_mapping.Entity.*;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product,Integer> {
}