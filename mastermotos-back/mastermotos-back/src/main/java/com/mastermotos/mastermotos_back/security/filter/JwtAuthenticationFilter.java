package com.mastermotos.mastermotos_back.security.filter;

import java.io.IOException;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.mastermotos.mastermotos_back.entities.Usuario;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import static com.mastermotos.mastermotos_back.security.TokenJwtConfig.*;

public class JwtAuthenticationFilter extends UsernamePasswordAuthenticationFilter {

    private AuthenticationManager authenticationManager;

    public JwtAuthenticationFilter(AuthenticationManager authenticationManager) {
        this.authenticationManager = authenticationManager;
    }

    @Override
    public Authentication attemptAuthentication(HttpServletRequest request, HttpServletResponse response)
            throws AuthenticationException {
        Usuario user =null;
        String username = null;
        String password = null;
        
            try {
                user = new ObjectMapper().readValue(request.getInputStream(), Usuario.class);
                username = user.getNombreusuario();
                password = user.getPassword();
            } catch (StreamReadException e) {
                e.printStackTrace();
            } catch (DatabindException e) {
                e.printStackTrace();
            } catch (IOException e) {
                e.printStackTrace();
            }

            UsernamePasswordAuthenticationToken authenticationToken = 
            new UsernamePasswordAuthenticationToken(username, password);

            return authenticationManager.authenticate(authenticationToken);
    }

    @Override
    protected void successfulAuthentication(HttpServletRequest request, HttpServletResponse response, FilterChain chain,
            Authentication authResult) throws IOException, ServletException {

                User user = (User) authResult.getPrincipal();
                String nombreUSuario = user.getUsername();
                Collection<? extends GrantedAuthority> roles = 
                authResult.getAuthorities();

                Claims claims = Jwts.claims().add("authorities", new ObjectMapper()
                .writeValueAsString(roles)).build();

                String token = Jwts.builder()
                .subject(nombreUSuario)
                .claims(claims)
                .expiration(new Date(System.currentTimeMillis() + 86400000))
                .issuedAt(new Date())
                .signWith(SECRET_KEY)
                .compact();
                
                response.addHeader(HEADER_AUTHORIZATION, TOKEN_PREFIX + token);
                Map<String,String> body = new HashMap<>();
                body.put("token", token);
                body.put("nombreusuario", nombreUSuario);
                body.put("mensaje", String.format("Bienvenido %s", nombreUSuario));

                response.getWriter().write(new ObjectMapper().writeValueAsString(body));
                response.setContentType(CONTENT_TYPE);
                response.setStatus(200);
    }

    @Override
    protected void unsuccessfulAuthentication(HttpServletRequest request, HttpServletResponse response,
            AuthenticationException failed) throws IOException, ServletException {
                Map<String,String> body = new HashMap<>();
                body.put("mensaje", "Usuario o contraseña incorrectos");
                body.put("error", failed.getMessage());
                response.getWriter().write(new ObjectMapper().writeValueAsString(body));
                response.setContentType(CONTENT_TYPE);
                response.setStatus(401);
    }

    

    

    

}
