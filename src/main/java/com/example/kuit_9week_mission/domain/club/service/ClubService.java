package com.example.kuit_9week_mission.domain.club.service;

import com.example.kuit_9week_mission.domain.club.dto.response.ClubInfoResponse;
import com.example.kuit_9week_mission.domain.club.dto.response.ClubListResponse;
import com.example.kuit_9week_mission.domain.club.model.Club;
import com.example.kuit_9week_mission.domain.club.model.ClubStatus;
import com.example.kuit_9week_mission.domain.club.repository.ClubRepository;
import com.example.kuit_9week_mission.global.common.exception.CustomException;
import com.example.kuit_9week_mission.global.common.response.ErrorCode;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClubService {

    private final ClubRepository clubRepository;

    // TODO 1: 동아리 목록 조회 기능 구현(토큰 불필요) - GET (무한 스크롤 - 각 페이지당 5개의 데이터를 보여줄 것 & status 기반 필터링)

    /**
     * 응답 DTO 구조는 아래와 같은 형태를 따를 것
     * {
     * "isSuccess": true,
     * "statusCode": 20000,
     * "message": "요청에 성공했습니다",
     * "data": {
     * "data": [
     * {
     * "clubId": 4,
     * "name": "동아리 4",
     * "description": "동아리 4 설명"
     * }
     * ],
     * "lastId": 100,
     * "hasNext": true
     * },
     * "timestamp": "2025-10-24T00:37:07.469931"
     * }
     */
    private static int PAGE_SIZE = 5;
    public ClubListResponse<ClubInfoResponse> getClubs(ClubStatus status, long cursor) {
        List<Club> clubList = clubRepository.getClubs(status, cursor, PAGE_SIZE);
        boolean hasNext = clubList.size() > PAGE_SIZE;
        if (hasNext) {
            clubList = clubList.subList(0, PAGE_SIZE);
        }
        List<ClubInfoResponse> data = clubList.stream().map(ClubInfoResponse::from).toList();
        long lastId = clubList.isEmpty() ? cursor : clubList.get(clubList.size() - 1).clubId();

        return new ClubListResponse<>(data, lastId, hasNext);
    }

    // TODO 2: 동아리 정보 수정 기능 구현(토큰 불필요) - PUT
    public ClubInfoResponse update(Long clubId, String clubName, String description) {
        clubRepository.updateClub(clubId, clubName, description);
        return new ClubInfoResponse(clubId, clubName, description);
    }

    // TODO 3: 동아리 삭제 기능 구현(토큰 불필요) - DELETE
    public ClubInfoResponse delete(Long clubId) {
        Club deletedClub = clubRepository.findByClubId(clubId)
                .orElseThrow(() -> new CustomException(ErrorCode.NOT_FOUND, new IllegalArgumentException("해당하는 동아리가 없습니다")));
        clubRepository.deleteClub(clubId);
        return new ClubInfoResponse(clubId, deletedClub.name(), deletedClub.description());
    }
}
