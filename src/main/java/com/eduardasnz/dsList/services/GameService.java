package com.eduardasnz.dsList.services;

import com.eduardasnz.dsList.dto.GameMinDTO;
import com.eduardasnz.dsList.model.Game;
import com.eduardasnz.dsList.repository.GameRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GameService {

  @Autowired
  private GameRepository gameRepository;

  public List<Game> getAll() {
    return this.gameRepository.findAll();
  }
}
