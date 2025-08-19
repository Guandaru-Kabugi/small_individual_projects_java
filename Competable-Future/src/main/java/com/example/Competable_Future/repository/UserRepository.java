package com.example.Competable_Future.repository;

import com.example.Competable_Future.model.AppUsers;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<AppUsers, Long> {
}
