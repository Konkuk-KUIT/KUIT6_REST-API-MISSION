package com.example.kuit_9week_mission.domain.club.repository;

import com.example.kuit_9week_mission.domain.club.model.Club;
import com.example.kuit_9week_mission.domain.club.model.ClubStatus;
import com.example.kuit_9week_mission.domain.club.model.JoinedClubs;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class ClubMemberRepository {

    private final JdbcTemplate jdbc;

    public void join(Long studentId, Long clubId) {
        // 동아리의 상태가 active인지 확인
        String statusSql = "SELECT status FROM clubs WHERE club_id = ?";
        ClubStatus status = jdbc.queryForObject(statusSql, ClubStatus.class, clubId);
        if(!status.name().equals("ACTIVE")) {
            throw new RuntimeException("운영 중인 동아리가 아닙니다.");
        }

        // 이미 가입한 동아리인지 확인
        String duplicatedCheckSql = "SELECT COUNT(*) FROM club_members where student_id = ? and club_id = ?";
        int count = jdbc.queryForObject(duplicatedCheckSql, Integer.class, studentId, clubId);
        if(count > 0) {
            throw new RuntimeException("이미 가입한 동아리입니다.");
        }

        String enrollSql = "INSERT INTO club_members (club_id, student_id, join_date) VALUES (?, ?, NOW())";
        jdbc.update(enrollSql, clubId, studentId);
    }

    // TODO: TODO 6을 구현하기 위해선 Club_Members 와 Clubs 테이블간의 JOIN 을 적절히 활용해야한다!
    public List<String> getJoinedClubs(Long studentId) {
        String sql = "SELECT c.name FROM club_members cm JOIN clubs c ON c.club_id = cm.club_id WHERE cm.student_id = ?";
        return jdbc.queryForList(sql, String.class, studentId);
    }
}
