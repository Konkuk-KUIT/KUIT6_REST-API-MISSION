package com.example.kuit_9week_mission.domain.club.dto.response;

import com.example.kuit_9week_mission.domain.club.model.ClubMember;
import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.LocalDateTime;

public record ClubMemberResponse(
        Long clubMemberId,

        @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss") // 날짜 예쁘게 나오게 포맷팅 (선택사항)
        LocalDateTime joinDate,

        Long studentId,
        Long clubId
) {
    // Entity -> DTO 변환 메서드
    public static ClubMemberResponse from(ClubMember clubMember) {
        return new ClubMemberResponse(
                clubMember.getClubMemberId(),
                clubMember.getJoinDate(),
                clubMember.getStudentId(),
                clubMember.getClubId()
        );
    }
}