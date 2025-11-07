package ru.mephi.hibernate_2.mapper;

import org.mapstruct.*;
import ru.mephi.hibernate_2.dto.nested.CourseInfo;
import ru.mephi.hibernate_2.dto.nested.StudentInfo;
import ru.mephi.hibernate_2.dto.request.EnrollmentRequest;
import ru.mephi.hibernate_2.dto.response.EnrollmentResponse;
import ru.mephi.hibernate_2.entity.Course;
import ru.mephi.hibernate_2.entity.Enrollment;
import ru.mephi.hibernate_2.entity.person.Student;

import java.util.List;
import java.util.UUID;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface EnrollmentMapper {

    @Mapping(target = "student", source = "studentId", qualifiedByName = "studentIdToStudent")
    @Mapping(target = "course", source = "courseId", qualifiedByName = "courseIdToCourse")
    Enrollment toEntity(EnrollmentRequest request);

    @Mapping(target = "student", source = "student", qualifiedByName = "studentToStudentInfo")
    @Mapping(target = "course", source = "course", qualifiedByName = "courseToCourseInfo")
    EnrollmentResponse toResponse(Enrollment enrollment);

    List<EnrollmentResponse> toResponseList(List<Enrollment> enrollments);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "student", ignore = true)
    @Mapping(target = "course", ignore = true)
    void updateEntityFromRequest(EnrollmentRequest request, @MappingTarget Enrollment enrollment);

    @Named("studentToStudentInfo")
    default StudentInfo studentToStudentInfo(Student student) {
        if (student == null) {
            return null;
        }
        StudentInfo info = new StudentInfo();
        info.setId(student.getId());
        info.setFirstName(student.getFirstName());
        info.setLastName(student.getLastName());
        info.setStudentNo(student.getStudentNo());
        return info;
    }

    @Named("courseToCourseInfo")
    default CourseInfo courseToCourseInfo(Course course) {
        if (course == null) {
            return null;
        }
        CourseInfo info = new CourseInfo();
        info.setId(course.getId());
        info.setCode(course.getCode());
        info.setTitle(course.getTitle());
        return info;
    }

    @Named("studentIdToStudent")
    default Student studentIdToStudent(UUID studentId) {
        if (studentId == null) {
            return null;
        }
        Student student = new Student();
        student.setId(studentId);
        return student;
    }

    @Named("courseIdToCourse")
    default Course courseIdToCourse(UUID courseId) {
        if (courseId == null) {
            return null;
        }
        Course course = new Course();
        course.setId(courseId);
        return course;
    }
}
