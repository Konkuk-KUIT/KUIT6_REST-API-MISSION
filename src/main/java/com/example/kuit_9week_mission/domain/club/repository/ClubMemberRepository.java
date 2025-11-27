package com.example.kuit_9week_mission.domain.club.repository;

import com.example.kuit_9week_mission.domain.club.dto.response.MyClubsResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
@RequiredArgsConstructor
public class ClubMemberRepository {

    private final JdbcTemplate jdbc;

    public boolean isAlreadyJoin(Long studentId, Long clubId) {
        String sql = """
                SELECT COUNT(*)
                  FROM Club_Members
                 WHERE student_id = ? AND club_id = ?
                """;
        Integer count = jdbc.queryForObject(sql, Integer.class, studentId, clubId);
        return count != null && count > 0;
    }

    public void join(Long studentId, Long clubId, LocalDateTime clubJoinTime) {
        String sql = """
                INSERT INTO Club_Members
                (student_id, club_id, club_join_time)
                VALUES (?, ?, ?)
        """;
        jdbc.update(sql, studentId, clubId, clubJoinTime);
    }

    // TODO: TODO 6을 구현하기 위해선 Club_Members 와 Clubs 테이블간의 JOIN 을 적절히 활용해야한다!



    public List<String> findClubNames(Long studentId) {
        String sql = """
                SELECT c.name
                FROM Club_Members cm
                JOIN Clubs c ON cm.club_id = c.club_id
                WHERE cm.student_id = ?
                """;
        return jdbc.queryForList(sql, String.class, studentId);
    }
}
