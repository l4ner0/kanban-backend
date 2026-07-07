package com.kanban.kanban_backend.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kanban.kanban_backend.model.BoardColumn;
import com.kanban.kanban_backend.service.BoardService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000")
public class BoardRestController {
    private final BoardService boardService;

    @GetMapping("/board")
    public List<BoardColumn> getBoard() {
        return boardService.getBoard();
    }
}
