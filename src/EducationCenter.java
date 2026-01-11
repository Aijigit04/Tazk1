import java.time.LocalDate;
public abstract class EducationCenter {
    protected String name;
    protected String location;
    protected String country;
    protected LocalDate localDate;
    protected int foundationYear;

    public EducationCenter(String name, String location, String country, LocalDate localDate, int foundationYear) {
        this.name = name;
        this.location = location;
        this.country = country;
        this.localDate = localDate;
        this.foundationYear = foundationYear;
    }

public String getName(){
        return name;
}
}
