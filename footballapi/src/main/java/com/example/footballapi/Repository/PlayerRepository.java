package com.example.footballapi.Repository;

import com.example.footballapi.Model.Player;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PlayerRepository extends JpaRepository<Player, Long>
{
    @Query("select p from Player p")
    List<Player> findAllPlayers(Pageable page);

    @Query("select p from Player p where country=?1")
    List<Player> findAllPlayersByCountry(String country, Pageable page);

    @Query("select p from Player p where position=?1")
    List<Player> findAllPlayersByPosition(String position, Pageable page);
}
