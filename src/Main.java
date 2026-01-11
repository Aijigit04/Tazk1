import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {

        EducationCenter school = new School(
                "№5 Мектеп", "Бишкек", "Кыргызстан",
                LocalDate.now(), 1995);

        EducationCenter university = new University(
                "КНУ", "Бишкек", "Кыргызстан",
                LocalDate.now(), 1932);

        EducationCenter college = new College(
                "IT College", "Ош", "Кыргызстан",
                LocalDate.now(), 2005);

        Student[] students = {
                new Student("Айбек", "Токтосунов", "Эркек",
                        LocalDate.of(2021, 9, 1), university),

                new Student("Алина", "Садыкова", "Аял",
                        LocalDate.of(2022, 9, 1), college),

                new Student("Нурбек", "Абдиев", "Эркек",
                        LocalDate.of(2020, 9, 1), school),

                new Student("Мээрим", "Калиева", "Аял",
                        LocalDate.of(2019, 9, 1), university),

                new Student("Адилет", "Жумабеков", "Эркек",
                        LocalDate.of(2023, 9, 1), college),

                new Student("Айдана", "Осмонова", "Аял",
                        LocalDate.of(2021, 9, 1), school),

                new Student("Руслан", "Ибраимов", "Эркек",
                        LocalDate.of(2020, 9, 1), university),

                new Student("Жазгүл", "Курманова", "Аял",
                        LocalDate.of(2022, 9, 1), college),

                new Student("Бекжан", "Ниязов", "Эркек",
                        LocalDate.of(2018, 9, 1), school),

                new Student("Эльмира", "Талантбекова", "Аял",
                        LocalDate.of(2019, 9, 1), university)
        };

        printAllStudentsInfo(students);
    }

    public static void printAllStudentsInfo(Student[] students) {
        for (Student student : students) {
            student.info();
        }
    }
}
