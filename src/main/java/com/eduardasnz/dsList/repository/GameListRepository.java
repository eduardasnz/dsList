package com.eduardasnz.dsList.repository;

import com.eduardasnz.dsList.model.GameList;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GameListRepository extends JpaRepository<GameList, Long> {
}
