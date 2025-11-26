package com.example.kuit_9week_mission.domain.club.model;

import java.time.LocalDateTime;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public class ClubMember {
    private final Long clubMemberId;
    private final LocalDateTime joinDate;
    private final Long studentId;
    private final Long clubId;
}