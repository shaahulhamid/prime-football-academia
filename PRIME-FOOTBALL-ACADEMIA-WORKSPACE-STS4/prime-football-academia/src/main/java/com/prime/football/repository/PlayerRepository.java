package com.prime.football.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.prime.football.entity.Player;

public interface PlayerRepository extends JpaRepository<Player, Long>{
	Optional<Player> findByEmail(String email);
}
