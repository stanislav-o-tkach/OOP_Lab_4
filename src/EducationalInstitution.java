import java.util.Objects;

public class EducationalInstitution {

    private final Text name;
    private final Text city;
    private final int numberOfStudents;
    private final double averageRating;
    private final int foundationYear;

    public EducationalInstitution(Text name, Text city,  int numberOfStudents,  double averageRating,  int foundationYear) {
        this.name = name;
        this.city = city;
        this.numberOfStudents = numberOfStudents;
        this.averageRating = averageRating;
        this.foundationYear = foundationYear;
    }

    public Text getName() {
        return name;
    }

    public Text getCity() {
        return city;
    }

    public int getNumberOfStudents() {
        return numberOfStudents;
    }

    public double getAverageRating() {
        return averageRating;
    }

    public int getFoundationYear() {
        return foundationYear;
    }

    @Override
    public String toString() {
        return String.format(
                "Заклад: %-15s | Місто: %-10s | Студенти: %-5d | Рейтинг: %-5.1f | Рік: %d",
                name, city, numberOfStudents, averageRating, foundationYear
        );
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof EducationalInstitution that)) return false;
        return numberOfStudents == that.numberOfStudents &&
                Double.compare(that.averageRating, averageRating) == 0 &&
                foundationYear == that.foundationYear &&
                Objects.equals(name, that.name) &&
                Objects.equals(city, that.city);
    }
}
