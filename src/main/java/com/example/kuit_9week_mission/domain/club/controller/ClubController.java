package com.example.kuit_9week_mission.domain.club.controller;

import com.example.kuit_9week_mission.domain.auth.dto.request.ClubUpdateRequest;
import com.example.kuit_9week_mission.domain.auth.dto.response.ClubScrollResponse;
import com.example.kuit_9week_mission.domain.club.model.ClubStatus;
import com.example.kuit_9week_mission.domain.club.service.ClubMemberService;
import com.example.kuit_9week_mission.domain.club.service.ClubService;
import com.example.kuit_9week_mission.global.common.auth.StudentId;
import com.example.kuit_9week_mission.global.common.response.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/clubs")
@RequiredArgsConstructor
public class ClubController {

    private final ClubService clubService;
    private final ClubMemberService clubMemberService;

    // TODO 1: 동아리 목록 조회
    @GetMapping
    public ApiResponse<ClubScrollResponse> getClubs(
            @RequestParam("status") ClubStatus status,
            @RequestParam(value = "lastId", required = false) Long lastId
    ) {
        // 페이지 사이즈 5 고정
        ClubScrollResponse response = clubService.getClubs(status, lastId, 5);
        return ApiResponse.ok(response);
    }

    // TODO 2: 동아리 update
    @PutMapping("/{clubId}")
    public ApiResponse<Void> updateClub(
            @PathVariable Long clubId,
            @RequestBody ClubUpdateRequest request
    ) {
        clubService.updateClub(clubId, request);
        return ApiResponse.ok(null);
    }

    // TODO 3: 동아리 DELETE
    @DeleteMapping("/{clubId}")
    public ApiResponse<Void> deleteClub(
            @PathVariable Long clubId
    ) {
        clubService.deleteClub(clubId);
        return ApiResponse.ok(null);
    }

    // TODO 5: 동아리 가입
    @PostMapping("/{clubId}/join")
    public ApiResponse<Void> joinClub(
            @PathVariable Long clubId,
            @StudentId Long studentId
    ) {
        clubMemberService.joinClub(clubId, studentId);
        return ApiResponse.ok(null);
    }
}