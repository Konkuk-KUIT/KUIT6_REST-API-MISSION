package com.example.kuit_9week_mission.domain.club.service;

import com.example.kuit_9week_mission.domain.club.dto.response.MyClubsResponse;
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
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ClubMemberService {

    private final StudentRepository studentRepository;
    private final ClubRepository clubRepository;
    private final ClubMemberRepository clubMemberRepository;

    // TODO 5: 현재 로그인한 학생의 동아리 가입 기능 구현(토큰 필요) - POST
    public void joinClub(Long studentId, Long clubId) {
        // 학생 존재 여부 확인
        studentRepository.findById(studentId)
                .orElseThrow(() -> new CustomException(ErrorCode.NOT_FOUND, new IllegalArgumentException("해당 학생을 찾을 수 없습니다.")));
        
        // 동아리 존재 여부 및 ACTIVE 상태 확인
        if (!clubRepository.existsByIdAndStatus(clubId, ClubStatus.ACTIVE)) {
            throw new CustomException(ErrorCode.BAD_REQUEST, new IllegalArgumentException("가입할 수 없는 동아리입니다. (존재하지 않거나 비활성 상태)"));
        }
        
        // 중복 가입 확인
        if (clubMemberRepository.existsByStudentIdAndClubId(studentId, clubId)) {
            throw new CustomException(ErrorCode.BAD_REQUEST, new IllegalArgumentException("이미 가입한 동아리입니다."));
        }
        
        clubMemberRepository.joinClub(studentId, clubId);
    }

    // TODO 6: 현재 로그인한 학생이 속해있는 동아리 목록 조회(토큰 필요) - (학생의 이름 & 동아리 이름 모두 반환 => JOIN 잘 활용하기) - GET
    public MyClubsResponse getMyClubs(Long studentId) {
        // 학생 존재 여부 확인
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new CustomException(ErrorCode.NOT_FOUND, new IllegalArgumentException("해당 학생을 찾을 수 없습니다.")));
        
        List<ClubMemberRepository.ClubMemberInfo> clubMemberInfos = clubMemberRepository.findClubsByStudentId(studentId);
        
        String studentName = student.name();
        List<String> clubNames = clubMemberInfos.stream()
                .map(ClubMemberRepository.ClubMemberInfo::clubName)
                .collect(Collectors.toList());
        
        return new MyClubsResponse(studentName, clubNames);
    }
}
