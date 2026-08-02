package note;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.Instant;
import java.util.List;

@AllArgsConstructor
@Getter
public class User {
    enum UserStatus {
        ENABLED, DISABLED
    }
    private String id;
    private String firstName;
    private String lastName;
    private String email;
    private UserStatus status;
    private List<Note> notes;

    public boolean isEnabled(){
        return status == UserStatus.ENABLED ;
    }
    public List<Note> searchNotesByTitle(String query) {
        return notes.stream()
                .filter(note -> note.getTitle().toLowerCase().contains(query.toLowerCase()))
                .toList();
    }
    public List<Note> searchNotesByTitleOrContent(String query) {
        return notes.stream()
                .filter(note -> ( note.getTitle().toLowerCase().contains(query.toLowerCase()) ) || ( note.getContent().toLowerCase().contains(query.toLowerCase()) ))
                .toList();
    }
    public  List<Note> searchNotesByImportance(boolean importance) {
        return notes.stream()
                .filter(Note::isImportant)
                .toList();
    }
    public List<Note> searchNotesCreatedBetween(Instant start, Instant end) {
        return notes.stream()
                .filter(note -> note.getCreatedAt().isAfter(start) && note.getCreatedAt().isBefore(end))
                .toList();
    }
    public  List<Note> searchNotesByTagNames(List<String > tagNames) {
        return notes.stream()
                .filter(note -> note.getTags().stream()
                        .allMatch(tag -> tagNames.contains(tag.getName()))
                )
                .toList();
    }
}
