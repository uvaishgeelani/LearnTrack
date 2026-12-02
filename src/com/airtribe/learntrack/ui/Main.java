package com.airtribe.learntrack.ui;

import java.util.ArrayList;
import java.util.Scanner;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.Person;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.entity.Trainer;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.service.CourseService;
import com.airtribe.learntrack.service.EnrollmentService;
import com.airtribe.learntrack.service.StudentService;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentService studentService = new StudentService();
        CourseService courseService = new CourseService();
        EnrollmentService enrollmentService = new EnrollmentService(studentService, courseService);
        boolean running = true;

        while (running) {
            System.out.println("\n---------- LEARNTRACK MENU ----------");
            System.out.println("1. Student Management");
            System.out.println("2. Course Management");
            System.out.println("3. Enrollment Management");
            System.out.println("4. Polymorphism Demo");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");

            try {
                int option = Integer.parseInt(sc.nextLine().trim());

                switch (option) {
                    case 1:
                        handleStudentMenu(sc, studentService);
                        break;
                    case 2:
                        handleCourseMenu(sc, courseService);
                        break;
                    case 3:
                        handleEnrollmentMenu(sc, enrollmentService);
                        break;
                    case 4:
                        demonstratePolymorphism();
                        break;
                    case 0:
                        System.out.println("Exiting LearnTrack. Goodbye!");
                        running = false;
                        break;
                    default:
                        System.out.println("Invalid option. Please choose 0-4.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
            }
        }

        sc.close();
    }

    private static void handleStudentMenu(Scanner sc, StudentService studentService) {
        boolean back = false;

        while (!back) {
            System.out.println("\n--- Student Management ---");
            System.out.println("1. Add Student");
            System.out.println("2. List Students");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Update Student");
            System.out.println("5. Deactivate Student");
            System.out.println("6. Activate Student");
            System.out.println("0. Back to Main Menu");
            System.out.print("Choose an option: ");

            try {
                int option = Integer.parseInt(sc.nextLine().trim());

                switch (option) {
                    case 1:
                        System.out.print("First Name: ");
                        String firstName = sc.nextLine();
                        System.out.print("Last Name: ");
                        String lastName = sc.nextLine();
                        System.out.print("Email (leave blank to skip): ");
                        String email = sc.nextLine();
                        System.out.print("Batch: ");
                        String batch = sc.nextLine();

                        if (email.trim().isEmpty()) {
                            studentService.addStudent(firstName, lastName, batch);
                        } else {
                            studentService.addStudent(firstName, lastName, email, batch);
                        }
                        System.out.println("Student added successfully.");
                        break;

                    case 2:
                        ArrayList<Student> students = studentService.listStudents();
                        if (students.isEmpty()) {
                            System.out.println("No students found.");
                        } else {
                            for (Student s : students) {
                                printStudent(s);
                            }
                        }
                        break;

                    case 3:
                        System.out.print("Enter Student ID: ");
                        int searchId = Integer.parseInt(sc.nextLine().trim());
                        printStudent(studentService.findStudentById(searchId));
                        break;

                    case 4:
                        System.out.print("Enter Student ID to update: ");
                        int updateId = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("New First Name: ");
                        String newFirstName = sc.nextLine();
                        System.out.print("New Last Name: ");
                        String newLastName = sc.nextLine();
                        System.out.print("New Email: ");
                        String newEmail = sc.nextLine();
                        System.out.print("New Batch: ");
                        String newBatch = sc.nextLine();

                        studentService.updateStudent(updateId, newFirstName, newLastName, newEmail, newBatch);
                        System.out.println("Student updated successfully.");
                        break;

                    case 5:
                        System.out.print("Enter Student ID to deactivate: ");
                        int deactivateId = Integer.parseInt(sc.nextLine().trim());
                        studentService.deactivateStudent(deactivateId);
                        System.out.println("Student deactivated.");
                        break;

                    case 6:
                        System.out.print("Enter Student ID to activate: ");
                        int activateId = Integer.parseInt(sc.nextLine().trim());
                        studentService.activateStudent(activateId);
                        System.out.println("Student activated.");
                        break;

                    case 0:
                        back = true;
                        break;

                    default:
                        System.out.println("Invalid option. Please choose 0-6.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid number format. Please enter digits only.");
            } catch (EntityNotFoundException | InvalidInputException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void handleCourseMenu(Scanner sc, CourseService courseService) {
        boolean back = false;

        while (!back) {
            System.out.println("\n--- Course Management ---");
            System.out.println("1. Add Course");
            System.out.println("2. List Courses");
            System.out.println("3. Search Course by ID");
            System.out.println("4. Activate Course");
            System.out.println("5. Deactivate Course");
            System.out.println("0. Back to Main Menu");
            System.out.print("Choose an option: ");

            try {
                int option = Integer.parseInt(sc.nextLine().trim());

                switch (option) {
                    case 1:
                        System.out.print("Course Name: ");
                        String courseName = sc.nextLine();
                        System.out.print("Description: ");
                        String description = sc.nextLine();
                        System.out.print("Duration (in weeks): ");
                        int duration = Integer.parseInt(sc.nextLine().trim());

                        courseService.addCourse(courseName, description, duration);
                        System.out.println("Course added successfully.");
                        break;

                    case 2:
                        ArrayList<Course> courses = courseService.listCourses();
                        if (courses.isEmpty()) {
                            System.out.println("No courses found.");
                        } else {
                            for (Course c : courses) {
                                printCourse(c);
                            }
                        }
                        break;

                    case 3:
                        System.out.print("Enter Course ID: ");
                        int searchId = Integer.parseInt(sc.nextLine().trim());
                        printCourse(courseService.findCourseById(searchId));
                        break;

                    case 4:
                        System.out.print("Enter Course ID to activate: ");
                        int activateId = Integer.parseInt(sc.nextLine().trim());
                        courseService.activateCourse(activateId);
                        System.out.println("Course activated.");
                        break;

                    case 5:
                        System.out.print("Enter Course ID to deactivate: ");
                        int deactivateId = Integer.parseInt(sc.nextLine().trim());
                        courseService.deactivateCourse(deactivateId);
                        System.out.println("Course deactivated.");
                        break;

                    case 0:
                        back = true;
                        break;

                    default:
                        System.out.println("Invalid option. Please choose 0-5.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid number format. Please enter digits only.");
            } catch (EntityNotFoundException | InvalidInputException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void handleEnrollmentMenu(Scanner sc, EnrollmentService enrollmentService) {
        boolean back = false;

        while (!back) {
            System.out.println("\n--- Enrollment Management ---");
            System.out.println("1. Enroll Student in Course");
            System.out.println("2. View Enrollments by Student ID");
            System.out.println("3. Mark Enrollment Completed");
            System.out.println("4. Mark Enrollment Cancelled");
            System.out.println("0. Back to Main Menu");
            System.out.print("Choose an option: ");

            try {
                int option = Integer.parseInt(sc.nextLine().trim());

                switch (option) {
                    case 1:
                        System.out.print("Enter Student ID: ");
                        int studentId = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("Enter Course ID: ");
                        int courseId = Integer.parseInt(sc.nextLine().trim());

                        enrollmentService.enrollStudent(studentId, courseId);
                        System.out.println("Student enrolled successfully.");
                        break;

                    case 2:
                        System.out.print("Enter Student ID: ");
                        int lookupStudentId = Integer.parseInt(sc.nextLine().trim());
                        ArrayList<Enrollment> enrollments = enrollmentService.getEnrollmentsByStudent(lookupStudentId);

                        if (enrollments.isEmpty()) {
                            System.out.println("No enrollments found for this student.");
                        } else {
                            for (Enrollment e : enrollments) {
                                System.out.println("Enrollment ID: " + e.getId()
                                        + " | Student ID: " + e.getStudentId()
                                        + " | Course ID: " + e.getCourseId()
                                        + " | Date: " + e.getEnrollmentDate()
                                        + " | Status: " + e.getStatus());
                            }
                        }
                        break;

                    case 3:
                        System.out.print("Enter Enrollment ID to mark completed: ");
                        int completeId = Integer.parseInt(sc.nextLine().trim());
                        enrollmentService.markCompleted(completeId);
                        System.out.println("Enrollment marked as COMPLETED.");
                        break;

                    case 4:
                        System.out.print("Enter Enrollment ID to mark cancelled: ");
                        int cancelId = Integer.parseInt(sc.nextLine().trim());
                        enrollmentService.markCancelled(cancelId);
                        System.out.println("Enrollment marked as CANCELLED.");
                        break;

                    case 0:
                        back = true;
                        break;

                    default:
                        System.out.println("Invalid option. Please choose 0-4.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid number format. Please enter digits only.");
            } catch (EntityNotFoundException | InvalidInputException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void demonstratePolymorphism() {
        System.out.println("\n--- Polymorphism Demo (Person -> Student & Trainer) ---");
        ArrayList<Person> people = new ArrayList<>();

        people.add(new Student(101, "Aarav", "Sharma", "aarav@gmail.com", "Java-1", true));
        people.add(new Trainer(201, "Neha", "Verma", "neha@gmail.com", 8));

        for (Person p : people) {
            System.out.println(p.getDisplayName());
        }
    }

    private static void printStudent(Student s) {
        String emailPart = s.getEmail().isEmpty() ? "" : " | Email: " + s.getEmail();
        System.out.println("ID: " + s.getId() + " | " + s.getDisplayName() + emailPart);
    }

    private static void printCourse(Course c) {
        System.out.println("ID: " + c.getId()
                + " | " + c.getCourseName()
                + " (" + c.getDurationInWeeks() + " weeks)"
                + " | Active: " + c.isActive()
                + " | Desc: " + c.getDescription());
    }
}