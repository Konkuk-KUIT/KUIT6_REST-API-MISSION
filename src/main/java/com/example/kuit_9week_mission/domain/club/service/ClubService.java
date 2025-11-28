package com.example.kuit_9week_mission.domain.club.service;

import com.example.kuit_9week_mission.domain.club.dto.request.UpdateClubRequest;
import com.example.kuit_9week_mission.domain.club.dto.response.ClubItemResponse;
import com.example.kuit_9week_mission.domain.club.dto.response.ClubListResponse;
import com.example.kuit_9week_mission.domain.club.model.Club;
import com.example.kuit_9week_mission.domain.club.model.ClubStatus;
import com.example.kuit_9week_mission.domain.club.repository.ClubRepository;
import com.example.kuit_9week_mission.global.common.exception.CustomException;
import com.example.kuit_9week_mission.global.common.response.ErrorCode;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ClubService {

    private final ClubRepository clubRepository;
    private static final int PAGE_SIZE = 5;

    // TODO 1: 동아리 목록 조회 기능 구현(토큰 불필요) - GET (무한 스크롤 - 각 페이지당 5개의 데이터를 보여줄 것 & status 기반 필터링)
    public ClubListResponse getClubs(Long lastId, ClubStatus status) {
        List<Club> clubs = clubRepository.findAllByStatusWithCursor(lastId, status, PAGE_SIZE);
        
        boolean hasNext = clubs.size() > PAGE_SIZE;
        List<Club> resultClubs = hasNext ? clubs.subList(0, PAGE_SIZE) : clubs;
        
        List<ClubItemResponse> clubItems = resultClubs.stream()
                .map(club -> new ClubItemResponse(
                        club.clubId(),
                        club.name(),
                        club.description()
                ))
                .collect(Collectors.toList());
        
        Long newLastId = resultClubs.isEmpty() ? null : resultClubs.get(resultClubs.size() - 1).clubId();
        
        return new ClubListResponse(clubItems, newLastId, hasNext);
    }

    // TODO 2: 동아리 정보 수정 기능 구현(토큰 불필요) - PUT
    public void updateClub(Long clubId, UpdateClubRequest request) {
        // 동아리 존재 여부 확인
        clubRepository.findById(clubId)
                .orElseThrow(() -> new CustomException(ErrorCode.NOT_FOUND, new IllegalArgumentException("해당 동아리를 찾을 수 없습니다.")));
        
        clubRepository.updateClub(clubId, request.name(), request.description());
    }

    // TODO 3: 동아리 삭제 기능 구현(토큰 불필요) - DELETE
    public void deleteClub(Long clubId) {
        // 동아리 존재 여부 확인
        clubRepository.findById(clubId)
                .orElseThrow(() -> new CustomException(ErrorCode.NOT_FOUND, new IllegalArgumentException("해당 동아리를 찾을 수 없습니다.")));
        
        clubRepository.deleteClub(clubId);
    }
}
