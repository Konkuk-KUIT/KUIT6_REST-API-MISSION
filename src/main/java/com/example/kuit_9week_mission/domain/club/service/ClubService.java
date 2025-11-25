package com.example.kuit_9week_mission.domain.club.service;

import com.example.kuit_9week_mission.domain.auth.dto.request.ClubUpdateRequest;
import com.example.kuit_9week_mission.domain.auth.dto.response.ClubScrollResponse;
import com.example.kuit_9week_mission.domain.club.model.Club;
import com.example.kuit_9week_mission.domain.club.model.ClubStatus;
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
    @Transactional(readOnly = true)
    public ClubScrollResponse getClubs(ClubStatus status, Long lastId, int size) {
        // size+1개 가져와서 hasNext 판별
        List<Club> clubs = clubRepository.findScroll(status, lastId, size + 1);

        boolean hasNext = clubs.size() > size;
        if (hasNext) {
            clubs = clubs.subList(0, size);
        }

        Long newLastId = clubs.isEmpty()
                ? null
                : clubs.get(clubs.size() - 1).clubId();

        return new ClubScrollResponse(clubs, newLastId, hasNext);
    }

    // TODO 2: 동아리 정보 수정 기능 구현(토큰 불필요) - PUT
    @Transactional
    public void updateClub(Long clubId, ClubUpdateRequest request) {
        clubRepository.updateClub(clubId, request.name(), request.description());
    }

    // TODO 3: 동아리 삭제 기능 구현(토큰 불필요) - DELETE
    @Transactional
    public void deleteClub(Long clubId) {
        clubRepository.deleteClub(clubId);
    }
}
