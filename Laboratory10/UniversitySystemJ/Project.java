import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/** Научный проект хранит сроки и записи об участии сотрудников. */
public class Project {
    public String name;
    public LocalDate start;
    public LocalDate end;
    public List<Participation> participants = new ArrayList<>();

    public Project(String name, LocalDate start, LocalDate end) {
        this.name = name;
        this.start = start;
        this.end = end;
    }

    public Participation addParticipant(ResearchAssociate researcher, int hours) {
        // Повторный вызов возвращает существующую запись без изменения часов.
        for (Participation entry : participants) {
            if (entry.researcher == researcher) {
                return entry;
            }
        }

        Participation entry = new Participation(researcher, this, hours);
        participants.add(entry);
        return entry;
    }
}
