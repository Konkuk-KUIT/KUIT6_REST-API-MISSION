package com.example.kuit_9week_mission;

import com.example.kuit_9week_mission.domain.auth.dto.request.ClubUpdateRequest;
import com.example.kuit_9week_mission.domain.club.repository.ClubRepository;
import com.example.kuit_9week_mission.domain.club.service.ClubService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ClubUpdateTest {

    @Mock
    ClubRepository clubRepository;

    @InjectMocks
    ClubService clubService;

    @Test
    @DisplayName("동아리 이름과 설명 수정 시 Repository의 updateClub이 호출된다")
    void updateClub_callsRepository() {
        // given
        Long clubId = 1L;
        ClubUpdateRequest request = new ClubUpdateRequest("새 이름", "새 설명");

        // update 성공(1 row 업데이트) 가정
        when(clubRepository.updateClub(clubId, request.name(), request.description()))
                .thenReturn(1);

        // when
        clubService.updateClub(clubId, request);

        // then
        verify(clubRepository).updateClub(clubId, request.name(), request.description());
    }
}