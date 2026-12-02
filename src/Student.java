public class Student {
    private final int id;
    private String name;
    private double mathGrade;
    private double scienceGrade;

    private static int studentCount = 0;

    public Student(int id, String name) {
        this(id, name, 0.0, 0.0);
    }

    public Student(int id, String name, double mathGrade, double scienceGrade) {
        this.id = id;
        this.name = name;
        setMathGrade(mathGrade);
        setScienceGrade(scienceGrade);
        studentCount++;
    }

    public static int getStudentCount() {
        return studentCount;
    }

    // Shared validation rule so Main can reuse it
    public static boolean isValidGrade(double grade) {
        return grade >= 0 && grade <= 100;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getMathGrade() {
        return mathGrade;
    }

    public double getScienceGrade() {
        return scienceGrade;
    }

    public void setMathGrade(double mathGrade) {
        if (isValidGrade(mathGrade)) {
            this.mathGrade = mathGrade;
        } else {
            System.out.println("Invalid math grade (must be 0-100). Previous grade kept.");
        }
    }

    public void setScienceGrade(double scienceGrade) {
        if (isValidGrade(scienceGrade)) {
            this.scienceGrade = scienceGrade;
        } else {
            System.out.println("Invalid science grade (must be 0-100). Previous grade kept.");
        }
    }

    public double getAverage() {
        return (mathGrade + scienceGrade) / 2;
    }

    public String getStatus() {
        return getAverage() >= 60 ? "Pass" : "Fail";
    }

    public void displayInfo() {
        System.out.println("ID: " + id
                + " | Name: " + name
                + " | Math: " + mathGrade
                + " | Science: " + scienceGrade
                + " | Average: " + String.format("%.2f", getAverage())
                + " | Status: " + getStatus());
    }
}