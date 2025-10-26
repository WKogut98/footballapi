package com.example.footballapi.Controller;

import com.example.footballapi.Model.Dto.TeamDto;
import com.example.footballapi.Model.Dto.TeamDtoMapper;
import com.example.footballapi.Model.Manager;
import com.example.footballapi.Model.Player;
import com.example.footballapi.Model.Team;
import com.example.footballapi.Service.ManagerService;
import com.example.footballapi.Service.PlayerService;
import com.example.footballapi.Service.TeamService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequiredArgsConstructor
public class MainController
{
    private final TeamService teamService;
    private final PlayerService playerService;
    private final ManagerService managerService;

    @GetMapping("/teams")
    public List<TeamDto> getAllTeams(@RequestParam(required=false)Integer page)
    {
        page = page!=null && page>0 ? page : 0;
        return TeamDtoMapper.mapToTeamDtos(teamService.getTeams(page));
    }

    @GetMapping("/teams/{id}")
    public Team getTeam(@PathVariable long id)
    {
        return teamService.getTeam(id);
    }

    @PostMapping("/teams")
    public Team addTeam(@RequestBody Team team)
    {
        return teamService.addTeam(team);
    }
    @PutMapping("/teams")
    public Team editTeam(@RequestBody Team team)
    {
        return teamService.editTeam(team);
    }
    @GetMapping("/players")
    public List<Player> getAllPlayers(@RequestParam(required=false)Integer page)
    {
        page = page!=null && page>0 ? page : 0;
        return playerService.getAllPlayers(page);
    }
    @GetMapping("/players/country/{country}")
    public List<Player> getAllPlayersByCountry(@PathVariable String country, @RequestParam(required=false)Integer page)
    {
        page = page!=null && page>0 ? page : 0;
        return playerService.getAllPlayersByCountry(country, page);
    }
    @GetMapping("/players/position/{position}")
    public List<Player> getAllPlayersByPosition(@PathVariable String position, @RequestParam(required=false)Integer page)
    {
        page = page!=null && page>0 ? page : 0;
        return playerService.getAllPlayersByPosition(position, page);
    }
    @GetMapping("/players/{id}")
    public Player getPlayer(@PathVariable long id)
    {
        return playerService.getPlayer(id);
    }
    @PostMapping("/players")
    public Player addPlayer(@RequestBody Player player)
    {
        return playerService.addPlayer(player);
    }
    @PutMapping("/players")
    public Player editPlayer(@RequestBody Player player)
    {
        return playerService.editPlayer(player);
    }
    @GetMapping("/managers")
    public List<Manager> getAllManagers(@RequestParam(required=false)Integer page)
    {
        page = page!=null && page>0 ? page : 0;
        return managerService.getAllManagers(page);
    }
    @GetMapping("/managers/country/{country}")
    public List<Manager> getAllManagersByCountry(@PathVariable String country, @RequestParam(required=false)Integer page)
    {
        page = page!=null && page>0 ? page : 0;
        return managerService.getAllManagersByCountry(country, page);
    }
    @PostMapping("/managers")
    public Manager addManager(@RequestBody Manager manager)
    {
        return managerService.addManager(manager);
    }
    @PutMapping("/managers")
    public Manager editManager(@RequestBody Manager manager)
    {
        return managerService.editManager(manager);
    }
}