package com.example.footballapi.Model.Dto;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class TeamDto {
    private long id;
    private String name;
    private String city;
    private String league;
    private String country;
}