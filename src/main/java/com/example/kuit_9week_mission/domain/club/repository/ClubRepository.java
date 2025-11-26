package com.example.kuit_9week_mission.domain.club.repository;

import com.example.kuit_9week_mission.domain.club.dto.request.ClubUpdateRequest;
import com.example.kuit_9week_mission.domain.club.dto.response.ClubResponse;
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

    public List<Club> findAll(Long clubId, int limit, String status) {
        StringBuilder sql = new StringBuilder("SELECT * FROM Clubs");

        if(clubId != null) {
            sql.append(" WHERE club_id < ? AND status = ?");
            sql.append(" ORDER BY club_id DESC LIMIT ?");
            return jdbc.query(sql.toString(), MAPPER, clubId, status, limit + 1);
        } else {
            sql.append(" WHERE status = ?");
            sql.append(" ORDER BY club_id DESC LIMIT ?");
            return jdbc.query(sql.toString(), MAPPER, status, limit + 1);
        }
    }

    public void fixById(Long clubId, ClubUpdateRequest clubUpdateRequest) {
        String sql = "UPDATE Clubs SET name = ?, description = ? WHERE club_id = ?";
        jdbc.update(sql,clubUpdateRequest.name(), clubUpdateRequest.description(), clubId);
    }

    public Club findById(Long clubId) {
        String sql = "SELECT * FROM Clubs WHERE club_id = ?";
        return jdbc.queryForObject(sql, MAPPER, clubId);
    }

    public void deleteById(Long clubId) {
        String sql = "DELETE FROM Clubs WHERE club_id = ?";
        jdbc.update(sql, clubId);
    }

}
