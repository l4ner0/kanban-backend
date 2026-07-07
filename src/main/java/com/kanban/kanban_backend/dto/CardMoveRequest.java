package com.kanban.kanban_backend.dto;

import lombok.Data;

@Data
public class CardMoveRequest {
    private Long cardId;
    private Long columnId;
}