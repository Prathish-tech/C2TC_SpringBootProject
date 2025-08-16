package com.tnsif.OneToManyMapping.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.tnsif.OneToManyMapping.Entity.*;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
}