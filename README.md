# LearnTrack

LearnTrack is a console-based Student and Course Management System built in Core Java. It manages students, courses, and enrollments in memory using an object-oriented package structure (`entity`, `service`, `ui`, `exception`, and `util`).

## Features

- **Student Management:** Add students (with or without email), view all students, search by ID, update details, and activate or deactivate accounts.
- **Course Management:** Add courses, view all courses, search by ID, and activate or deactivate courses.
- **Enrollment Management:** Enroll active students into active courses, view enrollments for a student, and mark enrollments as `COMPLETED` or `CANCELLED`.
- **Polymorphism Demo:** Demonstrates runtime method overriding across `Person`, `Student`, and `Trainer` (Menu Option 4).

## Class Diagram

```mermaid
classDiagram
    class Person {
        -int id
        -String firstName
        -String lastName
        -String email
        +getDisplayName() String
    }

    class Student {
        -String batch
        -boolean active
        +getDisplayName() String
    }

    class Trainer {
        -int yearsOfExperience
        +getDisplayName() String
    }

    class Course {
        -int id
        -String courseName
        -String description
        -int durationInWeeks
        -boolean active
    }

    class Enrollment {
        -int id
        -int studentId
        -int courseId
        -enrollmentDate
        -EnrollmentStatus status
    }

    class EnrollmentStatus {
        <<enumeration>>
        ACTIVE
        COMPLETED
        CANCELLED
    }

    class StudentService {
        -List~Student~ students
        +addStudent(...)
        +listStudents() List~Student~
        +findStudentById(int) Student
        +deactivateStudent(int)
    }

    class CourseService {
        -List~Course~ courses
        +addCourse(...)
        +listCourses() List~Course~
        +findCourseById(int) Course
        +deactivateCourse(int)
    }

    class EnrollmentService {
        -List~Enrollment~ enrollments
        +enrollStudent(int, int)
        +getEnrollmentsByStudent(int) List~Enrollment~
        +markCompleted(int)
        +markCancelled(int)
    }

    class IdGenerator {
        -int studentIdCounter$-int courseIdCounter$
        -int enrollmentIdCounter$+getNextStudentId()$ int
        +getNextCourseId()$ int
        +getNextEnrollmentId()$ int
    }

    class EntityNotFoundException
    class InvalidInputException

    class Main {
        +main(String[])$
    }

    Person <|-- Student
    Person <|-- Trainer
    Enrollment --> EnrollmentStatus
    StudentService o-- Student
    CourseService o-- Course
    EnrollmentService o-- Enrollment
    EnrollmentService --> StudentService
    EnrollmentService --> CourseService
    StudentService ..> IdGenerator
    CourseService ..> IdGenerator
    EnrollmentService ..> IdGenerator
    StudentService ..> EntityNotFoundException
    StudentService ..> InvalidInputException
    CourseService ..> EntityNotFoundException
    CourseService ..> InvalidInputException
    EnrollmentService ..> EntityNotFoundException
    EnrollmentService ..> InvalidInputException
    Main --> StudentService
    Main --> CourseService
    Main --> EnrollmentService
```

## How to Compile and Run

Open a terminal in the root `LearnTrack` folder and run:

```bash
javac -d out -sourcepath src src/com/airtribe/learntrack/ui/Main.java
java -cp out com.airtribe.learntrack.ui.Main
```