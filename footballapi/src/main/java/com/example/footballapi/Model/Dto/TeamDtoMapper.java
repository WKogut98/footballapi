package com.example.footballapi.Model.Dto;

import com.example.footballapi.Model.Team;

import java.util.List;
import java.util.stream.Collectors;

public class TeamDtoMapper {
    private TeamDtoMapper(){}

    public static List<TeamDto> mapToTeamDtos(List<Team> teams)
    {
        return teams.stream()
                .map(team -> mapToTeamDto(team))
                .collect(Collectors.toList());
    }

    private static TeamDto mapToTeamDto(Team team)
    {
        return TeamDto.builder()
                .id(team.getId())
                .name(team.getName())
                .league(team.getLeague())
                .country(team.getCountry())
                .city(team.getCity())
                .build();
    }
}
