package ru.vsu.cs.oop26.g41.popov_g_a.version_control_manager;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class RepositoryTest {
    @TempDir
    Path temp;

    @Test
    void commitThenLog() throws IOException {
        Path work = temp.resolve("report.txt");
        Files.writeString(work, "v1");
        Repository repo = new Repository(work, temp.resolve(".vcs"));
        repo.init();
        Commit c = repo.commit("first");
        assertEquals(1, c.getNumber());
        assertEquals(1, repo.log().size());
    }

    @Test
    void brokenHistoryFailsFast() throws IOException {
        Path store = temp.resolve(".vcs");
        Files.createDirectories(store);
        Files.writeString(store.resolve("history.txt"), "битая строка\n");
        Path work = temp.resolve("report.txt");
        Files.writeString(work, "v1");
        assertThrows(IllegalStateException.class,
                () -> new Repository(work, store));
    }
    @Test
    void checkoutRestoresContent() throws IOException {
        Path work = temp.resolve("report.txt");
        Files.writeString(work, "v1");
        Repository repo = new Repository(work, temp.resolve(".vcs"));
        repo.init();
        repo.commit("first");
        Files.writeString(work, "v2");
        repo.commit("second");
        repo.checkout(1);
        assertEquals("v1", Files.readString(work));
    }

    @Test
    void emptyMessageRejected() throws IOException {
        Path work = temp.resolve("report.txt");
        Files.writeString(work, "v1");
        Repository repo = new Repository(work, temp.resolve(".vcs"));
        repo.init();
        assertThrows(IllegalArgumentException.class, () -> repo.commit(""));
    }
}