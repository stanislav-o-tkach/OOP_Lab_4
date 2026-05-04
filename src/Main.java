import java.util.Arrays;
import java.util.Comparator;

void main() {
    EducationalInstitution[] institutions = {
            new EducationalInstitution(new Text("KPI."), new Text("Kyiv."), 20000, 4.5, 1898),
            new EducationalInstitution(new Text("KNU."), new Text("Kyiv."), 15000, 4.8, 1834),
            new EducationalInstitution(new Text("LNU."), new Text("Lviv."), 15000, 4.2, 1661),
            new EducationalInstitution(new Text("NULP."), new Text("Lviv."), 25000, 4.6, 1844)
    };

    Arrays.sort(institutions, Comparator
            .comparingInt(EducationalInstitution::getNumberOfStudents)
            .thenComparing(EducationalInstitution::getAverageRating, Comparator.reverseOrder()));

    System.out.println("Відсортований масив:");
    for (EducationalInstitution i : institutions) {
        System.out.println(i);
    }

    EducationalInstitution founds = new EducationalInstitution(new Text("KNU."), new Text("Kyiv."), 15000, 4.8, 1834);
    boolean found = false;

    for (EducationalInstitution item : institutions) {
        if (item.equals(founds)) {
            System.out.println("\nОб'єкт знайдено: " + item);
            found = true;
            break;
        }
    }

    if (!found) {
        System.out.println("\nОб'єкт не знайдено.");
    }
}