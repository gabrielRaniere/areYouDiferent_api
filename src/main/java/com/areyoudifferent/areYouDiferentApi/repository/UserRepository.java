package com.areyoudifferent.areYouDiferentApi.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.areyoudifferent.areYouDiferentApi.entity.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long>{
	public Optional<User> findFirstByUsername(String username);
}
