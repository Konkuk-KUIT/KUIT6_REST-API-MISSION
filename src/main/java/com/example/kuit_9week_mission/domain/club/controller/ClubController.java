package com.example.kuit_9week_mission.domain.club.controller;

import com.example.kuit_9week_mission.domain.club.dto.request.UpdateClubRequest;
import com.example.kuit_9week_mission.domain.club.dto.response.ClubListResponse;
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

    // TODO 1: 동아리 목록 조회 (토큰 불필요)
    @GetMapping
    public ApiResponse<ClubListResponse> getClubs(
            @RequestParam(required = false) Long lastId,
            @RequestParam ClubStatus status) {
        return ApiResponse.ok(clubService.getClubs(lastId, status));
    }

    // TODO 2: 동아리 정보 수정 (토큰 불필요)
    @PutMapping("/{clubId}")
    public ApiResponse<Void> updateClub(
            @PathVariable Long clubId,
            @RequestBody UpdateClubRequest request) {
        clubService.updateClub(clubId, request);
        return ApiResponse.ok(null);
    }

    // TODO 3: 동아리 삭제 (토큰 불필요)
    @DeleteMapping("/{clubId}")
    public ApiResponse<Void> deleteClub(@PathVariable Long clubId) {
        clubService.deleteClub(clubId);
        return ApiResponse.ok(null);
    }

    // TODO 5: 동아리 가입 (토큰 필요)
    @PostMapping("/{clubId}/join")
    public ApiResponse<Void> joinClub(
            @StudentId Long studentId,
            @PathVariable Long clubId) {
        clubMemberService.joinClub(studentId, clubId);
        return ApiResponse.ok(null);
    }
}
