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

    public Optional<Club> findById(Long clubId) {
        String sql = "SELECT * FROM Clubs WHERE club_id = ?";
        return jdbc.query(sql, MAPPER, clubId).stream().findFirst();
    }

    public List<Club> getClubList(String status, int currentCursor, int pageSize) {

        return jdbc.query(
                "SELECT club_id, name, description, status FROM Clubs WHERE status = ? AND club_id > ? ORDER BY club_id ASC LIMIT ?",
                MAPPER,
                status,
                currentCursor,
                pageSize
        );
    }

    public int updateClub(Long id, String name, String description) {

        return jdbc.update(
                "UPDATE Clubs SET name = ?, description = ? WHERE club_id = ?",
                name,
                description,
                id
        );
    }

    public int deleteClub(Long id) {

        return jdbc.update(
                "DELETE FROM Clubs WHERE club_id = ?",
                id);
    }
}
