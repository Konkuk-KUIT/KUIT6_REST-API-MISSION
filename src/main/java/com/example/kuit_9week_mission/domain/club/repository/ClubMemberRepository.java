package com.example.kuit_9week_mission.domain.club.repository;

import com.example.kuit_9week_mission.domain.club.model.Club;
import com.example.kuit_9week_mission.domain.club.model.ClubStatus;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class ClubMemberRepository {

    private final JdbcTemplate jdbc;

    public boolean isDuplicate(Long studentId, Long clubId) {
        String sql = """
                SELECT COUNT(*) FROM Club_Members
                WHERE student_id = ? AND club_id = ?
                """;
        Integer count = jdbc.queryForObject(sql, Integer.class, studentId, clubId);
        return count != null && count > 0;
    }

    public void save(Long studentId, Long clubId) {
        String sql = """
                INSERT INTO Club_Members (join_date, student_id, club_id)
                VALUES (?, ?, ?)
                """;
        jdbc.update(sql, LocalDateTime.now(), studentId, clubId);
    }


    // TODO: TODO 6을 구현하기 위해선 Club_Members 와 Clubs 테이블간의 JOIN 을 적절히 활용해야한다!
    private static final RowMapper<Club> MAPPER = (ResultSet rs, int rowNum) -> new Club(
            rs.getLong("club_id"),
            rs.getString("name"),
            rs.getString("description"),
            ClubStatus.valueOf(rs.getString("status"))
    );
    public List<Club> findById(Long studentId) {
        String sql = """
                SELECT * FROM Club_Members
                JOIN Clubs ON Club_Members.club_id = Clubs.club_id
                WHERE student_id = ?
                GROUP BY Club_Members.student_id
                """;
        List<Club> clubList = jdbc.query(sql,MAPPER, studentId);
        return clubList;
    }

}
