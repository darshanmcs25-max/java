import java.util.Scanner;

enum Result {
    PASS,
    FAIL,
    ABSENT
}
class Student {
    private String usn;
    private String name;
    private Integer marks; 
    private Result resultStatus;

    public Student(String usn, String name, int rawMarks) {
        this.usn = usn;
        this.name = name;
        
        this.marks = rawMarks; 
        
        calculateResult();
    }

    private void calculateResult() {
        if (this.marks == -1) {
            this.resultStatus = Result.ABSENT;
        } else if (this.marks >= 40) {
            this.resultStatus = Result.PASS;
        } else if (this.marks >= 0 && this.marks < 40) {
            this.resultStatus = Result.FAIL;
        } else {
            System.out.println("Warning: Invalid marks entered.");
            this.resultStatus = Result.FAIL;
        }
    }

    public void displayResult() {
        System.out.println("\n--- Examination Result ---");
        System.out.println("USN : " + usn);
        System.out.println("Name : " + name);
        
        int unboxedMarks = this.marks; 
        
        if (unboxedMarks == -1) {
            System.out.println("Marks : N/A (Absent)");
        } else {
            System.out.println("Marks : " + unboxedMarks);
        }
        
        System.out.println("Result Status : " + resultStatus);
        System.out.println("--------------------------");
    }
}

public class OnlineExamResultSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter Student USN: ");
        String usn = scanner.nextLine();

        System.out.print("Enter Student Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Marks (enter -1 if Absent): ");
        int inputMarks = scanner.nextInt(); 

        Student student = new Student(usn, name, inputMarks);

        student.displayResult();

        scanner.close();
    }
}