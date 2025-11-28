package com.example.kuit_9week_mission.domain.club.service;

import com.example.kuit_9week_mission.domain.club.dto.ClubListResponse;
import com.example.kuit_9week_mission.domain.club.dto.ClubRequest;
import com.example.kuit_9week_mission.domain.club.dto.ClubResponse;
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

    // 1: 동아리 목록 조회 기능 구현(토큰 불필요) - GET (무한 스크롤 - 각 페이지당 5개의 데이터를 보여줄 것 & status 기반 필터링)
    public ClubListResponse getClubs(Long lastId, ClubStatus status) {
        int size = 5;
        List<Club> clubs = clubRepository.findClubs(lastId, status, size + 1); // 하나 더 조회해서 다음 페이지 존재 여부 파악

        boolean hasNext = false;
        if (clubs.size() > size) {
            hasNext = true;
            clubs.remove(size); // 확인만 하고 제거
        }

        List<ClubResponse> clubResponses = clubs.stream()
                .map(ClubResponse::from)
                .toList();

        // 4. 마지막 데이터의 ID 추출 (데이터가 없으면 null)
        Long nextLastId = clubs.isEmpty() ? null : clubs.get(clubs.size() - 1).clubId();

        return new ClubListResponse(clubResponses, nextLastId, hasNext);
    }

    // 2: 동아리 정보 수정 기능 구현(토큰 불필요) - PUT
    @Transactional // 이 어노테이션은 "All or Nothing"을 보장해줌
    public void modifyClub(Long clubId, ClubRequest request) {
        clubRepository.update(clubId, request.name(), request.description());
    }

    // 3: 동아리 삭제 기능 구현(토큰 불필요) - DELETE
    @Transactional
    public void deleteClub(Long clubId) {
        clubRepository.delete(clubId);
    }
}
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