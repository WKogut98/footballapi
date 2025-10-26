package com.example.footballapi.Repository;

import com.example.footballapi.Model.Manager;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ManagerRepository extends JpaRepository<Manager, Long>
{
    @Query("select m from Manager m")
    List<Manager> findAllManagers(Pageable page);

    @Query("select m from Manager m where country=?1")
    List<Manager> findAllManagersByCountry(String country, Pageable page);
}
