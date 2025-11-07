package ru.mephi.hibernate_2.dto.request;

import lombok.Data;
import ru.mephi.hibernate_2.enums.EnrollmentRole;
import ru.mephi.hibernate_2.enums.EnrollmentStatus;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class EnrollmentRequest {

    private EnrollmentRole role;
    private LocalDateTime enrolledAt;
    private EnrollmentStatus status;
    private Double finalGrade;
    private UUID studentId;
    private UUID courseId;
}
