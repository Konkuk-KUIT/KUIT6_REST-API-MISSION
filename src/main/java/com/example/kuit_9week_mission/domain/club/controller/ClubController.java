package com.example.kuit_9week_mission.domain.club.controller;

import com.example.kuit_9week_mission.domain.club.dto.request.ClubCursorRequest;
import com.example.kuit_9week_mission.domain.club.dto.request.ClubUpdateRequest;
import com.example.kuit_9week_mission.domain.club.dto.response.ClubInfoResponse;
import com.example.kuit_9week_mission.domain.club.dto.response.ClubListResponse;
import com.example.kuit_9week_mission.domain.club.model.ClubStatus;
import com.example.kuit_9week_mission.domain.club.service.ClubMemberService;
import com.example.kuit_9week_mission.domain.club.service.ClubService;
import com.example.kuit_9week_mission.global.common.response.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/clubs")
@RequiredArgsConstructor
public class ClubController {

    private final ClubService clubService;
    private final ClubMemberService clubMemberService;

    // /list?status=ACTIVE&cursor=4
    @GetMapping("/list")
    public ApiResponse<ClubListResponse> getClubs(@RequestParam(name = "status") ClubStatus status, @RequestParam(name = "cursor") long cursor) {
        return ApiResponse.ok(clubService.getClubs(status, cursor));
    }

    @PatchMapping("/update")
    public ApiResponse<ClubInfoResponse> updateClub(@RequestParam(name = "club_id") Long clubId, @RequestBody ClubUpdateRequest request) {
        return ApiResponse.ok(clubService.update(clubId, request.name(), request.description()));
    }

    @DeleteMapping("/delete")
    public ApiResponse<ClubInfoResponse> deleteClub(@RequestParam(name = "club_id") Long clubId) {
        return ApiResponse.ok(clubService.delete(clubId));
    }
}
