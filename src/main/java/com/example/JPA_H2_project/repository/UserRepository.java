package com.example.JPA_H2_project.repository;

import com.example.JPA_H2_project.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

//abstracao do acesso ao banco de dados
@Repository
public interface UserRepository extends JpaRepository<User, Long> {

}
