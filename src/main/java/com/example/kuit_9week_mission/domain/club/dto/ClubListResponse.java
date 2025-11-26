package com.example.kuit_9week_mission.domain.club.dto;

import com.example.kuit_9week_mission.domain.club.model.ClubStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.List;

@Getter
@AllArgsConstructor
public class ClubListResponse {
    private List<ClubDto> data;
    private Long lastId;
    private boolean hasNext; // 왜 필요할까??
}
