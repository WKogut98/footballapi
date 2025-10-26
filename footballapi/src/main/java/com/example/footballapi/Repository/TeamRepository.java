package com.example.footballapi.Repository;

import com.example.footballapi.Model.Team;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TeamRepository extends JpaRepository<Team, Long>
{
    @Query("select t from Team t")
    List<Team> findAllTeams(Pageable page);

    @Query("select t from Team t where country=?1")
    List<Team> findAllTeamsByCountry(String country, Pageable page);

    List<Team> findByLeague(String league);
    //Team findById(long id);
}
