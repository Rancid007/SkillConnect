package com.skillconnect.auth.security;
import java.util.Date;
import javax.crypto.SecretKey;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
@Service
public class JwtService {
 private final SecretKey key; private final long expiration;
 public JwtService(@Value("${app.jwt.secret}") String secret,@Value("${app.jwt.expiration-ms}") long expiration){
  this.key=Keys.hmacShaKeyFor(secret.getBytes(java.nio.charset.StandardCharsets.UTF_8)); this.expiration=expiration;
 }
 public String generate(Long id,String name,String email,String role){
  long now=System.currentTimeMillis();
  return Jwts.builder().subject(email).claim("userId",id).claim("name",name).claim("role",role)
   .issuedAt(new Date(now)).expiration(new Date(now+expiration)).signWith(key).compact();
 }
}
