package ru.mephi.hibernate_2.dto.nested;

import lombok.Data;

import java.util.UUID;

@Data
public class AuthorInfo {

    private UUID id;
    private String firstName;
    private String lastName;
    private String academicTitle;
}
