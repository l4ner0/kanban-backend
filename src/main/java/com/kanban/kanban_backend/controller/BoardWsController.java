package com.kanban.kanban_backend.controller;

import java.util.List;

import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

import com.kanban.kanban_backend.dto.CardMoveRequest;
import com.kanban.kanban_backend.model.BoardColumn;
import com.kanban.kanban_backend.service.BoardService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class BoardWsController {
    private final BoardService boardService;
    private final SimpMessagingTemplate messagingTemplate;

    @MessageMapping("/card.move")
    public void moveCard(CardMoveRequest request) {
        boardService.moveCard(request.getCardId(), request.getColumnId());
        List<BoardColumn> board = boardService.getBoard();
        messagingTemplate.convertAndSend("/topic/board", board);
    }
}
