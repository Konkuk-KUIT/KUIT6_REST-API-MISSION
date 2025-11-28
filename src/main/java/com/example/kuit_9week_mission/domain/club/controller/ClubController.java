package com.example.kuit_9week_mission.domain.club.controller;

import com.example.kuit_9week_mission.domain.club.dto.ClubListResponse;
import com.example.kuit_9week_mission.domain.club.dto.ClubUpdateRequest;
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
    ){
        ClubListResponse response = clubService.getClubList(lastId,status);

        return ApiResponse.ok(response);
    }

    @PutMapping("/{clubId}")
    public ApiResponse<String> updateClubs(
        @PathVariable Long clubId,
        @RequestBody ClubUpdateRequest request
    ){
        // ✨✨ 이 줄을 추가해서 콘솔(로그)을 확인해보세요! ✨✨
        System.out.println("들어온 이름: " + request.getClubName());
        System.out.println("들어온 설명: " + request.getDescription());
        clubService.modifyClub(clubId,request);
        return ApiResponse.ok("동아리 수정을 완료했습니다.");
    }
    @DeleteMapping("/{clubId}")
    public ApiResponse<String> deleteClubs(
            @PathVariable Long clubId
    ){
        clubService.deleteClub(clubId);
        return ApiResponse.ok("동아리 삭제를 완료했습니다.");
    }
}