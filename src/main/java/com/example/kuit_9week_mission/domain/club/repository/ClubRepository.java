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

    public List<Club> findScroll(ClubStatus status, Long lastId, int size) {
        String sql = """
            SELECT club_id, name, description, status
            FROM club
            WHERE status = ?
              AND (? IS NULL OR club_id < ?)
            ORDER BY club_id DESC
            LIMIT ?
        """;

        return jdbc.query(
                sql,
                MAPPER,
                status.name(),
                lastId, lastId,
                size
        );
    }

    public int updateClub(Long clubId, String name, String description) {
        String sql = """
        UPDATE club
        SET name = ?, description = ?
        WHERE club_id = ?
    """;

        return jdbc.update(sql, name, description, clubId);
    }

    public void deleteClub(Long clubId) {
        String sql = """
        DELETE FROM club
        WHERE club_id = ?
        """;

        jdbc.update(sql, clubId);
    }

    public boolean existsActiveById(Long clubId) {
        String sql = """
            SELECT COUNT(*)
            FROM club
            WHERE club_id = ? AND status = 'ACTIVE'
            """;

        Integer count = jdbc.queryForObject(sql, Integer.class, clubId);
        return count != null && count > 0;
    }



}
