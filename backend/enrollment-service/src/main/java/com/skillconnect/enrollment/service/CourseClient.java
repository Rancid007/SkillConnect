package com.skillconnect.enrollment.service;
import org.springframework.beans.factory.annotation.Value;import org.springframework.stereotype.Component;import org.springframework.web.client.RestClient;
@Component public class CourseClient{
 private final RestClient client;
 public CourseClient(@Value("${services.course-url}") String url){client=RestClient.builder().baseUrl(url).build();}
 public boolean exists(Long id){try{return client.get().uri("/api/courses/{id}",id).retrieve().toBodilessEntity().getStatusCode().is2xxSuccessful();}
  catch(Exception e){return false;}}
}
