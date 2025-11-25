package com.example.kuit_9week_mission;

import com.example.kuit_9week_mission.domain.club.repository.ClubRepository;
import com.example.kuit_9week_mission.domain.club.service.ClubService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class ClubDeleteTest {

    @Mock
    ClubRepository clubRepository;

    @InjectMocks
    ClubService clubService;

    @Test
    @DisplayName("동아리 삭제 시 Repository의 deleteClub이 호출된다")
    void deleteClub_callsRepository() {
        // given
        Long clubId = 1L;

        // when
        clubService.deleteClub(clubId);

        // then
        verify(clubRepository).deleteClub(clubId);
    }
}