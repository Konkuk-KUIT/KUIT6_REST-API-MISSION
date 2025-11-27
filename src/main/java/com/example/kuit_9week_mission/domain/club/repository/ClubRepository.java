package com.example.kuit_9week_mission.domain.club.repository;

import com.example.kuit_9week_mission.domain.club.model.Club;
import com.example.kuit_9week_mission.domain.club.model.ClubStatus;
import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.sql.ResultSet;
import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class ClubRepository {

    private final JdbcTemplate jdbc;

    //정확한 역할?
    private static final RowMapper<Club> MAPPER = (ResultSet rs, int rowNum) -> new Club(
            rs.getLong("club_id"),
            rs.getString("name"),
            rs.getString("description"),
            ClubStatus.valueOf(rs.getString("status"))
    );

    public List<Club> findClubs(Long cursor, int limit, ClubStatus status) {
        String sql = """
            SELECT club_id, name, description, status
             FROM Clubs
             WHERE club_id < ?
             AND status = ?
             ORDER BY club_id DESC
             LIMIT ?
            """;
        return jdbc.query(sql, MAPPER, cursor, status.name(), limit+1);
    }


   @Transactional
    public void updateClub(Long clubId, String name, String description) {
        String  sql = """
            UPDATE Clubs
            SET name = ?, description = ?
            WHERE club_id = ?
        """;
        jdbc.update(sql, name, description, clubId);
    }

    public void deleteClubById(Long clubId) {
        jdbc.update("DELETE FROM Clubs WHERE club_id = ?", clubId);
    }

    public Optional<Club> findById(Long clubId) {
        String  sql = """
            SELECT club_id, name, description, status
            FROM Clubs
            WHERE club_id = ?
        """;
        return jdbc.query(sql, MAPPER, clubId).stream().findFirst();
    }
}
