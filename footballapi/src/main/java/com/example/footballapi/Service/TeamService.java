package com.example.footballapi.Service;

import com.example.footballapi.Model.Team;
import com.example.footballapi.Repository.TeamRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TeamService
{
    private static final int PAGE_SIZE = 20;
    private final TeamRepository teamRepository;

    public List<Team> getTeams(int page)
    {
        return teamRepository.findAllTeams(PageRequest.of(page, PAGE_SIZE));
    }
    public List<Team> getTeamsByLeague(String league)
    {
        return teamRepository.findByLeague(league);
    }
    public List<Team> getTeamsByCountry(String country, int page)
    {
        return teamRepository.findAllTeamsByCountry(country, PageRequest.of(page, PAGE_SIZE));
    }
    public Team getTeam(long id)
    {
        return teamRepository.findById(id).orElseThrow();
    }

    public Team addTeam(Team team)
    {
        return teamRepository.save(team);
    }

    @Transactional
    public Team editTeam(Team team)
    {
        Team editedTeam = teamRepository.findById(team.getId()).orElseThrow();
        editedTeam.setName(team.getName());
        editedTeam.setCountry(team.getCountry());
        editedTeam.setCity(team.getCity());
        editedTeam.setLeague(team.getLeague());
        return editedTeam;
    }
}
