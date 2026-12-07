package com.skillconnect.course.controller;
import com.skillconnect.course.model.Course;import com.skillconnect.course.repository.CourseRepository;
import jakarta.validation.Valid;import jakarta.validation.constraints.*;import org.springframework.http.*;
import org.springframework.security.access.prepost.PreAuthorize;import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;import java.math.BigDecimal;import java.util.*;
@RestController @RequestMapping("/api/courses")
public class CourseController{
 private final CourseRepository repo;public CourseController(CourseRepository r){repo=r;}
 public record CourseRequest(@NotBlank String title,@NotBlank String category,String description,String duration,String trainer,@NotNull @DecimalMin("0.0") BigDecimal fee){}
 @GetMapping public List<Course> all(){return repo.findAll();}
 @GetMapping("/{id}") public ResponseEntity<?> one(@PathVariable Long id){return repo.findById(id).<ResponseEntity<?>>map(ResponseEntity::ok).orElseGet(()->ResponseEntity.notFound().build());}
 @GetMapping("/search") public List<Course> search(@RequestParam(defaultValue="") String keyword){return keyword.isBlank()?repo.findAll():repo.search(keyword);}
 @PostMapping @PreAuthorize("hasRole('ADMIN')") public ResponseEntity<Course> add(@Valid @RequestBody CourseRequest r){
  Course c=new Course();apply(c,r);return ResponseEntity.status(HttpStatus.CREATED).body(repo.save(c));
 }
 @PutMapping("/{id}") @PreAuthorize("hasRole('ADMIN')") public ResponseEntity<?> update(@PathVariable Long id,@Valid @RequestBody CourseRequest r){
  return repo.findById(id).map(c->{apply(c,r);return ResponseEntity.ok(repo.save(c));}).orElseGet(()->ResponseEntity.notFound().build());
 }
 @DeleteMapping("/{id}") @PreAuthorize("hasRole('ADMIN')") public ResponseEntity<?> delete(@PathVariable Long id){
  if(!repo.existsById(id))return ResponseEntity.notFound().build();repo.deleteById(id);return ResponseEntity.noContent().build();
 }
 private void apply(Course c,CourseRequest r){c.setTitle(r.title());c.setCategory(r.category());c.setDescription(r.description());c.setDuration(r.duration());c.setTrainer(r.trainer());c.setFee(r.fee());}
}
