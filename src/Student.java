import java.time.LocalDate;
import java.time.Period;

public class Student implements Studying {

    private String name;
    private String surname;
    private String gender;
    private LocalDate dateOfStart;
    private EducationCenter educationCenter;

    public Student(String name, String surname, String gender,
                   LocalDate dateOfStart, EducationCenter educationCenter) {
        this.name = name;
        this.surname = surname;
        this.gender = gender;
        this.dateOfStart = dateOfStart;
        this.educationCenter = educationCenter;
    }

    public void info() {
        System.out.println("\nАты-жөнү: " + name + " " + surname);
        System.out.println("Жынысы: " + gender);
        getStudentsEducationCenter();
        getStudentsStudyingYear();
        System.out.println("--------------------------------");
    }

    @Override
    public void getStudentsEducationCenter() {
        System.out.println("Окуу жайы: " + educationCenter.getName());
    }

    @Override
    public void getStudentsStudyingYear() {
        int years = Period.between(dateOfStart, LocalDate.now()).getYears();
        System.out.println("Окуп жатканына: " + years + " жыл болду");
    }
}
