package com.skillconnect.course.repository;
import com.skillconnect.course.model.Course;import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;import java.util.List;
public interface CourseRepository extends JpaRepository<Course,Long>{
 @Query("select c from Course c where lower(c.title) like lower(concat('%',:q,'%')) or lower(c.category) like lower(concat('%',:q,'%'))")
 List<Course> search(String q);
}
