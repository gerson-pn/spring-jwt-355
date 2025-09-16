package com.fatec.caderneta.servico;

import java.security.Key;
import java.util.Date;
import java.util.List;

import org.springframework.stereotype.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtServico {

	private final String CHAVE_TEXTO = "TEXTOGRANDECOM32BYTES:@$#%kajwtdgcvgdge";
	private final Key CHAVE_SECRETA = Keys.hmacShaKeyFor(CHAVE_TEXTO.getBytes());
	private final long TEMPO_MILI = 15 * 60 * 1000;

	private Claims claims(String token) {
		return Jwts.parserBuilder().setSigningKey(CHAVE_SECRETA).build().parseClaimsJws(token).getBody();
	}

	public String nomeUsuario(String token) {
		return claims(token).getSubject();
	}

	@SuppressWarnings("unchecked")
	public List<String> roles(String token) {
		return claims(token).get("roles", List.class);
	}

	public String gerarToken(String nomeUsuario, List<String> roles) {
		return Jwts.builder().setSubject(nomeUsuario).claim("roles", roles).setIssuedAt(new Date())
				.setExpiration(new Date(System.currentTimeMillis() + TEMPO_MILI))
				.signWith(CHAVE_SECRETA, SignatureAlgorithm.HS256).compact();
	}

	public boolean tokenValido(String token) {
		try {
			claims(token);
			return true;
		} catch (Exception e) {
			return false;
		}

	}
}


