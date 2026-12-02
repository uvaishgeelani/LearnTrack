package com.airtribe.learntrack.service;

import java.time.LocalDate;
import java.util.ArrayList;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.EnrollmentStatus;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.util.IdGenerator;

public class EnrollmentService {
    private ArrayList<Enrollment> enrollments = new ArrayList<>();
    private StudentService studentService;
    private CourseService courseService;

    public EnrollmentService(StudentService studentService, CourseService courseService) {
        this.studentService = studentService;
        this.courseService = courseService;
    }

    public void enrollStudent(int studentId, int courseId) throws EntityNotFoundException, InvalidInputException {
        Student student = studentService.findStudentById(studentId);
        Course course = courseService.findCourseById(courseId);

        if (!student.isActive() || !course.isActive()) {
            throw new InvalidInputException("Cannot enroll: student or course is not active.");
        }

        for (Enrollment e : getEnrollmentsByStudent(studentId)) {
            if (e.getCourseId() == courseId && e.getStatus() == EnrollmentStatus.ACTIVE) {
                throw new InvalidInputException("Student is already enrolled in this course.");
            }
        }

        int id = IdGenerator.getNextEnrollmentId();
        String enrollmentDate = LocalDate.now().toString();
        Enrollment enroll = new Enrollment(id, studentId, courseId, enrollmentDate, EnrollmentStatus.ACTIVE);
        enrollments.add(enroll);
    }

    public ArrayList<Enrollment> getEnrollmentsByStudent(int studentId) throws EntityNotFoundException{
        studentService.findStudentById(studentId);

        ArrayList<Enrollment> result = new ArrayList<>();
        for (Enrollment enrollment : enrollments) {
            if (enrollment.getStudentId() == studentId) {
                result.add(enrollment);
            }
        }

        return result;
    }

    public Enrollment findEnrollmentById(int id) throws EntityNotFoundException {
        for (Enrollment enrollment : enrollments) {
            if (enrollment.getId() == id) {
                return enrollment;
            }
        }

        throw new EntityNotFoundException("Enrollment not found with ID: " + id);
    }

    public void markCompleted(int enrollmentId) throws InvalidInputException, EntityNotFoundException {
        Enrollment enrollment = findEnrollmentById(enrollmentId);
        if (enrollment.getStatus() != EnrollmentStatus.ACTIVE) {
            throw new InvalidInputException("Only active enrollments can be completed.");
        }

        enrollment.setStatus(EnrollmentStatus.COMPLETED);
    }

    public void markCancelled(int enrollmentId) throws InvalidInputException, EntityNotFoundException {
        Enrollment enrollment = findEnrollmentById(enrollmentId);
        if (enrollment.getStatus() != EnrollmentStatus.ACTIVE) {
            throw new InvalidInputException("Only active enrollments can be cancelled.");
        }

        enrollment.setStatus(EnrollmentStatus.CANCELLED);
    }
}
