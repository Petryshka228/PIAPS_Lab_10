import java.util.ArrayList;
import java.util.List;

/** Университет хранит список своих факультетов. */
public class University {
    public String name;
    public List<Faculty> faculties = new ArrayList<>();

    public University(String name) {
        this.name = name;
    }

    public void addFaculty(Faculty faculty) {
        if (!faculties.contains(faculty)) {
            faculties.add(faculty);
        }
    }
}
