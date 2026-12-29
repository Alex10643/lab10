package university;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

abstract class Employee {
    private final int ssNo;
    private final String name;
    private final String email;
    private static int counter = 0;

    protected Employee(int ssNo, String name, String email) {
        this.ssNo = ssNo;
        this.name = name;
        this.email = email;
        counter++;
    }

    public int getSsNo() { return ssNo; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public static int getCounter() { return counter; }
}

class AdministrativeEmployee extends Employee {
    public AdministrativeEmployee(int ssNo, String name, String email) {
        super(ssNo, name, email);
    }
}

class Institute {
    private final String name;
    private final String address;
    private final List<ResearchAssociate> associates = new ArrayList<>();

    public Institute(String name, String address) {
        this.name = name;
        this.address = address;
    }

    public void attachResearchAssociate(ResearchAssociate associate) {
        if (!associates.contains(associate)) {
            associates.add(associate);
        }
    }

    public String getName() { return name; }
    public String getAddress() { return address; }
    public List<ResearchAssociate> getAssociates() { return associates; }
}

class Faculty {
    private final String name;
    private Employee dean;
    private final List<Institute> institutes = new ArrayList<>();

    public Faculty(String name) {
        this.name = name;
    }

    public void assignDean(Employee dean) {
        this.dean = dean;
    }

    public void addInstitute(Institute institute) {
        institutes.add(institute);
    }

    public String getName() { return name; }
    public Employee getDean() { return dean; }
    public List<Institute> getInstitutes() { return institutes; }
}

class Project {
    private final String name;
    private final LocalDate start;
    private final LocalDate end;

    public Project(String name, LocalDate start, LocalDate end) {
        this.name = name;
        this.start = start;
        this.end = end;
    }

    public String getName() { return name; }
    public LocalDate getStart() { return start; }
    public LocalDate getEnd() { return end; }
}

class Participation {
    private final ResearchAssociate associate;
    private final Project project;
    private final int hours;

    public Participation(ResearchAssociate associate, Project project, int hours) {
        this.associate = associate;
        this.project = project;
        this.hours = hours;
    }

    public ResearchAssociate getAssociate() { return associate; }
    public Project getProject() { return project; }
    public int getHours() { return hours; }
}

class ResearchAssociate extends Employee {
    private final String fieldOfStudy;
    private final List<Participation> participations = new ArrayList<>();

    public ResearchAssociate(int ssNo, String name, String email, String fieldOfStudy) {
        super(ssNo, name, email);
        this.fieldOfStudy = fieldOfStudy;
    }

    public Participation joinProject(Project project, int hours) {
        Participation participation = new Participation(this, project, hours);
        participations.add(participation);
        return participation;
    }

    public String getFieldOfStudy() { return fieldOfStudy; }
    public List<Participation> getParticipations() { return participations; }
}

class Course {
    private final int id;
    private final String name;
    private final float hours;

    public Course(int id, String name, float hours) {
        this.id = id;
        this.name = name;
        this.hours = hours;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public float getHours() { return hours; }
}

class Lecturer extends ResearchAssociate {
    private final List<Course> courses = new ArrayList<>();

    public Lecturer(int ssNo, String name, String email, String fieldOfStudy) {
        super(ssNo, name, email, fieldOfStudy);
    }

    public void assignCourse(Course course) {
        if (!courses.contains(course)) {
            courses.add(course);
        }
    }

    public List<Course> getCourses() { return courses; }
}

public class Main {
    public static void main(String[] args) {
        Faculty fkn = new Faculty("ФКН");
        Institute pi = new Institute("Кафедра программной инженерии", "Университетская пл., 1");
        fkn.addInstitute(pi);

        AdministrativeEmployee admin = new AdministrativeEmployee(1001, "Иванов И.И.", "ivanov@vsu.ru");
        fkn.assignDean(admin);

        Lecturer lecturer = new Lecturer(1002, "Петров П.П.", "petrov@vsu.ru", "Проектирование ИС");
        pi.attachResearchAssociate(lecturer);

        Project project = new Project("Умный кампус", LocalDate.of(2026, 9, 1), LocalDate.of(2027, 6, 30));
        Participation participation = lecturer.joinProject(project, 120);

        Course course = new Course(401, "Проектирование информационных систем", 4.0f);
        lecturer.assignCourse(course);

        System.out.println("Факультет: " + fkn.getName() + ", декан: " + fkn.getDean().getName());
        System.out.println("Кафедра: " + pi.getName() + " (" + pi.getAddress() + ")");
        System.out.println("Преподаватель: " + lecturer.getName() + ", область: " + lecturer.getFieldOfStudy());
        System.out.println("Курс: [" + course.getId() + "] " + course.getName() + " (" + course.getHours() + " ч/нед)");
        System.out.println("Проект: " + participation.getProject().getName() + ", часов: " + participation.getHours());
        System.out.println("Всего сотрудников: " + Employee.getCounter());
    }
}
