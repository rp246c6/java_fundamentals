import java.util.ArrayList;
import java.util.Scanner;

public class StudentGradeTracker {
    public static void main(String[] args) {
        ArrayList<String> names = new ArrayList<>();
        ArrayList<Integer> grades = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        boolean running = true;

        while (running) {
            System.out.println("\n1. Add a new student and grade");
            System.out.println("2. View all students and their grades");
            System.out.println("3. Calculate the class average");
            System.out.println("4. Quit the program");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // Clear the leftover newline character

            switch (choice) {
                case 1:
                    System.out.print("Enter a student name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter a grade (0-100): ");
                    int grade = scanner.nextInt();

                    if (grade < 0 || grade > 100) {
                        System.out.println("Invalid grade. Please enter a value between 0 and 100.");
                    } else {
                        names.add(name);
                        grades.add(grade);
                        System.out.println("Student has been added.");
                    }
                    break;

                case 2:
                    if (names.isEmpty()) {
                        System.out.println("No students yet.");
                    } else {
                        for (int i = 0; i < names.size(); i++) {
                            System.out.println(names.get(i) + " : " + grades.get(i));
                        }
                    }
                    break;

                case 3:
                    if (grades.isEmpty()) {
                        System.out.println("No grades yet.");
                    } else {
                        int sum = 0;
                        for (int g : grades) {
                            sum += g;
                        }
                        double average = (double) sum / grades.size();
                        System.out.printf("Class Average: %.2f%n", average);
                    }
                    break;

                case 4:
                    System.out.println("Stopped.");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid choice. Please enter 1-4.");
                    break;
            }
        }
        scanner.close();
    }
}
