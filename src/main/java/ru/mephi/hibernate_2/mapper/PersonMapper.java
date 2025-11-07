package ru.mephi.hibernate_2.mapper;

import org.mapstruct.*;
import ru.mephi.hibernate_2.dto.response.PersonResponse;
import ru.mephi.hibernate_2.entity.person.Person;
import ru.mephi.hibernate_2.entity.person.Student;
import ru.mephi.hibernate_2.entity.person.Teacher;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface PersonMapper {

    @Mapping(target = "type", expression = "java(getPersonType(person))")
    PersonResponse toResponse(Person person);

    List<PersonResponse> toResponseList(List<Person> persons);

    default String getPersonType(Person person) {
        if (person instanceof Student) {
            return "STUDENT";
        } else if (person instanceof Teacher) {
            return "TEACHER";
        }
        return "UNKNOWN";
    }
}
