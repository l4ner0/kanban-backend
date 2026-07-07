package com.kanban.kanban_backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.kanban.kanban_backend.model.Card;

public interface CardRepository extends JpaRepository<Card, Long>{
    
    
}
