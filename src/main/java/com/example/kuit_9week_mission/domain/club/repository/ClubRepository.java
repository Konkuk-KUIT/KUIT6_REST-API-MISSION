package com.example.kuit_9week_mission.domain.club.repository;

import com.example.kuit_9week_mission.domain.club.model.Club;
import com.example.kuit_9week_mission.domain.club.model.ClubStatus;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.EmptyResultDataAccessException;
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

    // 클럽 목록 조회
    public List<Club> findClubs(Long lastId, ClubStatus status, int limit) {
        // 첫 페이지 조회의 경우
        if (lastId == null) {
            String sql = "SELECT * FROM Clubs WHERE status = ? ORDER BY club_id DESC LIMIT ?";
            return jdbc.query(sql, MAPPER, status.name(), limit);
        }

        String sql = "SELECT * FROM Clubs WHERE status = ? AND club_id < ? ORDER BY club_id DESC LIMIT ?";
        return jdbc.query(sql, MAPPER, status.name(), lastId, limit);
    }

    // 클럽 조회
    public Optional<Club> findClubById(Long clubId) {
        String sql = "SELECT * FROM Clubs WHERE club_id = ?";

        try {
            return Optional.ofNullable(jdbc.queryForObject(sql, MAPPER, clubId));
            //queryForObject는 DB에서 조회된 데이터가 딱 1줄이어야만 함 0또는 2줄 이상이면 에러 던짐
        } catch (EmptyResultDataAccessException e) {
            return Optional.empty();
        }
    }

    // 클럽 업데이트
    public void update(Long clubId, String name, String description) {
        String sql = "UPDATE Clubs SET name = ?, description = ? WHERE club_id = ?";
        jdbc.update(sql, name, description, clubId);
    }

    // 클럽 삭제
    public void delete(Long clubId) {
        String sql = "DELETE FROM Clubs WHERE club_id = ?";
        jdbc.update(sql, clubId);
    }


}
