import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
class StudentManager {

    public static ArrayList<Student> loadStudentsFromFile(String filename) {
        ArrayList<Student> students = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.trim().split("\\s+");

                if (parts.length >= 3) {
                    String name = parts[0];
                    String surname = parts[1];
                    double score = Double.parseDouble(parts[2]);

                    students.add(new Student(name, surname, score));
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.err.println("Error parsing score: " + e.getMessage());
        }

        return students;
    }
    public static void main(String[] args) {
        // Load students from file
        ArrayList<Student> students = loadStudentsFromFile("studentsEN.txt");

        // If file doesn't exist, create sample data for demonstration
        if (students.isEmpty()) {
            System.out.println("File not found. Using sample data for demonstration.\n");
            students.add(new Student("John", "Smith", 5.0));
            students.add(new Student("Emma", "Johnson", 4.5));
            students.add(new Student("Michael", "Brown", 5.0));
            students.add(new Student("Sarah", "Davis", 3.5));
            students.add(new Student("James", "Wilson", 5.0));
            students.add(new Student("Emily", "Taylor", 4.0));
            students.add(new Student("David", "Anderson", 5.0));
            students.add(new Student("Lisa", "Martinez", 3.0));
        }

        System.out.println("All students:");
        students.forEach(System.out::println);
        System.out.println("\n" + "=".repeat(50) + "\n");

        // Stream 1: Find students with grade 5 and print them
        System.out.println("1) Students with score 5.0:");
        students.stream()
                .filter(s -> s.getScore() == 5.0)
                .forEach(System.out::println);

        System.out.println("\n" + "=".repeat(50) + "\n");

        // Stream 2: Calculate average of all students' grades
        System.out.println("2) Average score of all students:");
        double average = students.stream()
                .mapToDouble(Student::getScore)
                .average()
                .orElse(0.0);
        System.out.printf("Average: %.2f%n", average);

        System.out.println("\n" + "=".repeat(50) + "\n");

        // Stream 3: Count how many students have grade 5
        System.out.println("3) Number of students with score 5.0:");
        long count = students.stream()
                .filter(s -> s.getScore() == 5.0)
                .count();
        System.out.println("Count: " + count);
    }
}


