package ru.mephi.hibernate_2.dto.nested;

import lombok.Data;

import java.util.UUID;

@Data
public class CourseInfo {

    private UUID id;
    private String code;
    private String title;
}
