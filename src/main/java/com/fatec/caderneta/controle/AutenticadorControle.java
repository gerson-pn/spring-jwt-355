package com.fatec.caderneta.controle;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.fatec.caderneta.modelo.dto.LoginDTO;
import com.fatec.caderneta.servico.JwtServico;
import com.fatec.caderneta.servico.UserDetailsServiceImpl;

@RestController
public class AutenticadorControle {

	@Autowired
	private UserDetailsServiceImpl userDetailsService;

	@Autowired
	private JwtServico jwtServico;

	@PostMapping("/login")
	public ResponseEntity<String> autenticar(@RequestBody LoginDTO loginDto) {
	
		UserDetails userDetails = userDetailsService.loadUserByUsername(loginDto.getNome());
		
		List<String> roles = new ArrayList<>();
		for (var authority : userDetails.getAuthorities()) {
		    roles.add(authority.getAuthority().replace("ROLE_", ""));
		}

		String token = jwtServico.gerarToken(userDetails.getUsername(), roles);
		return ResponseEntity.ok(token);
	}

	@GetMapping("/boasvindas")
	public String boasVindas() {
		return "API funcionando!";
	}
}



