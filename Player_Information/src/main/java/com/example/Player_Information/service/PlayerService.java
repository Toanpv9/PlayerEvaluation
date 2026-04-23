package com.example.Player_Information.service;

import com.example.Player_Information.dto.PlayerDTO;
import com.example.Player_Information.entity.Indexer;
import com.example.Player_Information.entity.Player;
import com.example.Player_Information.entity.PlayerIndex;
import com.example.Player_Information.repository.IndexerRepository;
import com.example.Player_Information.repository.PlayerIndexRepository;
import com.example.Player_Information.repository.PlayerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class PlayerService {

    @Autowired
    private PlayerRepository playerRepo;

    @Autowired
    private PlayerIndexRepository piRepo;

    @Autowired
    private IndexerRepository indexerRepo;


    public List<PlayerIndex> getAllEvaluations() {
        return piRepo.findAll();
    }


    @Transactional
    public void saveOrUpdate(PlayerDTO dto) {

        Player player = playerRepo.findByName(dto.getName()).orElseGet(() -> {
            Player p = new Player();
            p.setName(dto.getName());
            return p;
        });


        player.setFullName(dto.getFullName());
        player.setAge(String.valueOf(dto.getAge()));


        Indexer indexer = indexerRepo.findById(dto.getIndexId())
                .orElseThrow(() -> new RuntimeException("Chỉ số không tồn tại"));
        player.setIndexer(indexer);


        player = playerRepo.save(player);


        PlayerIndex pi;
        if (dto.getId() != null) {

            pi = piRepo.findById(dto.getId()).orElse(new PlayerIndex());
        } else {

            pi = new PlayerIndex();
        }


        if (dto.getValue() < indexer.getValueMin() || dto.getValue() > indexer.getValueMax()) {
            throw new IllegalArgumentException("Giá trị " + dto.getValue() + " nằm ngoài phạm vi cho phép của " + indexer.getName());
        }

        pi.setPlayer(player);
        pi.setIndexer(indexer);
        pi.setValue(dto.getValue());

        piRepo.save(pi);
    }


    public PlayerDTO getById(Integer id) {
        PlayerIndex pi = piRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy bản ghi đánh giá"));

        PlayerDTO dto = new PlayerDTO();
        dto.setId(pi.getId());
        dto.setName(pi.getPlayer().getName());
        dto.setFullName(pi.getPlayer().getFullName());


        try {
            dto.setAge(Integer.parseInt(pi.getPlayer().getAge()));
        } catch (NumberFormatException e) {
            dto.setAge(0);
        }

        dto.setIndexId(pi.getIndexer().getIndexId());
        dto.setValue(pi.getValue());

        return dto;
    }


    @Transactional
    public void delete(Integer id) {
        piRepo.deleteById(id);
    }
}