import java.util.InputMismatchException;
import java.util.Scanner;

class InvalidAgeException extends Exception {
    public InvalidAgeException(String message) {
        super(message);
    }
}

class InvalidCourseException extends Exception {
    public InvalidCourseException(String message) {
        super(message);
    }
}

class Student {
    int id;
    String name;
    int age;
    String course;

    public Student(int id, String name, int age, String course) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.course = course;
    }

    public void display() {
        System.out.println("\nStudent Details:");
        System.out.println("ID:" + id);
        System.out.println("Name:" + name);
        System.out.println("Age:" + age);
        System.out.println("Course:" + course);
    }
}

public class Enrollment {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int id = 0;
        String name = "";
        int age = 0;
        String course = "";
        String[] availableCourses = {"CS", "EE", "ME", "CE"};

        try {
            // ID input
            System.out.print("Enter Student ID (positive integer):");
            id = sc.nextInt();
            if (id <= 0) {
                throw new InputMismatchException("ID must be a positive integer!");
            }

            sc.nextLine(); // consume leftover newline

            // Name input
            System.out.print("Enter Student Name: ");
            name = sc.nextLine();
            if (name.isEmpty()) {
                throw new InputMismatchException("Name cannot be empty!");
            }

            // Age input
            System.out.print("Enter Age (17-100): ");
            age = sc.nextInt();
            if (age < 17 || age > 100) {
                throw new InvalidAgeException("Age must be between 17 and 100.");
            }

            sc.nextLine(); // consume leftover newline

            // Course input
            System.out.print("Enter Course (CS, EE, ME, CE): ");
            course = sc.nextLine().toUpperCase();

            boolean validCourse = false;
            for (String c : availableCourses) {
                if (c.equals(course)) {
                    validCourse = true;
                    break;
                }
            }
            if (!validCourse) {
                throw new InvalidCourseException("Course not available.");
            }

            // Create student
            Student student = new Student(id, name, age, course);
            student.display();

        } catch (InputMismatchException e) {
            System.out.println("Input Error: " + e.getMessage());
        } catch (InvalidAgeException e) {
            System.out.println("Age Error: " + e.getMessage());
        } catch (InvalidCourseException e) {
            System.out.println("Course Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Unexpected Error: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}

