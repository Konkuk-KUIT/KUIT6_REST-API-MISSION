package com.example.kuit_9week_mission.domain.club.service;

import com.example.kuit_9week_mission.domain.club.dto.request.ClubUpdateRequest;
import com.example.kuit_9week_mission.domain.club.dto.response.ClubListResponse;
import com.example.kuit_9week_mission.domain.club.dto.response.ClubResponse;
import com.example.kuit_9week_mission.domain.club.model.Club;
import com.example.kuit_9week_mission.domain.club.repository.ClubRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClubService {

    private final ClubRepository clubRepository;

    // TODO 1: 동아리 목록 조회 기능 구현(토큰 불필요) - GET (무한 스크롤 - 각 페이지당 5개의 데이터를 보여줄 것 & status 기반 필터링)
    /**
     * 응답 DTO 구조는 아래와 같은 형태를 따를 것
     * {
     *   "isSuccess": true,
     *   "statusCode": 20000,
     *   "message": "요청에 성공했습니다",
     *   "data": {
     *       "data": [
     *           {
     *               "clubId": 4,
     *               "name": "동아리 4",
     *               "description": "동아리 4 설명"
     *           }
     *       ],
     *       "lastId": 100,
     *       "hasNext": true
     *   },
     *   "timestamp": "2025-10-24T00:37:07.469931"
     * }
     */
    public ClubListResponse getAllClubs(Long clubId, int limit, String status) {
        List<Club> clubs = clubRepository.findAll(clubId, limit, status);

        boolean hasNext = false;
        System.out.println("지금이야 "+ clubs.size());
        if (clubs.size() > limit) {
            System.out.println("지금이야 "+ clubs.size());
            hasNext = true;
            clubs.remove(limit);
        }
        Long nextCursorId = clubs.isEmpty() ? null : clubs.get(0).clubId();
        return ClubListResponse.of(clubs, nextCursorId, hasNext);
    }


    // TODO 2: 동아리 정보 수정 기능 구현(토큰 불필요) - PUT
    @Transactional
    public ClubResponse findClubById(Long clubId, ClubUpdateRequest clubUpdateRequest) {
        clubRepository.fixById(clubId, clubUpdateRequest);
        return ClubResponse.from(clubId, clubUpdateRequest.name(),clubUpdateRequest.description());
    }

    // TODO 3: 동아리 삭제 기능 구현(토큰 불필요) - DELETE
    @Transactional
    public Club deleteClubById(Long clubId) {
        Club club = clubRepository.findById(clubId);
        clubRepository.deleteById(clubId);
        return club;
    }
}
