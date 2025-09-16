package com.fatec.caderneta.seguranca.filtro;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;
import com.fatec.caderneta.servico.JwtServico;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class JwtFiltro extends OncePerRequestFilter {
	
	private final JwtServico jwtServico;
	
    public JwtFiltro(JwtServico jwtServico) {
        this.jwtServico = jwtServico;
    }

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {

		String cabecalho = request.getHeader("Authorization");
		
		if (cabecalho != null && cabecalho.startsWith("Bearer ")) {
			
			String token = cabecalho.substring(7);

			try {
				if (jwtServico.tokenValido(token)) {
					String nomeUsuario = jwtServico.nomeUsuario(token);
					List<String> roles = jwtServico.roles(token);

					List<SimpleGrantedAuthority> authorities = new ArrayList<>();
					for (String role : roles) {
						authorities.add(new SimpleGrantedAuthority("ROLE_" + role));
					}

					UsernamePasswordAuthenticationToken autenticacao = new UsernamePasswordAuthenticationToken(
							nomeUsuario, null, authorities);

					SecurityContextHolder.getContext().setAuthentication(autenticacao);
				}
			} catch (Exception e) {
				e.printStackTrace();
				SecurityContextHolder.clearContext();
			}
		}

		filterChain.doFilter(request, response);
	}
}




