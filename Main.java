import java.util.*;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final StudentManager manager = new StudentManager();

    public static void main(String[] args) {
        System.out.println("======================================");
        System.out.println("       STUDENT MANAGEMENT SYSTEM");
        System.out.println("======================================");
        int choice;
        do {
            showMenu();
            choice = readInt("Enter your choice: ");
            switch (choice) {
                case 1: addStudent(); break;
                case 2: viewAllStudents(); break;
                case 3: searchStudent(); break;
                case 4: updateStudent(); break;
                case 5: deleteStudent(); break;
                case 6: manageMarks(); break;
                case 7: sortStudents(); break;
                case 0:
                    System.out.println("Thank you! Student data is saved.");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 0);
        scanner.close();
    }

    private static void showMenu() {
        System.out.println("\\n------------- MAIN MENU -------------");
        System.out.println("1. Add Student");
        System.out.println("2. View All Students");
        System.out.println("3. Search Student by Name");
        System.out.println("4. Update Student Details");
        System.out.println("5. Delete Student");
        System.out.println("6. Add / Update Student Marks");
        System.out.println("7. Display Students Sorted by Name");
        System.out.println("0. Exit");
        System.out.println("-------------------------------------");
    }

    private static void addStudent() {
        System.out.println("\\n--- Add Student ---");
        int id = readPositiveInt("Student ID: ");
        if (manager.findById(id) != null) {
            System.out.println("A student with this ID already exists.");
            return;
        }
        String name = readNonEmpty("Name: ");
        int age = readRangeInt("Age (15-100): ", 15, 100);
        String department = readNonEmpty("Department: ");
        String email = readEmail("Email: ");
        List<Double> marks = readMarks();
        Student student = new Student(id, name, age, department, email, marks);
        if (manager.addStudent(student)) System.out.println("Student added successfully.");
        else System.out.println("Unable to add student.");
    }

    private static void viewAllStudents() {
        System.out.println("\\n--- Student List ---");
        displayStudents(manager.getAllStudents());
    }

    private static void searchStudent() {
        String name = readNonEmpty("Enter name to search: ");
        List<Student> results = manager.searchByName(name);
        if (results.isEmpty()) System.out.println("No matching students found.");
        else displayStudents(results);
    }

    private static void updateStudent() {
        int id = readPositiveInt("Enter student ID to update: ");
        Student existing = manager.findById(id);
        if (existing == null) {
            System.out.println("Student not found.");
            return;
        }
        System.out.println("Press Enter to keep the current value.");
        String name = readOptional("Name [" + existing.getName() + "]: ", existing.getName());
        int age = readOptionalAge(existing.getAge());
        String department = readOptional("Department [" + existing.getDepartment() + "]: ", existing.getDepartment());
        String email = readOptionalEmail(existing.getEmail());
        manager.updateStudent(id, name, age, department, email);
        System.out.println("Student details updated.");
    }

    private static void deleteStudent() {
        int id = readPositiveInt("Enter student ID to delete: ");
        Student student = manager.findById(id);
        if (student == null) {
            System.out.println("Student not found.");
            return;
        }
        String confirm = readNonEmpty("Delete " + student.getName() + "? (Y/N): ");
        if (confirm.equalsIgnoreCase("Y")) {
            manager.deleteStudent(id);
            System.out.println("Student deleted.");
        } else {
            System.out.println("Delete cancelled.");
        }
    }

    private static void manageMarks() {
        int id = readPositiveInt("Enter student ID: ");
        Student student = manager.findById(id);
        if (student == null) {
            System.out.println("Student not found.");
            return;
        }
        System.out.println("Current average: " + String.format("%.2f", student.getAverage()));
        List<Double> marks = readMarks();
        manager.updateMarks(id, marks);
        System.out.println("Marks updated. New average: " +
                String.format("%.2f", manager.findById(id).getAverage()));
    }

    private static void sortStudents() {
        System.out.println("\\n--- Students Sorted by Name ---");
        displayStudents(manager.getStudentsSortedByName());
    }

    private static void displayStudents(List<Student> list) {
        if (list.isEmpty()) {
            System.out.println("No student records available.");
            return;
        }
        System.out.printf("%-6s %-20s %-5s %-15s %-28s %-8s%n",
                "ID", "NAME", "AGE", "DEPARTMENT", "EMAIL", "AVERAGE");
        System.out.println("----------------------------------------------------------------------------------------------");
        for (Student student : list) student.display();
    }

    private static List<Double> readMarks() {
        int count = readRangeInt("Number of subjects (0-10): ", 0, 10);
        List<Double> marks = new ArrayList<>();
        for (int i = 1; i <= count; i++) {
            double mark;
            while (true) {
                System.out.print("Mark for subject " + i + " (0-100): ");
                String value = scanner.nextLine().trim();
                try {
                    mark = Double.parseDouble(value);
                    if (Double.isFinite(mark) && mark >= 0 && mark <= 100) break;
                } catch (NumberFormatException ignored) { }
                System.out.println("Enter a valid mark from 0 to 100.");
            }
            marks.add(mark);
        }
        return marks;
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try { return Integer.parseInt(scanner.nextLine().trim()); }
            catch (NumberFormatException ex) { System.out.println("Please enter a valid number."); }
        }
    }

    private static int readPositiveInt(String prompt) {
        while (true) {
            int value = readInt(prompt);
            if (value > 0) return value;
            System.out.println("Value must be greater than zero.");
        }
    }

    private static int readRangeInt(String prompt, int min, int max) {
        while (true) {
            int value = readInt(prompt);
            if (value >= min && value <= max) return value;
            System.out.println("Enter a value between " + min + " and " + max + ".");
        }
    }

    private static String readNonEmpty(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine().trim();
            if (!value.isEmpty()) return value;
            System.out.println("This field cannot be empty.");
        }
    }

    private static String readEmail(String prompt) {
        while (true) {
            String email = readNonEmpty(prompt);
            if (isValidEmail(email)) return email;
            System.out.println("Enter a valid email address.");
        }
    }

    private static boolean isValidEmail(String email) {
        return email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    }

    private static String readOptional(String prompt, String current) {
        System.out.print(prompt);
        String value = scanner.nextLine().trim();
        return value.isEmpty() ? current : value;
    }

    private static int readOptionalAge(int current) {
        while (true) {
            System.out.print("Age [" + current + "] (15-100): ");
            String value = scanner.nextLine().trim();
            if (value.isEmpty()) return current;
            try {
                int age = Integer.parseInt(value);
                if (age >= 15 && age <= 100) return age;
            } catch (NumberFormatException ignored) { }
            System.out.println("Enter a valid age from 15 to 100, or press Enter to keep current.");
        }
    }

    private static String readOptionalEmail(String current) {
        while (true) {
            System.out.print("Email [" + current + "]: ");
            String value = scanner.nextLine().trim();
            if (value.isEmpty()) return current;
            if (isValidEmail(value)) return value;
            System.out.println("Enter a valid email address, or press Enter to keep current.");
        }
    }
}
