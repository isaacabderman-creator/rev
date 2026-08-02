package note;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

class UserTest {
    private Tag tag1 ;
    private Tag tag2 ;
    private User user;
    private Note note1;
    private Note note2;
    @BeforeEach
    void setUp() {
        tag1 = new Tag(
                "001",
                "Woof"
        );

        tag2 = new Tag(
                "001",
                "Miaou"
        );
        note1 = new Note(
                "001",
                "My pets",
                "here",
                Instant.now(),
                Instant.parse("2025-06-08T08:00:00Z"),
                true,
                new HashSet<Tag>(Set.of(tag1, tag2))
        );
        note2 = new Note(
                "002",
                "My Friends",
                "here",
                Instant.now(),
                Instant.parse("2025-06-08T08:00:00Z"),
                true,
                new HashSet<Tag>(Set.of(tag2))
        );
        user = new User(
                "001",
                "Me",
                "You",
                "me@you.com",
                User.UserStatus.ENABLED,
                List.of(note1, note2 )
        );
    }

    @Test
    void searchNotesByTagNames() {
        assertEquals(note1, user.searchNotesByTagNames(List.of("Woof", "Miaou")));
    }
}