package com.example.kuit_9week_mission.domain.club.repository;

import com.example.kuit_9week_mission.global.common.auth.StudentId;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.time.LocalDate;
import java.util.List;

@Repository
@RequiredArgsConstructor
public class ClubMemberRepository {

    private final JdbcTemplate jdbc;

    private static final RowMapper<String> MAPPER = (ResultSet rs, int rowNum) -> rs.getString("name");

    public int joinClub(@StudentId Long studentId, Long clubId) {
        String sql = "INSERT INTO Club_Members (join_date, student_id, club_id) VALUES (?, ?, ?)";
        return jdbc.update(sql, LocalDate.now(),studentId, clubId);
    }

    // TODO: TODO 6을 구현하기 위해선 Club_Members 와 Clubs 테이블간의 JOIN 을 적절히 활용해야한다!
    public List<String> getJoinedClubByStudentId(Long studentId) {

        String sql = """
            SELECT c.name
            FROM Club_Members AS m JOIN Clubs AS c ON m.club_id = c.club_id
            WHERE m.student_id = ?;
        """;
        return jdbc.query(sql, MAPPER, studentId);
    }

}
