package com.prime.football.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.prime.football.entity.Player;
import com.prime.football.service.PlayerService;

@RestController
@RequestMapping("/api/players")
@CrossOrigin
public class PlayerController {
	
	@Autowired
	private PlayerService playerService;
	
	@PostMapping("/register")
	public Player register(@RequestBody Player player) {
		return playerService.registerPlayer(player);
	}
	
	
}
