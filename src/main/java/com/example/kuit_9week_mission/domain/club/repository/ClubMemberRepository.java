package com.example.kuit_9week_mission.domain.club.repository;

import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class ClubMemberRepository {

    private final JdbcTemplate jdbc;

    // TODO 5: 동아리 가입
    public void joinClub(Long studentId, Long clubId) {
        String sql = "INSERT INTO Club_Members (join_date, student_id, club_id) VALUES (CURDATE(), ?, ?)";
        jdbc.update(sql, studentId, clubId);
    }

    // 중복 가입 확인
    public boolean existsByStudentIdAndClubId(Long studentId, Long clubId) {
        String sql = "SELECT COUNT(*) FROM Club_Members WHERE student_id = ? AND club_id = ?";
        Integer count = jdbc.queryForObject(sql, Integer.class, studentId, clubId);
        return count != null && count > 0;
    }

    // TODO 6: 내가 가입한 동아리 목록 조회 (JOIN 사용)
    public List<ClubMemberInfo> findClubsByStudentId(Long studentId) {
        String sql = "SELECT s.name AS student_name, c.name AS club_name " +
                     "FROM Club_Members cm " +
                     "INNER JOIN Students s ON cm.student_id = s.student_id " +
                     "INNER JOIN Clubs c ON cm.club_id = c.club_id " +
                     "WHERE cm.student_id = ? " +
                     "ORDER BY c.name";
        return jdbc.query(sql, (rs, rowNum) -> new ClubMemberInfo(
                rs.getString("student_name"),
                rs.getString("club_name")
        ), studentId);
    }

    public record ClubMemberInfo(
            String studentName,
            String clubName
    ) {
    }
}
