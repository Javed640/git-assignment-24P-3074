public class GradeTracker {
       public static void main(String[] args) {

        Student s1 = new Student(
            "Javed Ali", "24P-3074",
            new double[]{88, 92, 85}
        );

        Student s2 = new Student(
            "Ahmed", "ST-002",
            new double[]{75, 81, 79}
        );

        Student s3 = new Student(
            "Hamza", "ST-003",
            new double[]{65, 72, 68}
        );

        Student[] students = {s1, s2, s3};

        for (Student student : students) {
            System.out.println(
                student.getName() + " | " +
                student.getRollNumber() + " | Average: " +
                String.format("%.2f", student.average())
            );
        }
    }
}
