package com.tnsif.OneToOneMapping.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tnsif.OneToOneMapping.Entity.*;

public interface UserRepository extends JpaRepository<User, Long> {

}