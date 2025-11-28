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

    // TODO 1: CURSOR 기반 페이징으로 동아리 목록 조회 (status 필터링)
    public List<Club> findAllByStatusWithCursor(Long lastId, ClubStatus status, int limit) {
        String sql;
        if (lastId == null) {
            // 첫 페이지
            sql = "SELECT club_id, name, description, status FROM Clubs WHERE status = ? ORDER BY club_id DESC LIMIT ?";
            return jdbc.query(sql, MAPPER, status.name(), limit + 1);
        } else {
            // 다음 페이지
            sql = "SELECT club_id, name, description, status FROM Clubs WHERE status = ? AND club_id < ? ORDER BY club_id DESC LIMIT ?";
            return jdbc.query(sql, MAPPER, status.name(), lastId, limit + 1);
        }
    }

    // TODO 2: 동아리 정보 수정
    public void updateClub(Long clubId, String name, String description) {
        String sql = "UPDATE Clubs SET name = ?, description = ? WHERE club_id = ?";
        jdbc.update(sql, name, description, clubId);
    }

    // TODO 3: 동아리 삭제
    public void deleteClub(Long clubId) {
        String sql = "DELETE FROM Clubs WHERE club_id = ?";
        jdbc.update(sql, clubId);
    }

    // 동아리 조회 (존재 여부 확인용)
    public Optional<Club> findById(Long clubId) {
        String sql = "SELECT club_id, name, description, status FROM Clubs WHERE club_id = ?";
        return jdbc.query(sql, MAPPER, clubId).stream().findFirst();
    }

    // 동아리 상태 확인용
    public boolean existsByIdAndStatus(Long clubId, ClubStatus status) {
        String sql = "SELECT COUNT(*) FROM Clubs WHERE club_id = ? AND status = ?";
        Integer count = jdbc.queryForObject(sql, Integer.class, clubId, status.name());
        return count != null && count > 0;
    }
}
