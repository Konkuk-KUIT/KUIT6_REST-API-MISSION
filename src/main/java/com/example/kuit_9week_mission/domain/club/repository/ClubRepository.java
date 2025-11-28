package com.example.kuit_9week_mission.domain.club.repository;

import com.example.kuit_9week_mission.domain.club.model.Club;
import com.example.kuit_9week_mission.domain.club.model.ClubStatus;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.util.List;

@Repository
@RequiredArgsConstructor
public class ClubRepository {

    private final JdbcTemplate jdbc;

    private static final RowMapper<Club> MAPPER = (ResultSet rs, int rowNum) -> new Club(
            rs.getLong("club_id"),
            rs.getString("name"),
            rs.getString("description"),
            ClubStatus.valueOf(rs.getString("status"))
    );

    public List<Club> findClubs(Long lastId, ClubStatus status, int limit) {
        // 첫 페이지 조회의 경우
        if (lastId == null) {
            String sql = "SELECT * FROM Clubs WHERE status = ? ORDER BY club_id DESC LIMIT ?";
            return jdbc.query(sql, MAPPER, status.name(), limit);
        }

        String sql = "SELECT * FROM Clubs WHERE status = ? AND club_id < ? ORDER BY club_id DESC LIMIT ?";
        return jdbc.query(sql, MAPPER, status.name(), lastId, limit);
    }

    public void update(Long clubId,String name, String description) {
        String sql = "UPDATE Clubs SET name = ?, description = ? WHERE club_id = ?";
        jdbc.update(sql, name, description, clubId);
    }

    public void delete(Long clubId) {
        String sql = "DELETE FROM Clubs WHERE club_id = ?";
        jdbc.update(sql, clubId);
    }
}
