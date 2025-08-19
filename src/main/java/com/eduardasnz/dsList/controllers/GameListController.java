package com.eduardasnz.dsList.controllers;

import com.eduardasnz.dsList.dto.GameListDTO;
import com.eduardasnz.dsList.services.GameListService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/list")
public class GameListController {

  @Autowired
  private GameListService gameListService;

  @GetMapping
  public ResponseEntity<Object> findAll() {
    List<GameListDTO> result = this.gameListService.findAll();
    return ResponseEntity.ok().body(result);
  }
}
