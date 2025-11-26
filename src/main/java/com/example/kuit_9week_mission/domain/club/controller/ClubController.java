package com.example.kuit_9week_mission.domain.club.controller;

import com.example.kuit_9week_mission.domain.club.dto.request.ClubUpdateRequest;
import com.example.kuit_9week_mission.domain.club.dto.response.ClubListResponse;
import com.example.kuit_9week_mission.domain.club.dto.response.ClubMemberListResponse;
import com.example.kuit_9week_mission.domain.club.dto.response.ClubMemberResponse;
import com.example.kuit_9week_mission.domain.club.dto.response.ClubResponse;
import com.example.kuit_9week_mission.domain.club.model.Club;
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

    //무한 스크롤
    @GetMapping
    public ApiResponse<ClubListResponse> getClubs(
            @RequestParam Long clubId,
            @RequestParam ClubStatus status
    ) {
        return ApiResponse.ok(clubService.getAllClubs(clubId, 5, status.toString()));
    }

    @PostMapping("/{clubId}")
    public ApiResponse<ClubResponse> fixClub(
            @PathVariable Long clubId,
            @RequestBody ClubUpdateRequest clubUpdateRequest
            ){
        return ApiResponse.ok(clubService.findClubById(clubId, clubUpdateRequest));
    }

    @DeleteMapping("/{clubId}")
    public ApiResponse<Club> deleteClub(
            @PathVariable Long clubId
    ){
        return ApiResponse.ok(clubService.deleteClubById(clubId));
    }

    @PostMapping("/member/{clubId}")
    public ApiResponse<ClubMemberResponse> addClubMember(
            @PathVariable Long clubId,
            @StudentId Long studentId
    ){
        return ApiResponse.ok(clubMemberService.addMemberById(clubId, studentId));
    }

    @GetMapping("/members")
    public ApiResponse<ClubMemberListResponse> getClubMembers(
            @StudentId Long studentId
    ){
        return ApiResponse.ok(clubMemberService.getMemberById(studentId));
    }
}
