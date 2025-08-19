package com.eduardasnz.dsList.services;

import com.eduardasnz.dsList.dto.GameDTO;
import com.eduardasnz.dsList.model.Game;
import com.eduardasnz.dsList.repository.GameRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class GameService {

  @Autowired
  private GameRepository gameRepository;

  @Transactional(readOnly = true)
  public List<Game> getAll() {
    return this.gameRepository.findAll();
  }

  @Transactional(readOnly = true)
  public GameDTO getById(Long id){
    Game result = this.gameRepository.findById(id).get();
    return new GameDTO(result);
  }
}
