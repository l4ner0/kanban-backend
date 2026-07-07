package com.kanban.kanban_backend.config;

import com.kanban.kanban_backend.model.BoardColumn;
import com.kanban.kanban_backend.repository.BoardColumnRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final BoardColumnRepository columnRepository;

    @Override
    public void run(String... args) {
        BoardColumn todo = BoardColumn.builder()
                .title("Por hacer").position(0)
                .build();
        BoardColumn inProgress = BoardColumn.builder()
                .title("En progreso").position(1)
                .build();
        BoardColumn done = BoardColumn.builder()
                .title("Listo").position(2)
                .build();

        columnRepository.saveAll(List.of(todo, inProgress, done));
    }
}