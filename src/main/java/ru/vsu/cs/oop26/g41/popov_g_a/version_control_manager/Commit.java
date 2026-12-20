package ru.vsu.cs.oop26.g41.popov_g_a.version_control_manager;
import java.time.LocalDateTime;

public class Commit {
    private final int number;
    private final String message;
    private final LocalDateTime createdAt;

    public Commit(int number, String message, LocalDateTime createdAt) {
        if (message == null || message.isBlank()) {
            throw new IllegalArgumentException("Сообщение коммита пусто");
        }
        this.number = number;
        this.message = message;
        this.createdAt = createdAt;

    }
    public int getNumber() {
        return number;

    }
    public String getMessage() {
        return message;
    }
    public LocalDateTime getCreatedAt(){
        return createdAt;
    }
}

