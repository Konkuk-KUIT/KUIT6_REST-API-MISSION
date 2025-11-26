package com.example.kuit_9week_mission.domain.club.service;

import com.example.kuit_9week_mission.domain.club.dto.response.ClubMemberListResponse;
import com.example.kuit_9week_mission.domain.club.dto.response.ClubMemberResponse;
import com.example.kuit_9week_mission.domain.club.model.Club;
import com.example.kuit_9week_mission.domain.club.model.ClubMember;
import com.example.kuit_9week_mission.domain.club.model.ClubStatus;
import com.example.kuit_9week_mission.domain.club.repository.ClubMemberRepository;
import com.example.kuit_9week_mission.domain.club.repository.ClubRepository;
import com.example.kuit_9week_mission.domain.student.model.Student;
import com.example.kuit_9week_mission.domain.student.repository.StudentRepository;
import com.example.kuit_9week_mission.global.common.exception.CustomException;
import com.example.kuit_9week_mission.global.common.response.ErrorCode;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClubMemberService {

    private final StudentRepository studentRepository;
    private final ClubRepository clubRepository;
    private final ClubMemberRepository clubMemberRepository;

    // TODO 5: 현재 로그인한 학생의 동아리 가입 기능 구현(토큰 필요) - POST

    public ClubMemberResponse addMemberById(Long clubId, Long studentId) {
        Club club = clubRepository.findById(clubId);
        System.out.println(club);
        if(club==null){//클럽이 있는지
                throw new CustomException(ErrorCode.INTERNAL_ERROR);
        }
        if(club.status() != ClubStatus.ACTIVE){//클럽이 ACTIVE가 아닌지
            throw new CustomException(ErrorCode.FORBIDDEN);
        }
        clubMemberRepository.findByIds(studentId, clubId)
                .ifPresent( member->{
                    throw new CustomException(ErrorCode.DUPLICATE_RESOURCE);
                });
        clubMemberRepository.addMemberById(clubId, studentId);
        ClubMember clubMember = clubMemberRepository.findByIds(studentId, clubId)
                .orElseThrow(() -> new CustomException(ErrorCode.NOT_FOUND));
        return ClubMemberResponse.from(clubMember);
    }
    // TODO 6: 현재 로그인한 학생이 속해있는 동아리 목록 조회(토큰 필요) - (학생의 이름 & 동아리 이름 모두 반환 => JOIN 잘 활용하기) - GET
    /*
     * 응답 DTO 구조는 반드시 아래 형태를 따를 것
     * {
     *   "isSuccess": true,
     *   "statusCode": 20000,
     *   "message": "요청에 성공했습니다",
     *   "data": {
     *       "studentName": "멤버1",
     *       "clubNames": ["동아리 3", "동아리 7", "동아리 10"]
     *   },
     *   "timestamp": "2025-10-24T00:37:07.469931"
     * }
     */
    public ClubMemberListResponse getMemberById(Long studentId) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new CustomException(ErrorCode.NOT_FOUND));
        List<String> clubMembers = clubMemberRepository.findAllByStudentId(studentId);
        return ClubMemberListResponse.of(student.name(),clubMembers);
    }



}
