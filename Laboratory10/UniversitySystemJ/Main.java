import java.time.LocalDate;

/** Пример работы модели без меню и ввода с клавиатуры. */
public class Main {
    public static void main(String[] args) {
        // Создаём объекты университетской структуры и учебной нагрузки.
        University university = new University("Учебный университет");
        Faculty faculty = new Faculty("Факультет информационных технологий");
        Institute department = new Institute("Кафедра программирования", "Учебный корпус, кабинет 214");
        AdministrativeEmployee dean = new AdministrativeEmployee(101, "Анна Орлова", "dean@example.org");
        Lecturer lecturer = new Lecturer(201, "Дмитрий Морозов", "lecturer@example.org", "Разработка ПО");
        Course course = new Course(301, "Объектно-ориентированное программирование", 4);
        Project researchProject = new Project("Электронный кампус", LocalDate.of(2026, 9, 1), LocalDate.of(2027, 6, 30));

        // Связываем университет, факультет, кафедру и сотрудников.
        university.addFaculty(faculty);
        faculty.addInstitute(department);
        faculty.appointDean(dean);
        department.addResearcher(lecturer);

        System.out.println("УНИВЕРСИТЕТСКАЯ ИНФОРМАЦИОННАЯ СИСТЕМА");
        System.out.println("Университет: " + university.name);
        System.out.println("Факультет: " + faculty.name);
        System.out.println("Кафедра: " + department.name);
        System.out.println("Декан: " + faculty.dean.name);
        System.out.println("Преподаватель: " + lecturer.name);
        System.out.println();

        // Назначаем курс и проверяем защиту от повторного назначения.
        System.out.println(lecturer.assignCourse(course));
        System.out.println("Повторное назначение: " + lecturer.assignCourse(course));
        System.out.println("Список курсов:");
        System.out.print(lecturer.listCourses());

        // Участие в проекте учитывается отдельным объектом Participation.
        Participation participation = lecturer.joinProject(researchProject, 80);
        participation.changeHours(96);
        lecturer.updateEmail("d.morozov@example.org");
        System.out.println("Проект: " + participation.project.name);
        System.out.println("Участник: " + participation.researcher.name + ", " + participation.hours + " ч.");
        System.out.println("Email: " + lecturer.email);
        System.out.println("Количество сотрудников: " + Employee.countEmployees());
        System.out.println("Курс снят: " + lecturer.removeCourse(course));
    }
}
