package ru.mephi.hibernate_2.mapper;

import org.mapstruct.*;
import ru.mephi.hibernate_2.dto.request.TeacherRequest;
import ru.mephi.hibernate_2.dto.response.TeacherResponse;
import ru.mephi.hibernate_2.entity.person.Teacher;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface TeacherMapper {

    Teacher toEntity(TeacherRequest request);

    TeacherResponse toResponse(Teacher teacher);

    List<TeacherResponse> toResponseList(List<Teacher> teachers);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    void updateEntityFromRequest(TeacherRequest request, @MappingTarget Teacher teacher);
}
