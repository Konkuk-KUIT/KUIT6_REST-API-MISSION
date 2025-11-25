package com.example.kuit_9week_mission;

import com.example.kuit_9week_mission.domain.auth.dto.response.ClubScrollResponse;
import com.example.kuit_9week_mission.domain.club.model.Club;
import com.example.kuit_9week_mission.domain.club.model.ClubStatus;
import com.example.kuit_9week_mission.domain.club.repository.ClubRepository;
import com.example.kuit_9week_mission.domain.club.service.ClubService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ClubServiceTest {

    @Mock
    ClubRepository clubRepository;

    @InjectMocks
    ClubService clubService;

    @Test
    @DisplayName("레포지토리에서 조회한 Club 리스트를 그대로 data에 담는다")
    void getClubs_returnsClubsFromRepository() {
        // given
        ClubStatus status = ClubStatus.ACTIVE;
        Long lastId = null;
        int size = 5;

        List<Club> clubsFromDb = List.of(
                new Club(10L, "동아리10", "설명10", status),
                new Club(9L, "동아리9", "설명9", status)
        );
        when(clubRepository.findScroll(status, lastId, size + 1))
                .thenReturn(clubsFromDb);

        // when
        ClubScrollResponse response = clubService.getClubs(status, lastId, size);

        // then
        verify(clubRepository).findScroll(status, lastId, size + 1);
        assertThat(response.data()).containsExactlyElementsOf(clubsFromDb);
    }

    @Test
    @DisplayName("결과가 size개 이하이면 hasNext=false")
    void getClubs_hasNextFalse_whenResultSizeLessOrEqualSize() {
        // given
        ClubStatus status = ClubStatus.ACTIVE;
        Long lastId = null;
        int size = 5;

        List<Club> clubsFromDb = List.of(
                new Club(3L, "동아리3", "설명3", status),
                new Club(2L, "동아리2", "설명2", status),
                new Club(1L, "동아리1", "설명1", status)
        );
        when(clubRepository.findScroll(status, lastId, size + 1))
                .thenReturn(clubsFromDb);

        // when
        ClubScrollResponse response = clubService.getClubs(status, lastId, size);

        // then
        assertThat(response.hasNext()).isFalse();
    }

    @Test
    @DisplayName("결과가 size+1개이면 hasNext=true 이고, 앞에서 size개만 반환한다")
    void getClubs_hasNextTrue_andTrimToSize() {
        // given
        ClubStatus status = ClubStatus.ACTIVE;
        Long lastId = 20L;
        int size = 5;

        List<Club> clubsFromDb = List.of(
                new Club(19L, "동아리19", "설명19", status),
                new Club(18L, "동아리18", "설명18", status),
                new Club(17L, "동아리17", "설명17", status),
                new Club(16L, "동아리16", "설명16", status),
                new Club(15L, "동아리15", "설명15", status),
                new Club(14L, "동아리14", "설명14", status) // size+1번째
        );
        when(clubRepository.findScroll(status, lastId, size + 1))
                .thenReturn(clubsFromDb);

        // when
        ClubScrollResponse response = clubService.getClubs(status, lastId, size);

        // then
        assertThat(response.hasNext()).isTrue();
        assertThat(response.data()).hasSize(size);
        assertThat(response.data())
                .extracting(Club::clubId)
                .containsExactly(19L, 18L, 17L, 16L, 15L);
    }

    @Test
    @DisplayName("lastId는 반환된 리스트의 마지막 clubId이다 (빈 경우 null)")
    void getClubs_lastIdIsLastClubId_orNullWhenEmpty() {
        // case1: 비어있지 않은 경우
        ClubStatus status = ClubStatus.ACTIVE;
        Long lastId = null;
        int size = 5;

        List<Club> clubsFromDb = List.of(
                new Club(7L, "동아리7", "설명7", status),
                new Club(6L, "동아리6", "설명6", status)
        );
        when(clubRepository.findScroll(status, lastId, size + 1))
                .thenReturn(clubsFromDb);

        ClubScrollResponse response = clubService.getClubs(status, lastId, size);
        assertThat(response.lastId()).isEqualTo(6L);

        // case2: 빈 리스트인 경우
        when(clubRepository.findScroll(status, lastId, size + 1))
                .thenReturn(List.of());

        ClubScrollResponse emptyResponse = clubService.getClubs(status, lastId, size);
        assertThat(emptyResponse.lastId()).isNull();
    }


}