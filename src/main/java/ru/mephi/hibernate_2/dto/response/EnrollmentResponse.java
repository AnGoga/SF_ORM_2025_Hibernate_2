package ru.mephi.hibernate_2.dto.response;

import lombok.Data;
import ru.mephi.hibernate_2.dto.nested.CourseInfo;
import ru.mephi.hibernate_2.dto.nested.StudentInfo;
import ru.mephi.hibernate_2.enums.EnrollmentRole;
import ru.mephi.hibernate_2.enums.EnrollmentStatus;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class EnrollmentResponse {

    private UUID id;
    private EnrollmentRole role;
    private LocalDateTime enrolledAt;
    private EnrollmentStatus status;
    private Double finalGrade;
    private StudentInfo student;
    private CourseInfo course;
    private LocalDateTime createdAt;
}
