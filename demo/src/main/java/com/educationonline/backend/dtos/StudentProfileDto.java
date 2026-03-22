package com.educationonline.backend.dtos;

import com.educationonline.backend.entities.StudentLevel;

public record StudentProfileDto(
    StudentLevel studentLevel,
    Long streamId,
    Long yearId
) {

}
