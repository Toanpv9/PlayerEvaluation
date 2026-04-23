package com.example.Player_Information.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "player")
@Data
public class Player {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "player_id")
    private Integer playerId;
    private String name;
    @Column(name = "full_name")
    private String fullName;
    private String age;
    @ManyToOne @JoinColumn(name = "index_id")
    private Indexer indexer;
}