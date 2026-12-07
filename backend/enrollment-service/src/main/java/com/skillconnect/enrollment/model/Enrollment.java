package com.skillconnect.enrollment.model;
import jakarta.persistence.*;import java.time.LocalDate;
@Entity @Table(name="enrollments",uniqueConstraints=@UniqueConstraint(columnNames={"studentId","courseId"}))
public class Enrollment{
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false) private Long studentId;@Column(nullable=false) private Long courseId;
 @Column(nullable=false) private LocalDate enrollmentDate;@Column(nullable=false) private String status;
 public Long getId(){return id;}public void setId(Long v){id=v;}
 public Long getStudentId(){return studentId;}public void setStudentId(Long v){studentId=v;}
 public Long getCourseId(){return courseId;}public void setCourseId(Long v){courseId=v;}
 public LocalDate getEnrollmentDate(){return enrollmentDate;}public void setEnrollmentDate(LocalDate v){enrollmentDate=v;}
 public String getStatus(){return status;}public void setStatus(String v){status=v;}
}
