package com.fatec.caderneta.controle;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.fatec.caderneta.modelo.dto.EventoDTO;
import com.fatec.caderneta.modelo.entidade.Evento;
import com.fatec.caderneta.servico.EventoServico;

import jakarta.validation.Valid;

@RestController
public class EventoControle {

	@Autowired
	private EventoServico servico;

	@PreAuthorize("hasAnyRole('ADMIN','USER')")
	@GetMapping("/listar/eventos")
	public ResponseEntity<List<Evento>> listar() {
		List<Evento> eventos = servico.listarEventos();
		return new ResponseEntity<>(eventos, HttpStatus.OK);
	}

	@PreAuthorize("hasRole('ADMIN')")
	@PostMapping("/cadastrar/evento")
	public ResponseEntity<Evento> criar(@RequestBody @Valid EventoDTO eventoDto) {
		Evento eventoCriado = servico.criarEvento(eventoDto);
		ResponseEntity<Evento> resposta = new ResponseEntity<>(eventoCriado, HttpStatus.OK);
		return resposta;
	}

	@PreAuthorize("hasRole('ADMIN')")
	@DeleteMapping("/excluir/evento")
	public void excluir(@RequestBody EventoDTO eventoDto) {
		servico.excluirEvento(eventoDto);
	}

}
