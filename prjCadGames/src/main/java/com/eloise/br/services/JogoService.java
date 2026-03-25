package com.eloise.br.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.eloise.br.entities.Jogo;
import com.eloise.br.repositories.JogoRepository;

@Service
public class JogoService {
	
	private final JogoRepository jogoRepository;
	
	@Autowired
	private JogoService(JogoRepository jogoRepository) {
		this.jogoRepository = jogoRepository;
	}
	
	public Jogo getJogoById(Long id) {
		return jogoRepository.findById(id).orElse(null);
	}
	
	public List<Jogo> getAllJogos(){
		return jogoRepository.findAll();
		
	}
	
	public Jogo saveJogo(Jogo jogo) { //Jogo maiusculo é o objeto e o minusculo é a classe
		return jogoRepository.save(jogo);
	}
	
	public void deleteJogo(Long id) {//void quer dizer  essa funçao n precisa de return
		jogoRepository.deleteById(id);
	}
	}
