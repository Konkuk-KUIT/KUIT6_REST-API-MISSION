package com.example.kuit_9week_mission.domain.club.controller;

import com.example.kuit_9week_mission.domain.club.dto.request.UpdateClubRequest;
import com.example.kuit_9week_mission.domain.club.dto.response.ClubListResponse;
import com.example.kuit_9week_mission.domain.club.dto.response.JoinedClubResponse;
import com.example.kuit_9week_mission.domain.club.service.ClubMemberService;
import com.example.kuit_9week_mission.domain.club.service.ClubService;
import com.example.kuit_9week_mission.domain.club.dto.request.JoinClubRequest;
import com.example.kuit_9week_mission.global.common.auth.StudentId;
import com.example.kuit_9week_mission.global.common.response.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/clubs")
@RequiredArgsConstructor
public class ClubController {

    private final ClubService clubService;
    private final ClubMemberService clubMemberService;

    @GetMapping
    public ResponseEntity<ApiResponse<ClubListResponse>> getClubList(@RequestParam String status, @RequestParam int currentCursor) {

        // status를 쿼리 파라미터로 전달 -> 이에 따라 필터링
        // 쿼리 파라미터로 마지막으로 조회된 id 또한 받아온다고 가정
        ApiResponse<ClubListResponse> response = clubService.getClubList(status, currentCursor);
        return ResponseEntity.ok(response);
    }

    @PutMapping("{id}")
    public ResponseEntity<ApiResponse<String>> putClub(@PathVariable long id, @RequestBody UpdateClubRequest request) {
        System.out.println(id + request.name() + request.description());

        ApiResponse<String> response = clubService.putClub(id, request.name(), request.description());
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<ApiResponse<String>> deleteClub(@PathVariable long id) {

        ApiResponse<String> response = clubService.deleteClub(id);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/join")
    public ApiResponse<String> joinClub(@StudentId Long studentId, @RequestBody JoinClubRequest request) {

        return clubMemberService.joinClub(studentId, request.club_id());
    }

    @GetMapping("/joinedClub")
    public ApiResponse<JoinedClubResponse> getJoinedClub(@StudentId Long studentId) {

        return ApiResponse.ok(clubMemberService.getJoinedClub(studentId));
    }
}
