import java.util.ArrayList;
import java.util.List;

public class Student {
    private final int id;
    private String name;
    private int age;
    private String department;
    private String email;
    private final List<Double> marks;

    public Student(int id, String name, int age, String department, String email, List<Double> marks) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.department = department;
        this.email = email;
        this.marks = new ArrayList<>(marks);
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getDepartment() { return department; }
    public String getEmail() { return email; }
    public List<Double> getMarks() { return new ArrayList<>(marks); }

    public void setName(String name) { this.name = name; }
    public void setAge(int age) { this.age = age; }
    public void setDepartment(String department) { this.department = department; }
    public void setEmail(String email) { this.email = email; }
    public void setMarks(List<Double> marks) {
        this.marks.clear();
        this.marks.addAll(marks);
    }

    public double getAverage() {
        if (marks.isEmpty()) return 0.0;
        double total = 0;
        for (double mark : marks) total += mark;
        return total / marks.size();
    }

    public String toFileLine() {
        return id + "|" + clean(name) + "|" + age + "|" + clean(department) + "|" +
                clean(email) + "|" + marksToString();
    }

    private String marksToString() {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < marks.size(); i++) {
            if (i > 0) result.append(",");
            result.append(marks.get(i));
        }
        return result.toString();
    }

    private String clean(String value) {
        return value.replace("|", " ").replace("\n", " ").replace("\r", " ");
    }

    public static Student fromFileLine(String line) {
        String[] parts = line.split("\\|", -1);
        if (parts.length != 6) return null;
        try {
            int id = Integer.parseInt(parts[0]);
            int age = Integer.parseInt(parts[2]);
            List<Double> marks = new ArrayList<>();
            if (!parts[5].isEmpty()) {
                for (String value : parts[5].split(",")) marks.add(Double.parseDouble(value));
            }
            return new Student(id, parts[1], age, parts[3], parts[4], marks);
        } catch (NumberFormatException ex) {
            return null;
        }
    }

    public void display() {
        System.out.printf("%-6d %-20s %-5d %-15s %-28s %-8.2f%n",
                id, name, age, department, email, getAverage());
    }
}
