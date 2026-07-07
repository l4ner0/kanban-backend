package com.kanban.kanban_backend.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.kanban.kanban_backend.model.BoardColumn;
import com.kanban.kanban_backend.model.Card;
import com.kanban.kanban_backend.repository.BoardColumnRepository;
import com.kanban.kanban_backend.repository.CardRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BoardService {
    private final BoardColumnRepository columnRepository;
    private final CardRepository cardRepository;

    public List<BoardColumn> getBoard() {
        return columnRepository.findAllByOrderByPositionAsc();
    }

    public Card moveCard(Long cardId, Long targetColumnId) {
        Card card = cardRepository.findById(cardId).orElseThrow(() -> new RuntimeException("Card no encontrada"));

        BoardColumn targetColumn = columnRepository.findById(targetColumnId).orElseThrow(() -> new RuntimeException("Columna no encontrada"));

        card.setColumn(targetColumn);

        return cardRepository.save(card);
    }

}