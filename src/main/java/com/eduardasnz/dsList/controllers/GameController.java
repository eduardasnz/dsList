package com.eduardasnz.dsList.controllers;

import com.eduardasnz.dsList.dto.GameDTO;
import com.eduardasnz.dsList.dto.GameMinDTO;
import com.eduardasnz.dsList.services.GameService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/games")
public class GameController {

  @Autowired
  private GameService gameService;

  @GetMapping()
  public ResponseEntity<Object> findAll(){
    var result = this.gameService.getAll();
    List<GameMinDTO> dto = result.stream().map(GameMinDTO::new).toList();
    return ResponseEntity.ok().body(dto);
  }

  @GetMapping("/{id}")
  public ResponseEntity<Object> findById(@PathVariable Long id){
    GameDTO result = this.gameService.getById(id);
    return ResponseEntity.ok().body(result);
  }
}
