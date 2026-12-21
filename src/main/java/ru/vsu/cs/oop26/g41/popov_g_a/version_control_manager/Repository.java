package ru.vsu.cs.oop26.g41.popov_g_a.version_control_manager;

import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.io.IOException;
import java.nio.file.Files;
import java.time.LocalDateTime;

public class Repository {
    private final Path workFile;
    private final Path storeDir;
    private final List<Commit> history;

    public Repository(Path workFile, Path storeDir) throws IOException {
        this.workFile = workFile;
        this.storeDir = storeDir;
        this.history = new ArrayList<>();
        loadHistory();
    }
    public void checkout(int number) throws IOException {
        Path snapshot = storeDir.resolve(number + ".snapshot");
        if (!Files.exists(snapshot)) {
            throw new IllegalArgumentException("Нет версии " + number);
        }
        Files.copy(snapshot, workFile, StandardCopyOption.REPLACE_EXISTING);
    }

    private void loadHistory() throws IOException {
        Path file = storeDir.resolve("history.txt");
        if (!Files.exists(file)) {
            return;
        }
        for (String line : Files.readAllLines(file)) {
            if (line.isBlank()) {
                continue;
            }
            String[] parts = line.split("\\|", 3);
            if (parts.length != 3) {
                throw new IllegalStateException("Битая строка истории: " + line);
            }
            try {
                int number = Integer.parseInt(parts[0]);
                LocalDateTime createdAt = LocalDateTime.parse(parts[1]);
                history.add(new Commit(number, parts[2], createdAt));
            } catch (NumberFormatException | DateTimeParseException e) {
                throw new IllegalStateException("Битые поля в строке истории: " + line, e);
            }
        }
    }

    public List<Commit> log() {
        return List.copyOf(history);
    }
    public Path getWorkFile() {
        return workFile;

    }
    public Path getStoreDir(){
        return storeDir;
    }
    public void init() throws IOException {
        Files.createDirectories(storeDir);
    }
    public Commit commit(String message) throws IOException {
        int number = history.size() + 1;
        String content = Files.readString(workFile);
        Files.writeString(storeDir.resolve(number + ".snapshot"), content);
        Commit commit = new Commit(number, message, LocalDateTime.now());
        history.add(commit);
        saveHistory();
        return commit;
    }

    private void saveHistory() throws IOException {
        StringBuilder sb = new StringBuilder();
        for (Commit c : history) {
            sb.append(c.getNumber()).append('|')
                    .append(c.getCreatedAt()).append('|')
                    .append(c.getMessage()).append('\n');
        }
        Files.writeString(storeDir.resolve("history.txt"), sb.toString());
    }
}