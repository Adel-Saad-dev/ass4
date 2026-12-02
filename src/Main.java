import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        Student[] students = setupStudents();
        int choice;
        do {
            printMenu();
            choice = readInt("Choose an option: ");
            switch (choice) {
                case 1: displayAll(students); break;
                case 2: searchById(students); break;
                case 3: updateGrades(students); break;
                case 4: displayHighestAverage(students); break;
                case 5: displayPassed(students); break;
                case 6: displayPassFailTotals(students); break;
                case 7: displaySortedByAverage(students); break;
                case 0: System.out.println("Goodbye!"); break;
                default: System.out.println("Invalid option. Try again.");
            }
        } while (choice != 0);
    }

    // ---------- Input helpers ----------

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number.");
            }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Double.parseDouble(line);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number.");
            }
        }
    }

    private static double readGrade(String prompt) {
        double grade = readDouble(prompt);
        while (!Student.isValidGrade(grade)) {
            System.out.println("Grade must be between 0 and 100.");
            grade = readDouble(prompt);
        }
        return grade;
    }

    // ---------- Setup ----------

    private static Student[] setupStudents() {
        int n = readInt("Number of students: ");
        while (n <= 0) {
            System.out.println("The number must be positive.");
            n = readInt("Number of students: ");
        }

        Student[] students = new Student[n];
        for (int i = 0; i < n; i++) {
            System.out.println("\n--- Student " + (i + 1) + " ---");
            int id = readInt("ID: ");
            while (findById(students, id) != null) {
                System.out.println("That ID is already used.");
                id = readInt("ID: ");
            }
            System.out.print("Name: ");
            String name = scanner.nextLine().trim();
            double math = readGrade("Math grade (0-100): ");
            double science = readGrade("Science grade (0-100): ");
            students[i] = new Student(id, name, math, science);
        }
        return students;
    }

    // ---------- Menu ----------

    private static void printMenu() {
        System.out.println("\n===== Student Grade Manager =====");
        System.out.println("1. Display all students");
        System.out.println("2. Search by ID");
        System.out.println("3. Update grades");
        System.out.println("4. Highest average");
        System.out.println("5. Display passed students");
        System.out.println("6. Pass/fail totals");
        System.out.println("7. Display sorted by average (highest first)");
        System.out.println("0. Exit");
    }

    // Skips null slots, so it also works while the array is still being filled
    private static Student findById(Student[] students, int id) {
        for (int i = 0; i < students.length; i++) {
            if (students[i] != null && students[i].getId() == id) {
                return students[i];
            }
        }
        return null;
    }

    private static void displayAll(Student[] students) {
        System.out.println("Registered students: " + Student.getStudentCount());
        for (int i = 0; i < students.length; i++) {
            students[i].displayInfo();
        }
    }

    private static void searchById(Student[] students) {
        int id = readInt("Enter ID to search: ");
        Student s = findById(students, id);
        if (s == null) {
            System.out.println("Student not found.");
        } else {
            s.displayInfo();
        }
    }

    private static void updateGrades(Student[] students) {
        int id = readInt("Enter ID to update: ");
        Student s = findById(students, id);
        if (s == null) {
            System.out.println("Student not found.");
            return;
        }
        s.setMathGrade(readGrade("New math grade (0-100): "));
        s.setScienceGrade(readGrade("New science grade (0-100): "));
        System.out.println("Grades updated:");
        s.displayInfo();
    }

    private static void displayHighestAverage(Student[] students) {
        Student best = students[0];
        for (int i = 1; i < students.length; i++) {
            if (students[i].getAverage() > best.getAverage()) {
                best = students[i];
            }
        }
        System.out.println("Student with the highest average:");
        best.displayInfo();
    }

    private static void displayPassed(Student[] students) {
        boolean anyPassed = false;
        for (int i = 0; i < students.length; i++) {
            if (students[i].getStatus().equals("Pass")) {
                students[i].displayInfo();
                anyPassed = true;
            }
        }
        if (!anyPassed) {
            System.out.println("No students passed.");
        }
    }

    private static void displayPassFailTotals(Student[] students) {
        int passed = 0;
        int failed = 0;
        for (int i = 0; i < students.length; i++) {
            if (students[i].getStatus().equals("Pass")) {
                passed++;
            } else {
                failed++;
            }
        }
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
    }

    // Optional challenge: sort a copy of the references so the original order is untouched.
    // Whole Student objects are swapped, so each student's data stays together.
    private static void displaySortedByAverage(Student[] students) {
        Student[] sorted = new Student[students.length];
        for (int i = 0; i < students.length; i++) {
            sorted[i] = students[i];
        }
        for (int i = 0; i < sorted.length - 1; i++) {
            for (int j = 0; j < sorted.length - 1 - i; j++) {
                if (sorted[j].getAverage() < sorted[j + 1].getAverage()) {
                    Student temp = sorted[j];
                    sorted[j] = sorted[j + 1];
                    sorted[j + 1] = temp;
                }
            }
        }
        System.out.println("Students sorted by average (highest to lowest):");
        for (int i = 0; i < sorted.length; i++) {
            sorted[i].displayInfo();
        }
    }
}