package com.example.kuit_9week_mission.domain.club.dto;

import com.example.kuit_9week_mission.domain.club.model.Club;
import lombok.Getter;

@Getter
public class ClubDto {
    private Long clubId;
    private String clubName;
    private String description;

    //Entity -> Dto 변환 생성자
    public ClubDto(Club club){
        this.clubId=club.clubId();
        this.clubName=club.name();
        this.description=club.description();
    }
}
