package com.example.kuit_9week_mission.domain.club.service;

import com.example.kuit_9week_mission.domain.club.dto.ClubDto;
import com.example.kuit_9week_mission.domain.club.dto.ClubListResponse;
import com.example.kuit_9week_mission.domain.club.dto.ClubUpdateRequest;
import com.example.kuit_9week_mission.domain.club.model.Club;
import com.example.kuit_9week_mission.domain.club.model.ClubStatus;
import com.example.kuit_9week_mission.domain.club.repository.ClubRepository;
import com.example.kuit_9week_mission.global.common.exception.CustomException;
import com.example.kuit_9week_mission.global.common.response.ErrorCode;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ClubService {

    private final ClubRepository clubRepository;
    private static final int SIZE=5;
    // TODO 1: 동아리 목록 조회 기능 구현(토큰 불필요) - GET (무한 스크롤 - 각 페이지당 5개의 데이터를 보여줄 것 & status 기반 필터링)
    public ClubListResponse getClubList(Long lastId, ClubStatus status){
        //1. 요청한 사이즈보다 1개 .더 가져오기 (Next page check)
        PageRequest pageRequest = PageRequest.of(0, SIZE+1);
        //2. DB조회
        List<Club> clubs;
        if(lastId==null){
            //커서가 없으면 가장 최신 게시물 조회
            clubs = clubRepository.findAllByStatus(status,pageRequest);
        }else{
            //커서가 있으면 커서보다 작은 게시물 죄회
            clubs=clubRepository.findAllByStatusAndCursor(status,lastId,pageRequest);
        }
        boolean hasNext=false;
        if(clubs.size()>SIZE){
            hasNext=true;
            clubs.remove(SIZE);
        }

        //4.Entity ->DTO변환
        List<ClubDto> clubDtos =clubs.stream()
                .map(ClubDto::new)
                .collect(Collectors.toList());

        //5. 다음 커서(lastId) 계산
        Long nextCursor = clubDtos.isEmpty()?null:clubDtos.get(clubDtos.size()-1).getClubId();

        //6.응답 객체 생성 및 반환
        return new ClubListResponse(clubDtos,nextCursor,hasNext);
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

    // TODO 2: 동아리 정보 수정 기능 구현(토큰 불필요) - PUT
    @Transactional
    public void modifyClub(Long clubId, ClubUpdateRequest request){
        int Rows= clubRepository.updateClub(clubId, request.getClubName(), request.getDescription());

        if(Rows<=0){
            throw new CustomException(ErrorCode.NOT_FOUND);
        }
    }
    // TODO 3: 동아리 삭제 기능 구현(토큰 불필요) - DELETE
    @Transactional
    public void deleteClub(Long clubId) {
        int delete= clubRepository.DeleteClub(clubId);
        // TODO JPA에서는 먼저 check 하고 돌리기
        if(delete<=0){
            throw new CustomException(ErrorCode.NOT_FOUND);
        }
    }




}
