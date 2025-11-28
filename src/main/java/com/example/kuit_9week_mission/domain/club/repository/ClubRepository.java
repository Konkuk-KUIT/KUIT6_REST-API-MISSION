package com.example.kuit_9week_mission.domain.club.repository;

import com.example.kuit_9week_mission.domain.club.model.Club;
import com.example.kuit_9week_mission.domain.club.model.ClubStatus;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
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

    public List<Club> findAllByStatusAndCursor(ClubStatus status, Long lastId, PageRequest pageRequest) {
        String sql = "SELECT * FROM Clubs WHERE status = ? AND club_id < ? ORDER BY club_id DESC LIMIT ?";

        return jdbc.query(
                sql,
                MAPPER,
                status.name(),            // 1번째 ? : 상태 (ACTIVE/INACTIVE)
                lastId,                   // 2번째 ? : 커서 (마지막으로 본 ID)
                pageRequest.getPageSize() // 3번째 ? : 가져올 개수 (Limit)
        );
    }

    public List<Club> findAllByStatus(ClubStatus status, PageRequest pageRequest) {
        String sql = "SELECT * FROM Clubs WHERE status = ? ORDER BY club_id DESC LIMIT ?";

        return jdbc.query(
                sql,
                MAPPER,
                status.name(),            // 1번째 ? : 상태
                pageRequest.getPageSize() // 2번째 ? : 가져올 개수
        );
    }

    public int updateClub(Long clubId, String name, String description) {
        String sql = "UPDATE Clubs SET name = ?, description = ? WHERE club_id = ?";
        return jdbc.update(sql, name, description, clubId);
    }

    public int DeleteClub(Long clubId) {
        String sql = "DELETE FROM Clubs WHERE club_id = ?";
        return jdbc.update(sql, clubId);
    }
}
