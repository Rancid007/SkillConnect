package com.skillconnect.course.model;
import jakarta.persistence.*;import java.math.BigDecimal;
@Entity @Table(name="courses")
public class Course{
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false) private String title;
 @Column(nullable=false) private String category;
 @Column(length=2000) private String description;
 private String duration; private String trainer; private BigDecimal fee;
 public Long getId(){return id;} public void setId(Long v){id=v;}
 public String getTitle(){return title;} public void setTitle(String v){title=v;}
 public String getCategory(){return category;} public void setCategory(String v){category=v;}
 public String getDescription(){return description;} public void setDescription(String v){description=v;}
 public String getDuration(){return duration;} public void setDuration(String v){duration=v;}
 public String getTrainer(){return trainer;} public void setTrainer(String v){trainer=v;}
 public BigDecimal getFee(){return fee;} public void setFee(BigDecimal v){fee=v;}
}
