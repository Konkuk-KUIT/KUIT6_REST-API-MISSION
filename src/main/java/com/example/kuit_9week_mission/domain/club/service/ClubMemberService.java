package com.example.kuit_9week_mission.domain.club.service;

import com.example.kuit_9week_mission.domain.club.dto.MyClubResponse;
import com.example.kuit_9week_mission.domain.club.model.Club;
import com.example.kuit_9week_mission.domain.club.model.ClubStatus;
import com.example.kuit_9week_mission.domain.club.repository.ClubMemberRepository;
import com.example.kuit_9week_mission.domain.club.repository.ClubRepository;
import com.example.kuit_9week_mission.domain.student.model.Student;
import com.example.kuit_9week_mission.domain.student.repository.StudentRepository;
import com.example.kuit_9week_mission.global.common.exception.CustomException;
import com.example.kuit_9week_mission.global.common.response.ErrorCode;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClubMemberService {

    private final StudentRepository studentRepository;
    private final ClubRepository clubRepository;
    private final ClubMemberRepository clubMemberRepository;

    // TODO 5: 현재 로그인한 학생의 동아리 가입 기능 구현(토큰 필요) - POST
    @Transactional
    public void joinClub(Long studentId, Long clubId) {
        // 존재하는 동아리인지 확인
        Club club = clubRepository.findClubById(clubId)
                .orElseThrow(() -> new CustomException(ErrorCode.NOT_FOUND, new IllegalArgumentException("Club Not Found")));

        // Active인지 확인
        if (club.status() != ClubStatus.ACTIVE) {
            throw new CustomException(ErrorCode.BAD_REQUEST, new IllegalArgumentException("Club Status is Not Active"));
        }

        // 이미 가입했는지 확인
        if (clubMemberRepository.exists(studentId, clubId)) {
            throw new CustomException(ErrorCode.BAD_REQUEST, new IllegalArgumentException("Already Joined"));
        }

        // 가입
        clubMemberRepository.save(studentId, clubId);
    }

    // TODO 6: 현재 로그인한 학생이 속해있는 동아리 목록 조회(토큰 필요) - (학생의 이름 & 동아리 이름 모두 반환 => JOIN 잘 활용하기) - GET
    public MyClubResponse getMyClubs(Long studentId) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new CustomException(ErrorCode.NOT_FOUND, new IllegalArgumentException("Student Not Found")));

        List<String> clubNames = clubMemberRepository.findClubNamesByStudentId(studentId);

        return new MyClubResponse(student.name(), clubNames);
    }

}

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