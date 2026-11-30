import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
import java.util.stream.Collectors;

public class StudentManager {
    private final List<Student> students = new ArrayList<>();
    private final Path dataFile = Paths.get("data", "students.txt");

    public StudentManager() {
        loadFromFile();
    }

    private void loadFromFile() {
        try {
            if (!Files.exists(dataFile)) return;
            List<String> lines = Files.readAllLines(dataFile, StandardCharsets.UTF_8);
            for (String line : lines) {
                if (line.trim().isEmpty() || line.startsWith("#")) continue;
                Student student = Student.fromFileLine(line);
                if (student != null) students.add(student);
            }
        } catch (IOException ex) {
            System.out.println("Could not load saved data: " + ex.getMessage());
        }
    }

    private boolean saveToFile() {
        try {
            Files.createDirectories(dataFile.getParent());
            List<String> lines = new ArrayList<>();
            lines.add("# id|name|age|department|email|comma-separated-marks");
            for (Student student : students) lines.add(student.toFileLine());
            Files.write(dataFile, lines, StandardCharsets.UTF_8);
            return true;
        } catch (IOException ex) {
            System.out.println("Error saving data: " + ex.getMessage());
            return false;
        }
    }

    public boolean addStudent(Student student) {
        if (findById(student.getId()) != null) return false;
        students.add(student);
        saveToFile();
        return true;
    }

    public Student findById(int id) {
        for (Student student : students) {
            if (student.getId() == id) return student;
        }
        return null;
    }

    public boolean deleteStudent(int id) {
        Student student = findById(id);
        if (student == null) return false;
        students.remove(student);
        saveToFile();
        return true;
    }

    public boolean updateStudent(int id, String name, int age, String department, String email) {
        Student student = findById(id);
        if (student == null) return false;
        student.setName(name);
        student.setAge(age);
        student.setDepartment(department);
        student.setEmail(email);
        saveToFile();
        return true;
    }

    public boolean updateMarks(int id, List<Double> marks) {
        Student student = findById(id);
        if (student == null) return false;
        student.setMarks(marks);
        saveToFile();
        return true;
    }

    public List<Student> getAllStudents() {
        return new ArrayList<>(students);
    }

    public List<Student> searchByName(String keyword) {
        String search = keyword.toLowerCase(Locale.ROOT);
        return students.stream()
                .filter(s -> s.getName().toLowerCase(Locale.ROOT).contains(search))
                .collect(Collectors.toList());
    }

    public List<Student> getStudentsSortedByName() {
        return students.stream()
                .sorted(Comparator.comparing(Student::getName, String.CASE_INSENSITIVE_ORDER))
                .collect(Collectors.toList());
    }
}
