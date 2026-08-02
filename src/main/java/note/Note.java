package note;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.Instant;
import java.util.Set;

@Getter
@AllArgsConstructor
public class Note {
    private String id;
    private String title;
    private String content;
    private Instant createdAt;
    private Instant updatedAt;
    private boolean important;
    private Set<Tag> tags;
}
