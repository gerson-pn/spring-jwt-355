package com.fatec.caderneta.servico;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.fatec.caderneta.modelo.entidade.Usuario;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {
	private Map<String, Usuario> usuarios;

	@Autowired
	public UserDetailsServiceImpl(PasswordEncoderService servico) {
		this.usuarios = Map.of(
		"user@email.com", 
		new Usuario("user@email.com",servico.encode("senha123"), "USER"),
		"admin@email.com", new Usuario("admin@email.com", servico.encode("admin123"),
				"ADMIN"));
	}

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		Usuario usuario = usuarios.get(username);
		if (usuario == null) {
			throw new UsernameNotFoundException("Usuário não encontrado");
		}
		
		return User
				.builder()
				.username(usuario.getEmail())
				.password(usuario.getSenha())
				.roles(usuario.getPerfil())
				.build();
	}
}
