package com.example.kuit_9week_mission.domain.club.repository;

import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class ClubMemberRepository {

    private final JdbcTemplate jdbc;

    public boolean existsByClubIdAndStudentId(Long clubId, Long studentId) {
        String sql = """
            SELECT COUNT(*)
            FROM club_member
            WHERE club_id = ? AND student_id = ?
            """;

        Integer count = jdbc.queryForObject(sql, Integer.class, clubId, studentId);
        return count != null && count > 0;
    }

    public void insert(Long clubId, Long studentId) {
        String sql = """
            INSERT INTO club_member (club_id, student_id)
            VALUES (?, ?)
            """;

        jdbc.update(sql, clubId, studentId);
    }

    // TODO: TODO 6을 구현하기 위해선 Club_Members 와 Clubs 테이블간의 JOIN 을 적절히 활용해야한다!
    public List<String> findClubNamesByStudentId(Long studentId) {
        String sql = """
            SELECT c.name
            FROM club_member cm
            JOIN club c ON cm.club_id = c.club_id
            WHERE cm.student_id = ?
            """;

        return jdbc.query(
                sql,
                (rs, rowNum) -> rs.getString("name"),
                studentId
        );
    }

}
