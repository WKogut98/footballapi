package com.example.footballapi.Model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Entity
@Getter
@Setter
public class Manager
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String name;
    private String surname;
    private String nickname;
    private Date birthday;
    @Column(name = "team_id")
    private Long teamId;
    private String country;

    @OneToOne
    @JoinColumn(name = "team_id", insertable = false, updatable = false)
    @JsonBackReference
    private Team team;
}
