package com.example.footballapi.Model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Entity
@Getter
@Setter
public class Team
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String name;
    private String city;
    private String league;
    private String country;

    @OneToMany(cascade = CascadeType.REMOVE)
    @JoinColumn(name = "teamId", updatable = false, insertable = false)
    private List<Player> player;

    @OneToOne(mappedBy = "team", cascade = CascadeType.REMOVE)
    @JsonManagedReference
    private Manager manager;
}