public class Student {

    private String name;
    private String rollNumber;
    private double[] marks;

    public Student(String name, String rollNumber, double[] marks) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.marks = marks;
    }

    public String getName() {
        return name;
    }

    public String getRollNumber() {
        return rollNumber;
    }

    public double average() {
        double total = 0;

        for (double mark : marks) {
            total += mark;
        }

        return total / marks.length;
    }
}