import java.util.Locale;

public class GradeTracker {
    public static void main(String[] args) {
        Student[] students = {
            new Student("Zaeem Ahmed Siddique", "24P-3057", 92, 85, 89),
            new Student("Usman", "DEMO-02", 75, 81, 78),
            new Student("Maryam", "DEMO-03", 67, 74, 71)
        };

        for (Student student : students) {
            System.out.printf(Locale.ROOT, "%s (%s): %.2f%n",
                student.getName(), student.getRollNumber(), student.average());
        }
    }
}
