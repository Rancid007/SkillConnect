package com.skillconnect.course;
import com.skillconnect.course.controller.CourseController;import com.skillconnect.course.model.Course;
import com.skillconnect.course.repository.CourseRepository;import org.junit.jupiter.api.Test;import org.springframework.http.HttpStatus;
import java.util.List;import static org.junit.jupiter.api.Assertions.*;import static org.mockito.Mockito.*;
class CourseControllerTest{
 @Test void listReturnsCourses(){CourseRepository r=mock(CourseRepository.class);when(r.findAll()).thenReturn(List.of(new Course()));
  assertEquals(1,new CourseController(r).all().size());}
 @Test void missingCourseReturns404(){CourseRepository r=mock(CourseRepository.class);when(r.findById(99L)).thenReturn(java.util.Optional.empty());
  assertEquals(HttpStatus.NOT_FOUND,new CourseController(r).one(99L).getStatusCode());}
 @Test void searchUsesRepository(){CourseRepository r=mock(CourseRepository.class);when(r.search("java")).thenReturn(List.of());
  assertTrue(new CourseController(r).search("java").isEmpty());verify(r).search("java");}
}
