package com.example.kuit_9week_mission.domain.club.dto.response;

import com.example.kuit_9week_mission.domain.club.model.Club;

import java.util.List;

public record ClubListResponse (
        List<Club> data, // 방금 만든 알맹이들이 여기에 리스트로 들어감
        Long lastId,             // 다음 페이지 조회를 위한 커서
        boolean hasNext
)
{
    public static ClubListResponse of(List<Club> data, Long lastId, boolean hasNext) {
        return new ClubListResponse(data, lastId, hasNext);
    }

}
