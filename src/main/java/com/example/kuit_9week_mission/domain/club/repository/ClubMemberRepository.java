package com.example.kuit_9week_mission.domain.club.repository;

import com.example.kuit_9week_mission.domain.club.dto.response.ClubMemberResponse;
import com.example.kuit_9week_mission.domain.club.model.ClubMember;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class ClubMemberRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<ClubMember> MEMBER_MAPPER = (rs, rowNum) -> new ClubMember(
            rs.getLong("club_member_id"),
            rs.getTimestamp("join_date").toLocalDateTime(),
            rs.getLong("student_id"),
            rs.getLong("club_id")
    );
    //Todo: 로그인한 학생 = 가입한 동아리 이미있음?

    public Optional<ClubMember> findByIds(Long studentId, Long clubId) {
        String sql = "select * from Club_Members where student_id = ? AND club_id = ?";
        return jdbc.query(sql, MEMBER_MAPPER, studentId, clubId).stream().findFirst();
    }


    //Todo: 로그인한 학생이 동아리에 가입하기
    public void addMemberById(Long clubId, Long studentId) {
        String sql = "INSERT INTO Club_Members (club_id, student_id, join_date) VALUES (?, ?, NOW())";
        jdbc.update(sql, clubId, studentId);
    }


    // TODO: TODO 6을 구현하기 위해선 Club_Members 와 Clubs 테이블간의 JOIN 을 적절히 활용해야한다!
    public List<String> findAllByStudentId(Long studentId){
        String sql = "select C.name from Club_Members CM JOIN Clubs C where CM.student_id = ? AND CM.club_id = C.club_id";
        return jdbc.query(sql, (rs, rowNum) -> rs.getString("name"), studentId);
    }

}
