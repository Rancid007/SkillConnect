package com.skillconnect.enrollment.controller;
import com.skillconnect.enrollment.model.Enrollment;import com.skillconnect.enrollment.repository.EnrollmentRepository;
import com.skillconnect.enrollment.service.CourseClient;import io.jsonwebtoken.Claims;import jakarta.validation.Valid;import jakarta.validation.constraints.NotNull;
import org.springframework.http.*;import org.springframework.security.access.prepost.PreAuthorize;import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;import java.time.LocalDate;import java.util.*;
@RestController @RequestMapping("/api/enrollments")
public class EnrollmentController{
 private final EnrollmentRepository repo;private final CourseClient courses;
 public EnrollmentController(EnrollmentRepository r,CourseClient c){repo=r;courses=c;}
 public record EnrollRequest(@NotNull Long courseId){}
 @PostMapping @PreAuthorize("hasRole('STUDENT')") public ResponseEntity<?> enroll(@Valid @RequestBody EnrollRequest req,Authentication auth){
  Claims claims=(Claims)auth.getDetails();Long studentId=((Number)claims.get("userId")).longValue();
  if(!courses.exists(req.courseId()))return ResponseEntity.badRequest().body(Map.of("message","Course does not exist"));
  if(repo.existsByStudentIdAndCourseId(studentId,req.courseId()))return ResponseEntity.badRequest().body(Map.of("message","Already enrolled in this course"));
  Enrollment e=new Enrollment();e.setStudentId(studentId);e.setCourseId(req.courseId());e.setEnrollmentDate(LocalDate.now());e.setStatus("ENROLLED");
  return ResponseEntity.status(HttpStatus.CREATED).body(repo.save(e));
 }
 @GetMapping("/student/{studentId}") public ResponseEntity<?> byStudent(@PathVariable Long studentId,Authentication auth){
  Claims claims=(Claims)auth.getDetails();Long requester=((Number)claims.get("userId")).longValue();
  boolean admin=auth.getAuthorities().stream().anyMatch(a->a.getAuthority().equals("ROLE_ADMIN"));
  if(!admin && !requester.equals(studentId))return ResponseEntity.status(403).body(Map.of("message","You can view only your own enrollments"));
  return ResponseEntity.ok(repo.findByStudentId(studentId));
 }
}
