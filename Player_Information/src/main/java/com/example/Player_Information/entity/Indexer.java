package com.example.Player_Information.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Entity @Table(name = "indexer") @Data
public class Indexer {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "index_id")
    private Integer indexId;
    private String name;
    private Float valueMin;
    private Float valueMax;
}