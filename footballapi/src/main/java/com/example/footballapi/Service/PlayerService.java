package com.example.footballapi.Service;

import com.example.footballapi.Model.Player;
import com.example.footballapi.Repository.PlayerRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PlayerService
{
    private static final int PAGE_SIZE = 50;
    private final PlayerRepository playerRepository;

    public List<Player> getAllPlayers(int page)
    {
        return playerRepository.findAllPlayers(PageRequest.of(page, PAGE_SIZE));
    }

    public List<Player> getAllPlayersByCountry(String country, int page)
    {
        return playerRepository.findAllPlayersByCountry(country, PageRequest.of(page, PAGE_SIZE));
    }

    public List<Player> getAllPlayersByPosition(String position, int page)
    {
        return playerRepository.findAllPlayersByPosition(position, PageRequest.of(page, PAGE_SIZE));
    }

    public Player getPlayer(long id)
    {
        return playerRepository.findById(id).orElseThrow();
    }

    public Player addPlayer(Player player)
    {
        return playerRepository.save(player);
    }

    @Transactional
    public Player editPlayer(Player player)
    {
        Player editedPlayer = playerRepository.findById(player.getId()).orElseThrow();
        editedPlayer.setName(player.getName());
        editedPlayer.setSurname(player.getSurname());
        editedPlayer.setBirthday(player.getBirthday());
        editedPlayer.setCountry(player.getCountry());
        editedPlayer.setNickname(player.getNickname());
        editedPlayer.setPosition(player.getPosition());
        editedPlayer.setJerseyNumber(player.getJerseyNumber());
        editedPlayer.setHeight(player.getHeight());
        editedPlayer.setWeight(player.getWeight());
        editedPlayer.setTeamId(player.getTeamId());
        return editedPlayer;
    }
}
