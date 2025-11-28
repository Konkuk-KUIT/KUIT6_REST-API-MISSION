package com.example.kuit_9week_mission.domain.club.controller;

import com.example.kuit_9week_mission.domain.club.dto.ClubListResponse;
import com.example.kuit_9week_mission.domain.club.dto.ClubRequest;
import com.example.kuit_9week_mission.domain.club.model.ClubStatus;
import com.example.kuit_9week_mission.domain.club.service.ClubMemberService;
import com.example.kuit_9week_mission.domain.club.service.ClubService;
import com.example.kuit_9week_mission.global.common.response.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/clubs")
@RequiredArgsConstructor
public class ClubController {

    private final ClubService clubService;
    private final ClubMemberService clubMemberService;

    @GetMapping
    public ApiResponse<ClubListResponse> getClubs(
            @RequestParam(required = false) Long lastId,
            @RequestParam ClubStatus status
    ) {
        return ApiResponse.ok(clubService.getClubs(lastId, status));
    }

    @PutMapping("/{clubId}")
    public ApiResponse<String> modifyClub(
            @PathVariable Long clubId,
            @RequestBody ClubRequest request
    ) {
        clubService.modifyClub(clubId, request);
        return ApiResponse.ok("동아리 정보 수정 성공");
    }

    @DeleteMapping("/{clubId}")
    public ApiResponse<String> deleteClub(
            @PathVariable Long clubId
    ) {
        clubService.deleteClub(clubId);
        return ApiResponse.ok("동아리 삭제 성공");
    }
}
