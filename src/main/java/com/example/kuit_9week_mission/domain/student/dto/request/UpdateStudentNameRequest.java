package com.example.kuit_9week_mission.domain.student.dto.request;

import jakarta.validation.constraints.NotBlank;

public record UpdateStudentNameRequest(
        @NotBlank(message = "학생 이름은 null이거나 공백일 수 없음.")
        String name
) {
}
