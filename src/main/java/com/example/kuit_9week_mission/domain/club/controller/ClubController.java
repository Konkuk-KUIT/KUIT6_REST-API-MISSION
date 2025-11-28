package com.example.kuit_9week_mission.domain.club.controller;

import com.example.kuit_9week_mission.domain.club.model.*;
import com.example.kuit_9week_mission.domain.club.service.ClubMemberService;
import com.example.kuit_9week_mission.domain.club.service.ClubService;
import com.example.kuit_9week_mission.global.common.auth.StudentId;
import com.example.kuit_9week_mission.global.common.response.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clubs")
@RequiredArgsConstructor
public class ClubController {

    private final ClubService clubService;
    private final ClubMemberService clubMemberService;

    @GetMapping
    public ApiResponse<ClubList> getClubList(@RequestParam ClubStatus status, @RequestParam(required = false) Long lastId) {
        ClubList response = clubService.getClubs(status, lastId);
        return ApiResponse.ok(response);
    }

    @PutMapping("/{clubId}")
    public ApiResponse<String> updateClub(@PathVariable Long clubId, @RequestBody ClubUpdate club) {
        clubService.clubUpdate(clubId, club);
        return ApiResponse.ok("동아리 정보 수정 성공");
    }

    @DeleteMapping("/{clubId}")
    public ApiResponse<String> deleteClub(@PathVariable Long clubId) {
        clubService.clubDelete(clubId);
        return ApiResponse.ok("동아리 삭제 성공");
    }

    @PostMapping("/{clubId}/join")
    public ApiResponse<String> joinClub(@PathVariable Long clubId, @StudentId Long studentId) {
        clubMemberService.join(studentId, clubId);
        return ApiResponse.ok("동아리 가입 성공");
    }

    @GetMapping("/all")
    public ApiResponse<JoinedClubs> getAllJoinedClubs(@StudentId Long studentId) {
        JoinedClubs clubs =  clubMemberService.getJoinedClubs(studentId);
        return ApiResponse.ok(clubs);
    }
}
