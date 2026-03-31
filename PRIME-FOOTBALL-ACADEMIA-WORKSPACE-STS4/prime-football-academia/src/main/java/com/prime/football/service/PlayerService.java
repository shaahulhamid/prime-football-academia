package com.prime.football.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.prime.football.entity.Player;
import com.prime.football.repository.PlayerRepository;

@Service
public class PlayerService {
	
	@Autowired
	private PlayerRepository playerRepository;
	
	public Player registerPlayer(Player player) {
		return playerRepository.save(player);
	}
	
	
}
