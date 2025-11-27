package com.example.kuit_9week_mission.domain.club.service;

import com.example.kuit_9week_mission.domain.club.dto.response.ClubListResponse;
import com.example.kuit_9week_mission.domain.club.model.Club;
import com.example.kuit_9week_mission.domain.club.repository.ClubRepository;
import com.example.kuit_9week_mission.global.common.exception.CustomException;
import com.example.kuit_9week_mission.global.common.response.ApiResponse;
import com.example.kuit_9week_mission.global.common.response.ErrorCode;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClubService {

    private final ClubRepository clubRepository;
    private static final int PAGESIZE = 5;



    // TODO 1: 동아리 목록 조회 기능 구현(토큰 불필요) - GET (무한 스크롤 - 각 페이지당 5개의 데이터를 보여줄 것 & status 기반 필터링)
    public ApiResponse<ClubListResponse> getClubList(String status, int currentCursor) {

        List<Club> clubListWithNext = clubRepository.getClubList(status, currentCursor, PAGESIZE+1);

        boolean hasNext = clubListWithNext.size() > PAGESIZE;

        List<Club> clubList = hasNext
                ? clubListWithNext.subList(0, PAGESIZE)
                : clubListWithNext;

        long lastId = -1;
        if(!clubList.isEmpty()) {
            lastId = clubList.get(clubList.size()-1).clubId();
        }

        ClubListResponse clubListResponse = new ClubListResponse(
                clubList,
                lastId,
                hasNext
        );

        return ApiResponse.ok(clubListResponse);
    }

    // TODO 2: 동아리 정보 수정 기능 구현(토큰 불필요) - PUT
    public ApiResponse<String> putClub(long id, String name, String description) {

        int updateResult = clubRepository.updateClub(id, name, description);

        if(updateResult == 0 || updateResult > 1) {
            throw new CustomException(ErrorCode.BAD_REQUEST);
        }

        return ApiResponse.ok("동아리 정보가 성공적으로 갱신되었습니다.");
    }

    // TODO 3: 동아리 삭제 기능 구현(토큰 불필요) - DELETE
    public ApiResponse<String> deleteClub(long id) {

        int deleteResult = clubRepository.deleteClub(id);
        if(deleteResult == 0) {
            throw new CustomException(ErrorCode.BAD_REQUEST);
        }

        return ApiResponse.ok("동아리 삭제가 완료되었습니다.");
    }
}
