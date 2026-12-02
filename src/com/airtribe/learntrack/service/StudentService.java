package com.airtribe.learntrack.service;

import java.util.ArrayList;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.util.IdGenerator;

public class StudentService {
    private ArrayList<Student> students = new ArrayList<>();

    private void validateStudentInput(String firstName, String lastName, String batch) throws InvalidInputException {
        if (firstName == null || firstName.trim().isEmpty()) {
            throw new InvalidInputException("First name cannot be empty.");
        }
        if (lastName == null || lastName.trim().isEmpty()) {
            throw new InvalidInputException("Last name cannot be empty.");
        }
        if (batch == null || batch.trim().isEmpty()) {
            throw new InvalidInputException("Batch cannot be empty.");
        }
    }

    public ArrayList<Student> listStudents() {
        return new ArrayList<>(students);
    }

    public void addStudent(String firstName, String lastName, String email, String batch) throws InvalidInputException {
        validateStudentInput(firstName, lastName, batch);
        int id = IdGenerator.getNextStudentId();
        Student student = new Student(id, firstName, lastName, email, batch, true);
        students.add(student);
    }

    public void addStudent(String firstName, String lastName, String batch) throws InvalidInputException {
        validateStudentInput(firstName, lastName, batch);
        int id = IdGenerator.getNextStudentId();
        Student student = new Student(id, firstName, lastName, batch, true);
        students.add(student);
    }

    public Student findStudentById(int id) throws EntityNotFoundException {
        for (Student student : students) {
            if (student.getId() == id) {
                return student;
            }
        }
        throw new EntityNotFoundException("Student not found with ID: " + id);
    }

    public void deactivateStudent(int id) throws EntityNotFoundException, InvalidInputException {
        Student student = findStudentById(id);
        if (!student.isActive()) {
            throw new InvalidInputException("Student is already deactivated.");
        }
        student.setActive(false);
    }

    public void activateStudent(int id) throws EntityNotFoundException, InvalidInputException {
        Student student = findStudentById(id);
        if (student.isActive()) {
            throw new InvalidInputException("Student is already active.");
        }
        student.setActive(true);
    }

    public void removeStudent(int id) throws EntityNotFoundException {
        Student student = findStudentById(id);
        students.remove(student);
    }

    public void updateStudent(int id, String firstName, String lastName, String email, String batch)
            throws EntityNotFoundException, InvalidInputException {
        validateStudentInput(firstName, lastName, batch);
        Student student = findStudentById(id);
        student.setFirstName(firstName);
        student.setLastName(lastName);
        student.setEmail(email);
        student.setBatch(batch);
    }
}
