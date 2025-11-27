package com.example.kuit_9week_mission.domain.club.service;

import com.example.kuit_9week_mission.domain.club.dto.request.ClubCursorRequest;
import com.example.kuit_9week_mission.domain.club.dto.request.UpdateClubRequest;
import com.example.kuit_9week_mission.domain.club.dto.response.ClubCursorResponse;
import com.example.kuit_9week_mission.domain.club.dto.response.ClubResponse;
import com.example.kuit_9week_mission.domain.club.model.Club;
import com.example.kuit_9week_mission.domain.club.repository.ClubRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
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
    public ClubCursorResponse<ClubResponse> getClubs(@Valid ClubCursorRequest request) {
        //request 에는 cursor 정보와 status 정보가 담겨있음.
        List<Club> clubs = clubRepository.findClubs(request.cursor(), 5, request.status());
        boolean hasNext = false;

        if(clubs.size()>5){
            hasNext = true;
            clubs = clubs.subList(0, 5);
        }

        long lastId;

        if(clubs.isEmpty()){
            lastId = request.cursor();
        }
        else{
            lastId = clubs.get(clubs.size()-1).clubId();
        }

        List<ClubResponse> clubResponses = new ArrayList<>();
        for(Club club : clubs){
            clubResponses.add(ClubResponse.from(club));
        }

        return  new ClubCursorResponse(clubResponses,lastId,hasNext);
    }


    // TODO 2: 동아리 정보 수정 기능 구현(토큰 불필요) - PUT
    public void updateClub(Long clubId, @Valid UpdateClubRequest request) {
        clubRepository.updateClub(clubId, request.name(), request.description());

    }


    // TODO 3: 동아리 삭제 기능 구현(토큰 불필요) - DELETE

    public void deleteClub(Long clubId) {
        clubRepository.deleteClubById(clubId);
    }

}
