package com.hospitalizacionapi.hospitalizacionapi.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.hospitalizacionapi.hospitalizacionapi.entity.login.LoginEntity;

@Repository
public interface LoginRepository extends JpaRepository<LoginEntity, String> {
		Optional<LoginEntity> findByLogin(String login);
}
