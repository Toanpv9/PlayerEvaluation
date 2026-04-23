package com.example.Player_Information.repository;

import com.example.Player_Information.entity.Indexer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IndexerRepository extends JpaRepository<Indexer, Integer> {

}