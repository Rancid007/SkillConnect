package com.skillconnect.auth.controller;
import com.skillconnect.auth.dto.*;
import com.skillconnect.auth.model.*;
import com.skillconnect.auth.repository.UserRepository;
import com.skillconnect.auth.security.JwtService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
@RestController @RequestMapping("/api/auth")
public class AuthController {
 private final UserRepository users; private final PasswordEncoder encoder; private final JwtService jwt;
 @Value("${app.allow-admin-registration:false}") private boolean allowAdmin;
 public AuthController(UserRepository users,PasswordEncoder encoder,JwtService jwt){this.users=users;this.encoder=encoder;this.jwt=jwt;}
 @PostMapping("/register") public ResponseEntity<?> register(@Valid @RequestBody RegisterRequest req){
  if(users.existsByEmail(req.email())) return ResponseEntity.badRequest().body(Map.of("message","Email is already registered"));
  Role role=Role.STUDENT;
  if("ADMIN".equalsIgnoreCase(req.role())){
   if(!allowAdmin) return ResponseEntity.status(HttpStatus.FORBIDDEN).body(Map.of("message","Admin self-registration is disabled"));
   role=Role.ADMIN;
  }
  User u=new User();u.setName(req.name());u.setEmail(req.email().toLowerCase());u.setPassword(encoder.encode(req.password()));u.setRole(role);
  users.save(u); return ResponseEntity.status(HttpStatus.CREATED).body(Map.of("message","Registration successful","userId",u.getId()));
 }
 @PostMapping("/login") public ResponseEntity<?> login(@Valid @RequestBody AuthRequest req){
  User u=users.findByEmail(req.email().toLowerCase()).orElse(null);
  if(u==null || !encoder.matches(req.password(),u.getPassword())) return ResponseEntity.status(401).body(Map.of("message","Invalid email or password"));
  return ResponseEntity.ok(Map.of("token",jwt.generate(u.getId(),u.getName(),u.getEmail(),u.getRole().name()),
   "user",Map.of("id",u.getId(),"name",u.getName(),"email",u.getEmail(),"role",u.getRole().name())));
 }
}
