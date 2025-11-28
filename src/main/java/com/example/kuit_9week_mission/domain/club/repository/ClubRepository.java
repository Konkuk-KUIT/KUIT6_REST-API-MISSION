package com.example.kuit_9week_mission.domain.club.repository;

import com.example.kuit_9week_mission.domain.club.model.Club;
import com.example.kuit_9week_mission.domain.club.model.ClubStatus;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.PathVariable;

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

    public List<Club> findByStatus(ClubStatus status, Long lastId, int limit) {
        Object[] params;
        String sql;

        if(lastId == null){
            sql = "SELECT club_id, name, description, status " +
                    "FROM clubs WHERE status = ? ORDER BY club_id DESC LIMIT ?";
            params = new Object[]{status.name(), limit};
        } else {
            sql = "SELECT club_id, name, description, status " +
                    "FROM clubs WHERE status = ? AND club_id < ? ORDER BY club_id DESC LIMIT ?";
            params = new Object[]{status.name(), lastId, limit};
        }

        return jdbc.query(sql, MAPPER, params);
    }

    public void update(Long clubId, String name, String description) {
        String sql = "UPDATE clubs SET name = ?, description = ? WHERE club_id = ?";
        jdbc.update(sql, name, description, clubId);
    }

    public void delete(Long clubId) {
        String sql = "DELETE FROM clubs WHERE club_id = ?";
        jdbc.update(sql, clubId);
    }

}
