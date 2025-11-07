package ru.mephi.hibernate_2.dto.response;

import lombok.Data;

import java.util.UUID;

@Data
public class TagShortResponse {

    private UUID id;
    private String name;
    private String slug;
}
