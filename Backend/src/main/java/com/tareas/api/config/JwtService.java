package com.tareas.api.config;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.Map;
import java.util.function.Function;

/**
 * Servicio para generar y validar tokens JWT.
 */
@Service
public class JwtService {

    @Value("${application.security.jwt.secret}")
    private String claveSecreta;

    @Value("${application.security.jwt.expiration}")
    private long tiempoExpiracion;

    public String extraerNombreUsuario(String token) {
        return extraerClaim(token, Claims::getSubject);
    }

    public <T> T extraerClaim(String token, Function<Claims, T> resolver) {
        return resolver.apply(extraerTodosClaims(token));
    }

    public String generarToken(Map<String, Object> extraClaims, String nombreUsuario) {
        return construirToken(extraClaims, nombreUsuario, tiempoExpiracion);
    }

    private String construirToken(Map<String, Object> claims, String subject, long expiracion) {
        return Jwts.builder()
                .claims(claims)
                .subject(subject)
                .issuedAt(new Date(System.currentTimeMillis()))
                .expiration(new Date(System.currentTimeMillis() + expiracion))
                .signWith(claveFirmado())
                .compact();
    }

    public boolean esTokenValido(String token, String nombreUsuario) {
        return extraerNombreUsuario(token).equals(nombreUsuario) && !estaExpirado(token);
    }

    private boolean estaExpirado(String token) {
        return extraerClaim(token, Claims::getExpiration).before(new Date());
    }

    private Claims extraerTodosClaims(String token) {
        return Jwts.parser()
                .verifyWith(claveFirmado())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    private SecretKey claveFirmado() {
        return Keys.hmacShaKeyFor(Decoders.BASE64.decode(claveSecreta));
    }
}
