package com.transvision.form.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.transvision.form.entity.User;

@Repository
public interface UserRepository extends JpaRepository<User, Integer>{
}
