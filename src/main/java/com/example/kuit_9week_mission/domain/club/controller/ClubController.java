package com.example.kuit_9week_mission.domain.club.controller;

import com.example.kuit_9week_mission.domain.club.dto.ClubListResponse;
import com.example.kuit_9week_mission.domain.club.dto.ClubRequest;
import com.example.kuit_9week_mission.domain.club.dto.MyClubResponse;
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

    @PostMapping("/{clubId}/join")
    public ApiResponse<String> joinClub(
            @StudentId Long studentId,
            @PathVariable Long clubId
            /*
            아니 도대체 studentId는 어디서 나타난거임?
            클라이언트는 헤더에 토큰만 넣었을 뿐임
            스프링의 "Argument Resolver" 라는 기능 덕분
            스프링이 요청을 가로채서 global/common/auth/StudentIdArgumentResolver.java 에게 일을 시킴
            이 resolver가 헤더의 토큰을 뜯어서 그 안에 있는 studentId를 꺼내고 저기다가 넣어줌
            * */
    ) {
        clubMemberService.joinClub(studentId, clubId);
        return ApiResponse.ok("동아리 가입 성공");
    }

    @GetMapping("/my")
    public ApiResponse<MyClubResponse> getMyClubs(
            @StudentId Long studentId
    ) {
        return ApiResponse.ok(clubMemberService.getMyClubs(studentId));
    }
}
