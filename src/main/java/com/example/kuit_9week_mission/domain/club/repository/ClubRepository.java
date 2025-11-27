package com.example.kuit_9week_mission.domain.club.repository;

import com.example.kuit_9week_mission.domain.club.model.Club;
import com.example.kuit_9week_mission.domain.club.model.ClubStatus;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.util.List;
import java.util.Optional;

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

    public List<Club> getClubs (ClubStatus status, Long cursor, int size) {
        String sql = """
            SELECT club_id, name, description, status
              FROM Clubs
             WHERE club_id <= ?
             AND status = ?
             ORDER BY club_id DESC
             LIMIT ?
            """;
        return jdbc.query(sql, MAPPER, cursor, status.name(), size + 1);
    }

    public void updateClub (Long clubId, String clubName, String description) {
        String sql = """
                UPDATE Clubs
                SET name = ?, description = ?
                WHERE club_id =?
                """;
        jdbc.update(sql, clubName, description, clubId);
    }

    public Optional<Club> findByClubId(Long clubId) {
        String sql = """
                SELECT * FROM Clubs WHERE club_id=?
                """;
        return jdbc.query(sql, MAPPER, clubId).stream().findFirst();
    }

    public void deleteClub(Long clubId) {
        String sql = """
                DELETE FROM Clubs
                WHERE club_id =?
                """;
        jdbc.update(sql, clubId);
    }
}
